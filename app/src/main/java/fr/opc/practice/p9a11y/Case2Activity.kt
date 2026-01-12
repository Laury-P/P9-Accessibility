package fr.opc.practice.p9a11y

import android.os.Bundle
import android.view.View
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import fr.opc.practice.p9a11y.databinding.ActivityCase2Binding
import kotlinx.coroutines.flow.MutableStateFlow

class Case2Activity : AppCompatActivity() {
    private lateinit var binding: ActivityCase2Binding

    private var recipe: Recipe = Recipe()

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
        var isFavourite = recipe.isFavourite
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
        binding.recipeCard.accessibilityDelegate =
            object : View.AccessibilityDelegate() {
                override fun onInitializeAccessibilityNodeInfo(
                    host: View,
                    info: AccessibilityNodeInfo
                ) {
                    super.onInitializeAccessibilityNodeInfo(host, info)

                    info.className = CardView::class.java.name
                    info.isScrollable = true

                    info.addAction(
                        AccessibilityNodeInfo.AccessibilityAction(
                            1001,
                            getString(R.string.open_recipe)
                        )
                    )

                    info.addAction(
                        AccessibilityNodeInfo.AccessibilityAction(
                            1002,
                            getString(R.string.add_to_basket)
                        )
                    )

                    info.addAction(
                        AccessibilityNodeInfo.AccessibilityAction(
                            1003,
                            if (recipe.isFavourite) getString(R.string.cd_retirer_des_favoris) else
                            getString(R.string.cd_ajouter_aux_favoris)
                        )
                    )

                }

                override fun performAccessibilityAction(
                    host: View,
                    action: Int,
                    args: Bundle?
                ): Boolean {
                    return when (action) {
                        1001 -> {
                            goToRecipeInstruction()
                            true
                        }

                        1002 -> {
                            addToBasket(recipe.ingredients)
                            true
                        }

                        1003 -> {
                            toggleFavoriteButton()
                            val message =
                                if (recipe.isFavourite) "Recette ajoutée aux favoris" else "Recette retirée des favoris"
                            host.announceForAccessibility(message)
                            true
                        }

                        else -> super.performAccessibilityAction(host, action, args)

                    }
                }
            }
    }

    /**
     * Cette fonction ajoute les ingrédients de la recette au panier. *
     * Pour le moment elle affiche seulement un toast avec un message.
     */
    private fun addToBasket(ingredients: List<String>) {
        Toast.makeText(this, getString(R.string.recette_ajout_au_panier), Toast.LENGTH_SHORT)
            .show()
    }

    private fun goToRecipeInstruction() {
        Toast.makeText(this, getString(R.string.open_recipe), Toast.LENGTH_SHORT).show()
    }

    /**
     * Cette fonction gère le changement d'état du bouton favori en cliquant dessus.
     */
    private fun toggleFavoriteButton() {
        recipe.isFavourite = !recipe.isFavourite
        setFavouriteButtonIcon(recipe.isFavourite)
        binding.recipeCard.contentDescription =
            getString(
                R.string.accessibility_recipe_card_description,
                recipe.title,
                if (recipe.isFavourite) "" else "pas"
            )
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

}

class Recipe(
    val title: String = "Cookies au chocolat",
    val imageUrl: Int = R.drawable.accessible_cookies_unsplash,
    var isFavourite: Boolean = false,
    val ingredients: List<String> = listOf("Farine", "Sucre", "Oeufs", "Beurre")
)
