package com.bytedance.ies.safemode.SmartProtected.utils.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class JsonObjectExtensionKt {
    public static String LJFF(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String strLJIIIZ = LJIIIZ(jsonObject, key);
        if (strLJIIIZ == null) {
            return "";
        }
        return strLJIIIZ;
    }

    public static final Boolean LJI(JsonObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return (Boolean) LJIIIIZZ(jsonObject, str, AFLambdaS381S0000000_23.get$arr$(20), AFLambdaS381S0000000_23.get$arr$(21));
    }

    public static final Integer LJII(JsonObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return (Integer) LJIIIIZZ(jsonObject, str, AFLambdaS381S0000000_23.get$arr$(22), AFLambdaS381S0000000_23.get$arr$(23));
    }

    public static final String LJIIIZ(JsonObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return (String) LJIIIIZZ(jsonObject, str, AFLambdaS381S0000000_23.get$arr$(26), AFLambdaS381S0000000_23.get$arr$(27));
    }

    public static final void LIZ(JsonObject jsonObject, String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        jsonObject.addProperty(key, bool);
    }

    public static final void LIZIZ(JsonObject jsonObject, String key, Number number) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        jsonObject.addProperty(key, number);
    }

    public static final void LIZJ(String key, JsonObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        jsonObject.addProperty(key, str);
    }

    public static final boolean LIZLLL(JsonObject jsonObject, String key, boolean z) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean boolLJI = LJI(jsonObject, key);
        if (boolLJI != null) {
            return boolLJI.booleanValue();
        }
        return z;
    }

    public static final int LJ(JsonObject jsonObject, String key, int i) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer numLJII = LJII(jsonObject, key);
        if (numLJII != null) {
            return numLJII.intValue();
        }
        return i;
    }

    public static final <T> T LJIIIIZZ(JsonObject jsonObject, String str, Function1<? super JsonPrimitive, Boolean> typeValidator, Function1<? super JsonPrimitive, ? extends T> valueGetter) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(typeValidator, "typeValidator");
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        AFLambdaS381S0000000_23 typeValidator2 = AFLambdaS381S0000000_23.get$arr$(24);
        AFLambdaS381S0000000_23 valueGetter2 = AFLambdaS381S0000000_23.get$arr$(25);
        Intrinsics.checkNotNullParameter(typeValidator2, "typeValidator");
        Intrinsics.checkNotNullParameter(valueGetter2, "valueGetter");
        if (!jsonObject.has(str) || (jsonElement = jsonObject.get(str)) == null || !((Boolean) typeValidator2.invoke(jsonElement)).booleanValue()) {
            return null;
        }
        valueGetter2.invoke(jsonElement);
        if (!typeValidator.invoke(jsonElement).booleanValue()) {
            return null;
        }
        return valueGetter.invoke(jsonElement);
    }
}
