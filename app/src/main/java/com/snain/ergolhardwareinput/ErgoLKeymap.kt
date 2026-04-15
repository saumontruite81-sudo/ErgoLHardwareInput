package com.snain.ergolhardwareinput

import android.view.KeyEvent

object ErgoLKeymap {

    private val keymap = mapOf(
        KeyEvent.KEYCODE_Q           to arrayOf("q",  "Q",  "^", "*^"),
        KeyEvent.KEYCODE_W           to arrayOf("c",  "C",  "<",  "≤"),
        KeyEvent.KEYCODE_E           to arrayOf("o",  "O",  ">",  "≥"),
        KeyEvent.KEYCODE_R           to arrayOf("p",  "P",  "$",  "*¤"),
        KeyEvent.KEYCODE_T           to arrayOf("w",  "W",  "%",  "‰"),
        KeyEvent.KEYCODE_Y           to arrayOf("j",  "J",  "@",  "*˚"),
        KeyEvent.KEYCODE_U           to arrayOf("m",  "M",  "&",  null),
        KeyEvent.KEYCODE_I           to arrayOf("d",  "D",  "*",  "×"),
        KeyEvent.KEYCODE_O           to arrayOf("**", "!",  "'",  "*´"),
        KeyEvent.KEYCODE_P           to arrayOf("y",  "Y",  "`",  "*`"),

        KeyEvent.KEYCODE_A           to arrayOf("a",  "A",  "{",  "*ˇ"),
        KeyEvent.KEYCODE_S           to arrayOf("s",  "S",  "(",  null),
        KeyEvent.KEYCODE_D           to arrayOf("e",  "E",  ")",  null),
        KeyEvent.KEYCODE_F           to arrayOf("n",  "N",  "}",  "*˙"),
        KeyEvent.KEYCODE_G           to arrayOf("f",  "F",  "=",  "≠"),
        KeyEvent.KEYCODE_H           to arrayOf("l",  "L",  "\\", "*/"),
        KeyEvent.KEYCODE_J           to arrayOf("r",  "R",  "+",  "±"),
        KeyEvent.KEYCODE_K           to arrayOf("t",  "T",  "-",  "*¯"),
        KeyEvent.KEYCODE_L           to arrayOf("i",  "I",  "/",  "÷"),
        KeyEvent.KEYCODE_SEMICOLON   to arrayOf("u",  "U",  "\"", "*\""),

        KeyEvent.KEYCODE_Z           to arrayOf("z",  "Z",  "~",  "*~"),
        KeyEvent.KEYCODE_X           to arrayOf("x",  "X",  "[",  "*,"),
        KeyEvent.KEYCODE_C           to arrayOf("-",  "?",  "]",  "*˛"),
        KeyEvent.KEYCODE_V           to arrayOf("v",  "V",  "_",  "–"),
        KeyEvent.KEYCODE_B           to arrayOf("b",  "B",  "#",  null),
        KeyEvent.KEYCODE_N           to arrayOf(".",  ":",  "|",  "¦"),
        KeyEvent.KEYCODE_M           to arrayOf("h",  "H",  "!",  "¬"),
        KeyEvent.KEYCODE_COMMA       to arrayOf("g",  "G",  ";",  "*¸"),
        KeyEvent.KEYCODE_PERIOD      to arrayOf(",",  ";",  ":",  ":"),
        KeyEvent.KEYCODE_SLASH       to arrayOf("k",  "K",  "?",  null),

        KeyEvent.KEYCODE_1           to arrayOf("1",  "€",  "₁",  "¹"),
        KeyEvent.KEYCODE_2           to arrayOf("2",  "«",  "₂",  "²"),
        KeyEvent.KEYCODE_3           to arrayOf("3",  "»",  "₃",  "³"),
        KeyEvent.KEYCODE_4           to arrayOf("4",  "$",  "₄",  "⁴"),
        KeyEvent.KEYCODE_5           to arrayOf("5",  "%",  "₅",  "⁵"),
        KeyEvent.KEYCODE_6           to arrayOf("6",  "^",  "₆",  "⁶"),
        KeyEvent.KEYCODE_7           to arrayOf("7",  "&",  "₇",  "⁷"),
        KeyEvent.KEYCODE_8           to arrayOf("8",  "*",  "₈",  "⁸"),
        KeyEvent.KEYCODE_9           to arrayOf("9",  "#",  "₉",  "⁹"),
        KeyEvent.KEYCODE_0           to arrayOf("0",  "@",  "₀",  "⁰"),

        KeyEvent.KEYCODE_MINUS            to arrayOf("/",  "_",  null, null),
        KeyEvent.KEYCODE_EQUALS           to arrayOf("=",  "+",  null, null),
        KeyEvent.KEYCODE_LEFT_BRACKET     to arrayOf("[",  "{",  null, null),
        KeyEvent.KEYCODE_RIGHT_BRACKET    to arrayOf("]",  "}",  null, null),
        KeyEvent.KEYCODE_APOSTROPHE       to arrayOf("'",  "\"", null, null),
        KeyEvent.KEYCODE_GRAVE            to arrayOf("`",  "~",  null, null),
        KeyEvent.KEYCODE_BACKSLASH        to arrayOf("\\", "|",  null, null),

        KeyEvent.KEYCODE_SPACE            to arrayOf(" ",  " ",  " ",  " "),
    )

    fun resolve(keyCode: Int, shift: Boolean, altgr: Boolean): Pair<String?, Boolean> {
        val levels = keymap[keyCode] ?: return Pair(null, false)

        val level = when {
            shift && altgr -> 3
            altgr          -> 2
            shift          -> 1
            else           -> 0
        }

        val value = levels[level] ?: return Pair(null, false)
        val isDead = value.startsWith("*") && value.length == 2

        return Pair(value, isDead)
    }
}