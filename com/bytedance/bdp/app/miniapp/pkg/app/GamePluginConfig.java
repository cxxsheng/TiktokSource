package com.bytedance.bdp.app.miniapp.pkg.app;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GamePluginConfig {
    public final JSONObject LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public GamePluginConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 70));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 71));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 69));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 68));
    }
}
