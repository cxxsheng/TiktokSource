package com.bytedance.commerce.base.json;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS17S1001000_19;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS8S1000100_19;
import kotlin.jvm.internal.ALambdaS8S1010000_19;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class JsonDslUtilKt {
    public static final JSONArray array(Function1<? super JSONArray, Unit> function1) {
        JSONArray jSONArray = new JSONArray();
        function1.invoke(jSONArray);
        return jSONArray;
    }

    public static final JSONObject obj(Function1<? super JSONObject, Unit> function1) {
        JSONObject jSONObject = new JSONObject();
        function1.invoke(jSONObject);
        return jSONObject;
    }

    public static final JSONArray jsonArray(Object... objArr) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            jSONArray.put(obj);
        }
        return jSONArray;
    }

    public static final JSONObject jsonObj(JSONObjectEnvPair... jSONObjectEnvPairArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObjectEnvPair jSONObjectEnvPair : jSONObjectEnvPairArr) {
            jSONObjectEnvPair.apply(jSONObject);
        }
        return jSONObject;
    }

    public static final JSONObjectEnvPair objto(final String str, final double d) {
        return new JSONObjectEnvPair(new Function1<JSONObject, Unit>() { // from class: com.bytedance.commerce.base.json.JsonDslUtilKt.objto.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                jSONObject.put(str, d);
                return Unit.INSTANCE;
            }
        });
    }

    public static final JSONObjectEnvPair objto(String str, Void r4) {
        return new JSONObjectEnvPair(new ALambdaS70S1000000_19(str, 27));
    }

    public static final JSONObjectEnvPair objto(String str, JSONObject jSONObject) {
        return new JSONObjectEnvPair(new ALambdaS144S1100000_19(str, jSONObject, 7));
    }

    public static final JSONObjectEnvPair objto(String str, JSONArray jSONArray) {
        return new JSONObjectEnvPair(new ALambdaS135S1100000_9(str, jSONArray, 1));
    }

    public static final JSONObjectEnvPair objto(String str, int i) {
        return new JSONObjectEnvPair(new ALambdaS17S1001000_19(str, i, 0));
    }

    public static final JSONObjectEnvPair objto(String str, boolean z) {
        return new JSONObjectEnvPair(new ALambdaS8S1010000_19(str, z, 0));
    }

    public static final JSONObjectEnvPair objto(String str, String str2) {
        return new JSONObjectEnvPair(new ALambdaS26S2000000_19(str, str2, 3));
    }

    public static final JSONObjectEnvPair objto(String str, long j) {
        return new JSONObjectEnvPair(new ALambdaS8S1000100_19(str, j, 1));
    }
}
