package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1BJ6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_preview_boost")
/* loaded from: classes42.dex */
public final class C2PreviewBoostExp {

    @Group(isDefault = true, value = "无优化")
    public static final C1BJ6 LIZ = new C1BJ6(false, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(168));

    public static boolean LIZ() {
        return ((C1BJ6) LIZIZ.getValue()).LIZIZ();
    }
}
