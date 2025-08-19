package com.ss.android.ugc.aweme.detail.experiment;

import X.C0OD7;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("detail_drag_exit_ml_video")
/* loaded from: classes22.dex */
public final class DetailDragExitABV2 {

    @Group("默认")
    public static final C0OD7 LIZ = new C0OD7(false, false, true, false, false, false);

    @Group(isDefault = true, value = "默认")
    public static final C0OD7 LIZIZ = new C0OD7(true, false, false, true, true, false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS326S0000000_28.get$arr$(255));

    public static C0OD7 LIZ() {
        return (C0OD7) LIZJ.getValue();
    }
}
