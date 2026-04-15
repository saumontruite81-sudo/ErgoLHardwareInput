package com.snain.ergolhardwareinput

object ErgoLDeadKeys {

    val combinations: Map<String, Map<String, String>> = mapOf(

        "**" to mapOf(
            " " to "'", "**" to "*¨", "€" to "‚", "1" to "„", "«" to "'", "2" to "\u201C",
            "»" to "'", "3" to "\u201D", "4" to "¢", "5" to "‰", "8" to "§", "9" to "¶",
            "0" to "°", "Q" to "Â", "q" to "â", "C" to "Ç", "c" to "ç", "O" to "Œ",
            "o" to "œ", "P" to "Ô", "p" to "ô", "m" to "µ", "D" to "_", "d" to "_",
            "!" to "¡", "Y" to "Û", "y" to "û", "A" to "À", "a" to "à", "S" to "É",
            "s" to "é", "E" to "È", "e" to "è", "N" to "Ê", "n" to "ê", "F" to "Ñ",
            "f" to "ñ", "l" to "(", "r" to ")", "T" to "Î", "t" to "î", "I" to "Ï",
            "i" to "ï", "U" to "Ù", "u" to "ù", "Z" to "Æ", "z" to "æ", "X" to "ẞ",
            "x" to "ß", "?" to "¿", "-" to "‑", "v" to "–", "b" to "—", "." to "…",
            "g" to "*µ", ";" to "•", "," to "·", "_" to "–", "/" to "÷", "+" to "±",
            "=" to "≠", "w" to "*µ",
        ),

        "*`" to mapOf(
            "*`" to "`", "A" to "À", "a" to "à", "E" to "È", "e" to "è", "I" to "Ì",
            "i" to "ì", "N" to "Ǹ", "n" to "ǹ", "O" to "Ò", "o" to "ò", "U" to "Ù",
            "u" to "ù", "W" to "Ẁ", "w" to "ẁ", "Y" to "Ỳ", "y" to "ỳ", " " to "`"
        ),

        "*´" to mapOf(
            "*´" to "´", "A" to "Á", "a" to "á", "C" to "Ć", "c" to "ć", "E" to "É",
            "e" to "é", "G" to "Ǵ", "g" to "ǵ", "I" to "Í", "i" to "í", "K" to "Ḱ",
            "k" to "ḱ", "L" to "Ĺ", "l" to "ĺ", "M" to "Ḿ", "m" to "ḿ", "N" to "Ń",
            "n" to "ń", "O" to "Ó", "o" to "ó", "P" to "Ṕ", "p" to "ṕ", "R" to "Ŕ",
            "r" to "ŕ", "S" to "Ś", "s" to "ś", "U" to "Ú", "u" to "ú", "W" to "Ẃ",
            "w" to "ẃ", "Y" to "Ý", "y" to "ý", "Z" to "Ź", "z" to "ź", " " to "'"
        ),

        "*\"" to mapOf(
            "*\"" to "˝", "O" to "Ő", "o" to "ő", "U" to "Ű", "u" to "ű", " " to "\""
        ),

        "*^" to mapOf(
            "*^" to "^", "A" to "Â", "a" to "â", "C" to "Ĉ", "c" to "ĉ", "E" to "Ê",
            "e" to "ê", "G" to "Ĝ", "g" to "ĝ", "H" to "Ĥ", "h" to "ĥ", "I" to "Î",
            "i" to "î", "J" to "Ĵ", "j" to "ĵ", "O" to "Ô", "o" to "ô", "S" to "Ŝ",
            "s" to "ŝ", "U" to "Û", "u" to "û", "W" to "Ŵ", "w" to "ŵ", "Y" to "Ŷ",
            "y" to "ŷ", "Z" to "Ẑ", "z" to "ẑ", "0" to "⁰", "1" to "¹", "2" to "²",
            "3" to "³", "4" to "⁴", "5" to "⁵", "6" to "⁶", "7" to "⁷", "8" to "⁸",
            "9" to "⁹", "(" to "⁽", ")" to "⁾", "+" to "⁺", "-" to "⁻", "=" to "⁼",
            " " to "^"
        ),

        "*ˇ" to mapOf(
            "*ˇ" to "ˇ", "A" to "Ǎ", "a" to "ǎ", "C" to "Č", "c" to "č", "D" to "Ď",
            "d" to "ď", "E" to "Ě", "e" to "ě", "G" to "Ǧ", "g" to "ǧ", "H" to "Ȟ",
            "h" to "ȟ", "I" to "Ǐ", "i" to "ǐ", "K" to "Ǩ", "k" to "ǩ", "L" to "Ľ",
            "l" to "ľ", "N" to "Ň", "n" to "ň", "O" to "Ǒ", "o" to "ǒ", "R" to "Ř",
            "r" to "ř", "S" to "Š", "s" to "š", "T" to "Ť", "t" to "ť", "U" to "Ǔ",
            "u" to "ǔ", "Z" to "Ž", "z" to "ž", "0" to "₀", "1" to "₁", "2" to "₂",
            "3" to "₃", "4" to "₄", "5" to "₅", "6" to "₆", "7" to "₇", "8" to "₈",
            "9" to "₉", "(" to "₍", ")" to "₎", "+" to "₊", "-" to "₋", "=" to "₌",
            " " to "ˇ"
        ),

        "*˘" to mapOf(
            "*˘" to "˘", "A" to "Ă", "a" to "ă", "E" to "Ĕ", "e" to "ĕ", "G" to "Ğ",
            "g" to "ğ", "I" to "Ĭ", "i" to "ĭ", "O" to "Ŏ", "o" to "ŏ", "U" to "Ŭ",
            "u" to "ŭ", " " to "˘"
        ),

        "*~" to mapOf(
            "*~" to "~", "A" to "Ã", "a" to "ã", "E" to "Ẽ", "e" to "ẽ", "I" to "Ĩ",
            "i" to "ĩ", "N" to "Ñ", "n" to "ñ", "O" to "Õ", "o" to "õ", "U" to "Ũ",
            "u" to "ũ", "V" to "Ṽ", "v" to "ṽ", "Y" to "Ỹ", "y" to "ỹ", "<" to "≲",
            ">" to "≳", "=" to "≃", " " to "~"
        ),

        "*¯" to mapOf(
            "*¯" to "ˉ", "A" to "Ā", "a" to "ā", "E" to "Ē", "e" to "ē", "G" to "Ḡ",
            "g" to "ḡ", "I" to "Ī", "i" to "ī", "O" to "Ō", "o" to "ō", "U" to "Ū",
            "u" to "ū", "Y" to "Ȳ", "y" to "ȳ", " " to "¯"
        ),

        "*¨" to mapOf(
            "*¨" to "¨", "A" to "Ä", "a" to "ä", "E" to "Ë", "e" to "ë", "H" to "Ḧ",
            "h" to "ḧ", "I" to "Ï", "i" to "ï", "O" to "Ö", "o" to "ö", "t" to "ẗ",
            "U" to "Ü", "u" to "ü", "W" to "Ẅ", "w" to "ẅ", "X" to "Ẍ", "x" to "ẍ",
            "Y" to "Ÿ", "y" to "ÿ", " " to "\""
        ),

        "*˚" to mapOf(
            "*˚" to "˚", "A" to "Å", "a" to "å", "U" to "Ů", "u" to "ů", "w" to "ẘ",
            "y" to "ẙ", " " to "˚"
        ),

        "*¸" to mapOf(
            "*¸" to "¸", "C" to "Ç", "c" to "ç", "D" to "Ḑ", "d" to "ḑ", "E" to "Ȩ",
            "e" to "ȩ", "G" to "Ģ", "g" to "ģ", "H" to "Ḩ", "h" to "ḩ", "K" to "Ķ",
            "k" to "ķ", "L" to "Ļ", "l" to "ļ", "N" to "Ņ", "n" to "ņ", "R" to "Ŗ",
            "r" to "ŗ", "S" to "Ş", "s" to "ş", "T" to "Ţ", "t" to "ţ", " " to "¸"
        ),

        "*," to mapOf(
            "*," to ",", "S" to "Ș", "s" to "ș", "T" to "Ț", "t" to "ț", " " to ","
        ),

        "*˛" to mapOf(
            "*˛" to "˛", "A" to "Ą", "a" to "ą", "E" to "Ę", "e" to "ę", "I" to "Į",
            "i" to "į", "O" to "Ǫ", "o" to "ǫ", "U" to "Ų", "u" to "ų", " " to "˛"
        ),

        "*/" to mapOf(
            "*/" to "/", "A" to "Ⱥ", "a" to "ⱥ", "B" to "Ƀ", "b" to "ƀ", "C" to "Ȼ",
            "c" to "ȼ", "D" to "Đ", "d" to "đ", "E" to "Ɇ", "e" to "ɇ", "G" to "Ǥ",
            "g" to "ǥ", "H" to "Ħ", "h" to "ħ", "I" to "Ɨ", "i" to "ɨ", "J" to "Ɉ",
            "j" to "ɉ", "L" to "Ł", "l" to "ł", "O" to "Ø", "o" to "ø", "P" to "Ᵽ",
            "p" to "ᵽ", "R" to "Ɍ", "r" to "ɍ", "T" to "Ŧ", "t" to "ŧ", "U" to "Ʉ",
            "u" to "ʉ", "Y" to "Ɏ", "y" to "ɏ", "Z" to "Ƶ", "z" to "ƶ", "<" to "≮",
            "≤" to "≰", "≥" to "≱", ">" to "≯", "=" to "≠", " " to "/"
        ),

        "*˙" to mapOf(
            "*˙" to "˙", "A" to "Ȧ", "a" to "ȧ", "B" to "Ḃ", "b" to "ḃ", "C" to "Ċ",
            "c" to "ċ", "D" to "Ḋ", "d" to "ḋ", "E" to "Ė", "e" to "ė", "F" to "Ḟ",
            "f" to "ḟ", "G" to "Ġ", "g" to "ġ", "H" to "Ḣ", "h" to "ḣ", "I" to "İ",
            "i" to "ı", "j" to "ȷ", "L" to "Ŀ", "l" to "ŀ", "M" to "Ṁ", "m" to "ṁ",
            "N" to "Ṅ", "n" to "ṅ", "O" to "Ȯ", "o" to "ȯ", "P" to "Ṗ", "p" to "ṗ",
            "R" to "Ṙ", "r" to "ṙ", "S" to "Ṡ", "s" to "ṡ", "T" to "Ṫ", "t" to "ṫ",
            "W" to "Ẇ", "w" to "ẇ", "X" to "Ẋ", "x" to "ẋ", "Y" to "Ẏ", "y" to "ẏ",
            "Z" to "Ż", "z" to "ż", " " to "˙"
        ),

        "*µ" to mapOf(
            "*µ" to "µ", "A" to "Α", "a" to "α", "B" to "Β", "b" to "β", "D" to "Δ",
            "d" to "δ", "E" to "Ε", "e" to "ε", "F" to "Φ", "f" to "φ", "G" to "Γ",
            "g" to "γ", "H" to "Η", "h" to "η", "I" to "Ι", "i" to "ι", "J" to "Θ",
            "j" to "θ", "K" to "Κ", "k" to "κ", "L" to "Λ", "l" to "λ", "M" to "Μ",
            "m" to "μ", "N" to "Ν", "n" to "ν", "O" to "Ο", "o" to "ο", "P" to "Π",
            "p" to "π", "Q" to "Χ", "q" to "χ", "R" to "Ρ", "r" to "ρ", "S" to "Σ",
            "s" to "σ", "T" to "Τ", "t" to "τ", "U" to "Υ", "u" to "υ", "W" to "Ω",
            "w" to "ω", "X" to "Ξ", "x" to "ξ", "Y" to "Ψ", "y" to "ψ", "Z" to "Ζ",
            "z" to "ζ", " " to "µ"
        ),

        "*¤" to mapOf(
            "*¤" to "¤", "A" to "₳", "a" to "؋", "B" to "₱", "b" to "฿", "C" to "₡",
            "c" to "¢", "D" to "₯", "d" to "₫", "E" to "₠", "e" to "€", "F" to "₣",
            "f" to "ƒ", "G" to "₲", "g" to "₲", "H" to "₴", "h" to "₴", "I" to "៛",
            "i" to "﷼", "K" to "₭", "k" to "₭", "L" to "₤", "l" to "£", "M" to "ℳ",
            "m" to "₥", "N" to "₦", "n" to "₦", "O" to "૱", "o" to "௹", "P" to "₧",
            "p" to "₰", "R" to "₨", "r" to "₢", "S" to "$", "s" to "₪", "T" to "₮",
            "t" to "৳", "U" to "圓", "u" to "元", "W" to "₩", "w" to "₩", "Y" to "円",
            "y" to "¥", " " to "¤"
        )
    )

    fun combine(deadKey: String, nextChar: String): String? {
        val map = combinations[deadKey] ?: return null
        val result = map[nextChar]
        return result
    }
}