package com.bytedance.android.livesdk.player.utils;

import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class PlayerGsonHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(574));

    public static Gson LIZ() {
        return (Gson) LIZ.getValue();
    }
}
