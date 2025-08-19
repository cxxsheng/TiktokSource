package com.bytedance.android.livesdk.utils;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class JsonUtilsKt {
    public static final JSONObject toJsonObject(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            str = "{}";
        }
        return new JSONObject(str);
    }
}
