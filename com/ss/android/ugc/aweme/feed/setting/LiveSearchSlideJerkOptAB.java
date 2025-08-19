package com.ss.android.ugc.aweme.feed.setting;

import X.C927530a8S;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_search_slide_jerk_opt")
/* loaded from: classes16.dex */
public final class LiveSearchSlideJerkOptAB {

    @Group(isDefault = true, value = "默认")
    public static final C927530a8S LIZ = new C927530a8S();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(826));

    @JvmStatic
    public static final boolean LIZ() {
        C927530a8S c927530a8S = (C927530a8S) LIZIZ.getValue();
        if (c927530a8S != null && c927530a8S.LIZLLL()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        C927530a8S c927530a8S = (C927530a8S) LIZIZ.getValue();
        if (c927530a8S != null && c927530a8S.LJ()) {
            return true;
        }
        return false;
    }
}
