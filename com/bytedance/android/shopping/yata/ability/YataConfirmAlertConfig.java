package com.bytedance.android.shopping.yata.ability;

import X.C969660bEP;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;

/* loaded from: classes17.dex */
public final class YataConfirmAlertConfig {
    public final Map<String, Object> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 15));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 13));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 14));

    public final C969660bEP LIZ() {
        return (C969660bEP) this.LIZIZ.getValue();
    }

    public YataConfirmAlertConfig(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
