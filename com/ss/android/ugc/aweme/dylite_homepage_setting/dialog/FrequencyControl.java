package com.ss.android.ugc.aweme.dylite_homepage_setting.dialog;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class FrequencyControl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(249));

    public final long LIZ() {
        return LIZIZ().getLong("first_show_time", 0L);
    }

    public final Keva LIZIZ() {
        return (Keva) this.LIZ.getValue();
    }
}
