package com.ss.android.ugc.nimbleworker.debug;

/* loaded from: classes.dex */
public final class DebugLog {
    public static void d(String str, String str2) {
    }

    public static String message(String str, String str2) {
        StringBuilder sb = new StringBuilder("[");
        if (str != null) {
            sb.append(str.trim());
        }
        sb.append("]");
        if (str2 != null) {
            sb.append(str2.trim());
        }
        return sb.toString();
    }
}
