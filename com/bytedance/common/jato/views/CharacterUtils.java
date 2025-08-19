package com.bytedance.common.jato.views;

import java.lang.Character;

/* loaded from: classes3.dex */
public class CharacterUtils {
    public static boolean isEnglishLatter(char c) {
        if (c < 'A') {
            return false;
        }
        if (c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static boolean isWhiteSpace(char c) {
        return c == ' ';
    }

    public static boolean isDigit(char c) {
        return Character.isDigit(c);
    }

    public static boolean isChinese(char c) {
        return isChinese(Character.UnicodeBlock.of(c));
    }

    public static boolean isPunctuation(char c) {
        if ("`~!@#$%^&*()_+{}|:\"<>?-=[]\\\\;\\'.\\\\/,".indexOf(c) != -1) {
            return true;
        }
        return false;
    }

    public static boolean isChinese(Character.UnicodeBlock unicodeBlock) {
        if (unicodeBlock != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlock != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlock != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlock != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B && unicodeBlock != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlock != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS && unicodeBlock != Character.UnicodeBlock.GENERAL_PUNCTUATION) {
            return false;
        }
        return true;
    }
}
