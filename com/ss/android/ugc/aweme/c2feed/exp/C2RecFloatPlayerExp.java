package com.ss.android.ugc.aweme.c2feed.exp;

import X.C1BI2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_rec_float_window_exp")
/* loaded from: classes42.dex */
public final class C2RecFloatPlayerExp {

    @Group(isDefault = true, value = "线上")
    public static final C1BI2 LIZ = new C1BI2(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.arrayListOf(0, 4, 68), CollectionsKt__CollectionsKt.arrayListOf("click_bottom_homepage_tab"), false, false, false, true, true, PageSessionHandleDelay.DEFAULT, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(88));

    public static C1BI2 LIZ() {
        return (C1BI2) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZ() > 0) {
            return true;
        }
        return false;
    }
}
