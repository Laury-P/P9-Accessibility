package fr.opc.practice.p9a11y

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat
import fr.opc.practice.p9a11y.databinding.ActivityCase2Binding

class Case2Activity : AppCompatActivity() {
    private lateinit var binding: ActivityCase2Binding

    private var recipe: Recipe = Recipe()

    private var favoriteActionID: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCase2Binding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        initRecipeCard(recipe)
        initAccessibilityContent(recipe)
    }

    /**
     * Cette fonction initialise le contenue visuel de l'ecran de recipeCard.
     */
    private fun initRecipeCard(recipe: Recipe) {
        val isFavourite = recipe.isFavourite
        binding.productTitle.text = recipe.title
        binding.productImage.setImageResource(recipe.imageUrl)

        setFavouriteButtonIcon(isFavourite)
        binding.favouriteButton.setOnClickListener {
            toggleFavoriteButton()
        }

        binding.addRecipeToBasket.setOnClickListener {
            addToBasket(recipe.ingredients)
        }

        binding.recipeCard.setOnClickListener {
            goToRecipeInstruction()
        }
    }

    /**
     * Cette fonction initialise le contenu d'accessibilité de la carte de recette.
     *
     * Elle contient 3 actions possible:
     * - aller à la page d'instruction de la recette
     * - ajouter les ingredients de la recette au panier
     * - ajouter/retirer la recette des favoris
     */
    private fun initAccessibilityContent(recipe: Recipe) {
        binding.recipeCard.contentDescription =
            getString(
                R.string.accessibility_recipe_card_description,
                recipe.title,
                if (recipe.isFavourite) "" else "pas"
            )

        ViewCompat.replaceAccessibilityAction(
            binding.recipeCard,
            AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK,
            getString(R.string.open_recipe),
            null
        )

        ViewCompat.addAccessibilityAction(
            binding.recipeCard,
            getString(R.string.open_recipe)
        ) { _, _ ->
            goToRecipeInstruction()
            true
        }
        ViewCompat.addAccessibilityAction(
            binding.recipeCard,
            getString(R.string.add_to_basket)
        ) { _, _ ->
            addToBasket(recipe.ingredients)
            true
        }

        createOrUpdateFavoriteAction()


    }

    /**
     * Cette fonction ajoute les ingrédients de la recette au panier.
     * Pour le moment elle affiche seulement un toast avec un message.
     */
    private fun addToBasket(ingredients: List<String>) {
        Toast.makeText(this, getString(R.string.recette_ajout_au_panier), Toast.LENGTH_SHORT)
            .show()
    }

    /**
     * Cette fonction représente l'action d'allé au détail de la recette par l'affichage d'un toast
     */
    private fun goToRecipeInstruction() {
        Toast.makeText(this, getString(R.string.open_recipe), Toast.LENGTH_SHORT).show()
    }

    /**
     * Cette fonction gère le changement d'état du bouton favori en cliquant dessus.
     */
    private fun toggleFavoriteButton() {
        recipe.isFavourite = !recipe.isFavourite
        setFavouriteButtonIcon(recipe.isFavourite)
        binding.recipeCard.contentDescription = getString(
            R.string.accessibility_recipe_card_description,
            recipe.title,
            if (recipe.isFavourite) "" else "pas"
        )

        val message =
            "recette " + if (recipe.isFavourite) getString(R.string.cd_ajouter_aux_favoris) else getString(
                R.string.cd_retirer_des_favoris
            )
        binding.recipeCard.announceForAccessibility(message)

        createOrUpdateFavoriteAction()
    }

    /**
     * Cette fonction met à jour l'affichage du bouton favori en fonction de l'état actuel de la recette.
     */
    private fun setFavouriteButtonIcon(isFavourite: Boolean) {
        if (isFavourite) {
            binding.favouriteButton.setImageResource(R.drawable.ic_favourite_on)
        } else {
            binding.favouriteButton.setImageResource(R.drawable.ic_favourite_off)
        }
    }

    /**
     * Cette fonction créé ou met à jour l'action accessible favoris en fonction de l'état actuel de la recette.
     */
    private fun createOrUpdateFavoriteAction() {
        favoriteActionID?.let { ViewCompat.removeAccessibilityAction(binding.recipeCard, it) }

        favoriteActionID = ViewCompat.addAccessibilityAction(
            binding.recipeCard,
            if (recipe.isFavourite) getString(R.string.cd_retirer_des_favoris) else getString(R.string.cd_ajouter_aux_favoris)
        ) { _, _ ->
            toggleFavoriteButton()
            true
        }
    }


}

class Recipe(
    val title: String = "Cookies au chocolat",
    val imageUrl: Int = R.drawable.accessible_cookies_unsplash,
    var isFavourite: Boolean = false,
    val ingredients: List<String> = listOf("Farine", "Sucre", "Oeufs", "Beurre")
)
