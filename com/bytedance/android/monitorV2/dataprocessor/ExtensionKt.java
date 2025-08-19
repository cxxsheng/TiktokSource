package com.bytedance.android.monitorV2.dataprocessor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ExtensionKt {
    public static final JSONObject mergeFrom(JSONObject jSONObject, Object... jsonObjects) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
        for (Object obj : jsonObjects) {
            if (obj != null && (obj instanceof JSONObject)) {
                LIZ((JSONObject) obj, jSONObject);
            }
        }
        return jSONObject;
    }

    public static final JSONObject LIZ(JSONObject from, JSONObject into) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(into, "into");
        try {
            Iterator<String> itKeys = from.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object objOpt = from.opt(key);
                if (objOpt instanceof JSONObject) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObjectOptJSONObject = from.optJSONObject(key);
                    if (jSONObjectOptJSONObject != null) {
                        jSONObject = jSONObjectOptJSONObject;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObjectOptJSONObject2 = into.optJSONObject(key);
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObject2 = jSONObjectOptJSONObject2;
                    }
                    LIZ(jSONObject, jSONObject2);
                    LIZIZ(key, jSONObject2, into);
                } else {
                    if (objOpt instanceof Boolean) {
                        objOpt = objOpt.toString();
                    }
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    LIZIZ(key, objOpt, into);
                }
            }
            Result.m1866constructorimpl(into);
            return into;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.dataprocessor.ext14", "jsonMergeInto", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return into;
        }
    }

    public static final JSONArray getJArr(JSONObject jSONObject, String key, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = jSONObject.opt(key);
        if (objOpt != null && (objOpt instanceof JSONArray)) {
            return (JSONArray) objOpt;
        }
        return jSONArray;
    }

    public static final void LIZIZ(String key, Object obj, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.m1866constructorimpl(jSONObject.put(key, obj));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.dataprocessor.ext14", "putAny", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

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
