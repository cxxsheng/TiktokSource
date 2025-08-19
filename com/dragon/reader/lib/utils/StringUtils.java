package com.dragon.reader.lib.utils;

import android.text.TextPaint;
import com.GlobalProxyLancet;

/* loaded from: classes43.dex */
public class StringUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean isChinese(char c) {
        return 19968 <= c && c < 40869;
    }

    public static boolean isEnglishAlphabet(char c) {
        return 'a' <= c ? c <= 'z' : 'A' <= c && c <= 'Z';
    }

    public static boolean matchLeftPunctuation(char c) {
        return c == 8220 || c == 65288 || c == 12298 || c == '[' || c == 12304 || c == 8216 || c == '\'';
    }

    public static boolean matchRightPunctuation(char c) {
        return c == 12289 || c == 65292 || c == 12290 || c == 65289 || c == 65311 || c == 65281 || c == 65306 || c == 12305 || c == 8221 || c == 65307 || c == ']' || c == ',' || c == '.' || c == ';' || c == '!' || c == '?' || c == ':' || c == '\"' || c == '\'' || c == ')' || c == '>' || c == 12299 || c == '-' || c == 8217 || c == 8211;
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[一-龥]");
    }

    public static String trim(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (!Character.isWhitespace(cCharAt) && cCharAt != 65279 && cCharAt != 12288) {
                break;
            }
            i++;
        }
        while (i < length) {
            int i2 = length - 1;
            char cCharAt2 = str.charAt(i2);
            if (!Character.isWhitespace(cCharAt2) && cCharAt2 != 65279 && cCharAt2 != 12288) {
                break;
            }
            length = i2;
        }
        if (i > 0 || length < str.length()) {
            return str.substring(i, length);
        }
        return str;
    }

    public static int fixLineEnd(TextPaint textPaint, CharSequence charSequence, int i, float f, float f2, float f3) {
        int i2;
        if (i >= charSequence.length() - 1) {
            return 0;
        }
        if (matchLeftPunctuation(charSequence.charAt(i))) {
            return -1;
        }
        int i3 = i + 1;
        if (i3 > charSequence.length() - 1) {
            return 0;
        }
        char cCharAt = charSequence.charAt(i3);
        float fMeasureText = textPaint.measureText(new char[]{cCharAt}, 0, 1);
        if (matchRightPunctuation(cCharAt)) {
            if (f3 - f > fMeasureText) {
                if (i3 < charSequence.length()) {
                    return 1;
                }
                if (i + 2 >= charSequence.length() || !matchRightPunctuation(charSequence.charAt(i3))) {
                    return 0;
                }
            } else {
                if (f2 + fMeasureText > f3) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                int i4 = i2 + i;
                if (i4 <= 0 || i4 >= charSequence.length() - 1) {
                    return 0;
                }
                if (matchLeftPunctuation(charSequence.charAt(i4))) {
                    i2 = -2;
                }
                int i5 = i2;
                if (i + i2 > 0) {
                    return i5;
                }
            }
            return -1;
        }
        return 0;
    }
}
