package model

class UserModel {

    fun validateLogin(user: String, pass: String): Boolean {
        Thread.sleep(2500)
        return user == "admin" && pass == "haslo123"
    }
}
