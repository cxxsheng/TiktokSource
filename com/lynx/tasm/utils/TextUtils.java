package com.lynx.tasm.utils;

import com.lynx.tasm.behavior.shadow.text.TextHelper;
import com.lynx.tasm.common.LepusBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes26.dex */
public class TextUtils {
    public static double getTextWidth(String str, String str2, String str3) {
        if (!str.isEmpty() && !str2.isEmpty()) {
            return TextHelper.getTextWidth(str, str2, str3);
        }
        return 0.0d;
    }

    public static String getFirstLineText(String str, String str2, String str3, String str4) {
        if (!str.isEmpty() && !str2.isEmpty()) {
            return TextHelper.getFirstLineText(str, str2, str3, str4);
        }
        return "";
    }

    public static ByteBuffer getTextInfo(String str, String str2, String str3, String str4, int i) {
        return LepusBuffer.INSTANCE.encodeMessage(TextHelper.getTextInfo(str, str2, str3, str4, i));
    }
}
