package com.bytedance.android.monitorV2.util;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ExtensionKt {
    public static JSONObject getJObj$default(JSONObject jSONObject, String key, JSONObject jSONObject2, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject2 = null;
        }
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = jSONObject.opt(key);
        if (objOpt != null && (objOpt instanceof JSONObject)) {
            return (JSONObject) objOpt;
        }
        return jSONObject2;
    }
}
