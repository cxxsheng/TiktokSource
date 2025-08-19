package com.bytedance.timon.network.impl.config;

import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class NetConfigManager {
    public static JsonObject LIZIZ;
    public static final NetConfigManager LIZJ = new NetConfigManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(316));

    public static JsonObject LIZ(String str) {
        JsonObject asJsonObject;
        if (LIZIZ == null) {
            return null;
        }
        Lazy lazy = LIZ;
        JsonObject jsonObject = (JsonObject) ((ConcurrentHashMap) lazy.getValue()).get(str);
        if (jsonObject == null) {
            JsonObject jsonObject2 = LIZIZ;
            if (jsonObject2 == null || (asJsonObject = jsonObject2.getAsJsonObject(str)) == null) {
                return null;
            }
            LIZJ.getClass();
            ((ConcurrentHashMap) lazy.getValue()).put(str, asJsonObject);
            return asJsonObject;
        }
        return jsonObject;
    }
}
