package com.bytedance.bdp.app.miniapp.pkg.config;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubPackageItem {
    public final JSONObject LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final String getName() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-name>(...)");
        return (String) value;
    }

    public final String getRoot() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-root>(...)");
        return (String) value;
    }

    public SubPackageItem(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 163));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 161));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, BalanceExecutionNormalLow.ID));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 162));
    }
}
