package com.ss.android.ugc.aweme.xtab.newtab.experiments;

import X.C931980aFd;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_tab_new_performance_opt_setting")
/* loaded from: classes16.dex */
public final class LiveTabPerformanceOptSetting {

    @Group(isDefault = true, value = "默认")
    public static final C931980aFd LIZ = new C931980aFd();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1012));

    public static C931980aFd LIZIZ() {
        return (C931980aFd) LIZIZ.getValue();
    }

    public static boolean LIZ(int i) {
        if (LIZIZ().LIZIZ() > 0 && (LIZIZ().LIZIZ() & i) == i) {
            return true;
        }
        return false;
    }
}
