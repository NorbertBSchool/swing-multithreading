package controller

import model.UserModel
import view.LoginView
import javax.swing.SwingWorker

class LoginController(
    private val view: LoginView,
    private val model: UserModel
) {

    init {
        view.loginButton.addActionListener {
            startLogin()
        }
    }

    private fun startLogin() {
        val user = view.userField.text
        val pass = String(view.passField.password)

        view.loginButton.isEnabled = false
        view.statusLabel.text = "Verification in progress..."

        object : SwingWorker<Boolean, Void>() {

            override fun doInBackground(): Boolean {
                return model.validateLogin(user, pass)
            }

            override fun done() {
                view.loginButton.isEnabled = true

                val success = get()
                view.statusLabel.text =
                    if (success) "Login successful!"
                    else "Incorrect login or password!"
            }

        }.execute()
    }
}
