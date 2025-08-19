package com.hihonor.android.magicx.media.audio.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes43.dex */
public class LogUtils {
    public static void debug(String str, String str2) {
    }

    public static <T> void debug(String str, String str2, T... tArr) {
    }

    public static void error(String str, String str2) {
    }

    public static <T> void error(String str, String str2, T... tArr) {
    }

    public static void info(String str, String str2) {
    }

    public static <T> void info(String str, String str2, T... tArr) {
    }

    public static void verbose(String str, String str2) {
    }

    public static void warn(String str, String str2) {
    }

    public static <T> String getMessageString(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("log message error : ");
            sb.append(e.getMessage());
            return StringBuilderCache.release(sb);
        }
    }
}
