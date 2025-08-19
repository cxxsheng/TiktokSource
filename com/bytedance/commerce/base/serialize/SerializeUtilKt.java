package com.bytedance.commerce.base.serialize;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SerializeUtilKt {
    public static final <T> String stringify(T t2) {
        String json = GsonProtectorUtils.toJson(new Gson(), t2);
        Intrinsics.checkExpressionValueIsNotNull(json, "Gson().toJson(this)");
        return json;
    }

    public static final <T> JsonElement toJsonTree(T t2) {
        return GsonProtectorUtils.toJsonTree(new Gson(), t2);
    }
}
