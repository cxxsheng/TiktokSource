package com.bytedance.bdp.app.miniapp.pkg.config;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadRuleItem {
    public final JSONObject LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public PreloadRuleItem(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 159));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 158));
    }
}
