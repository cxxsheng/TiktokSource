package com.bytedance.sync.v4.utils;

import X.C20334514ai;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class UtilKtKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(85));

    public static final JSONObject LIZ(C20334514ai c20334514ai) throws JSONException {
        Intrinsics.checkNotNullParameter(c20334514ai, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sync_id", c20334514ai.LIZ);
        jSONObject.put("cursor", c20334514ai.LIZLLL);
        jSONObject.put("business", c20334514ai.LJI);
        return jSONObject;
    }
}
