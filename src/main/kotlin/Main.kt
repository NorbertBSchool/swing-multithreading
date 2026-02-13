import com.formdev.flatlaf.FlatDarkLaf
import javax.swing.SwingUtilities
import view.LoginView
import controller.LoginController
import model.UserModel

fun main() {
    FlatDarkLaf.setup()

    SwingUtilities.invokeLater {
        val view = LoginView()
        val model = UserModel()
        LoginController(view, model)
        view.isVisible = true
    }
}
