package com.example.philippeapp

import android.content.Context
import androidx.appcompat.app.AlertDialog

fun simpleDialog(ctx: Context, title: String, msg: String) {
    AlertDialog.Builder(ctx)
        .setTitle(title)
        .setMessage(msg)
        .setPositiveButton("Aceptar", null)
        .show()
}
