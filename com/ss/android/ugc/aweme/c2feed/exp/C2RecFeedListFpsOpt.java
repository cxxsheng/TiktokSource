package com.ss.android.ugc.aweme.c2feed.exp;

import X.C0MDA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("c2_rec_feed_list_fps_opt")
/* loaded from: classes6.dex */
public final class C2RecFeedListFpsOpt {

    @Group(isDefault = true, value = "无优化")
    public static final C0MDA LIZ = new C0MDA(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(48));

    public static C0MDA LIZ() {
        return (C0MDA) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZ() && LIZ().LIZLLL()) {
            return true;
        }
        return false;
    }
}
