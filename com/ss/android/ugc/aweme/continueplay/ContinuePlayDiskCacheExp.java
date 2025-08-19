package com.ss.android.ugc.aweme.continueplay;

import X.C526090KdQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("revisit_play_progress_local_record_config")
/* loaded from: classes28.dex */
public final class ContinuePlayDiskCacheExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C526090KdQ LIZ = new C526090KdQ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(117));

    public static C526090KdQ LIZIZ() {
        return (C526090KdQ) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (ContinuePlayConditionOpt.LIZ() && LIZIZ().LIZ() == 1) {
            return true;
        }
        return false;
    }
}
