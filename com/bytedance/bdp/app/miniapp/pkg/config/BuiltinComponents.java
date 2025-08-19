package com.bytedance.bdp.app.miniapp.pkg.config;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BuiltinComponents {
    public final Lazy LIZ;

    public BuiltinComponents(JSONObject builtinComponentsJo) {
        Intrinsics.checkNotNullParameter(builtinComponentsJo, "builtinComponentsJo");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(builtinComponentsJo, 143));
    }
}
