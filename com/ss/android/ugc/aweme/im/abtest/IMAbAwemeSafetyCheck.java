package com.ss.android.ugc.aweme.im.abtest;

import X.C2029807qX;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_aweme_safety_check")
/* loaded from: classes29.dex */
public final class IMAbAwemeSafetyCheck {

    @Group(isDefault = true, value = "线上对照")
    public static final C2029807qX LIZ = new C2029807qX(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(BalanceExecutionNormalLow.ID));
}
