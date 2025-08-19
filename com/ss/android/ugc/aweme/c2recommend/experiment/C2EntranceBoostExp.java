package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2206961BJb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_entrance_boost")
/* loaded from: classes42.dex */
public final class C2EntranceBoostExp {

    @Group(isDefault = true, value = "无优化")
    public static final C2206961BJb LIZ = new C2206961BJb(false, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(152));

    public static boolean LIZ() {
        return ((C2206961BJb) LIZIZ.getValue()).LIZIZ();
    }
}
