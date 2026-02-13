package view

import javax.swing.*
import java.awt.GridLayout
import javax.swing.border.EmptyBorder

class LoginView : JFrame("Login") {

    val userField = JTextField()
    val passField = JPasswordField()
    val loginButton = JButton("Log in")
    val statusLabel = JLabel(" ")

    init {
        val panel = JPanel(
            GridLayout(4, 2, 10, 10)
        )

        panel.border = EmptyBorder(20, 20, 20, 20)

        panel.add(JLabel("User:"))
        panel.add(userField)

        panel.add(JLabel("Password:"))
        panel.add(passField)

        panel.add(loginButton)
        panel.add(statusLabel)

        contentPane.add(panel)

        setSize(400, 200)
        setLocationRelativeTo(null)
        defaultCloseOperation = EXIT_ON_CLOSE
    }
}
