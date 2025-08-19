package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("inner_push_avoid_status")
/* loaded from: classes17.dex */
public final class InnerPushAvoidADExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;

    @Group("实验组1，广告播完后出")
    public static final int EXP_1 = 1;

    @Group("实验组2，广告播完且首帧完成后出")
    public static final int EXP_2 = 2;
    public static final InnerPushAvoidADExperiment INSTANCE = new InnerPushAvoidADExperiment();
    public static final Lazy expValue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(731));

    private final int getExpValue() {
        return ((Number) expValue$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean isExp2() {
        if (INSTANCE.getExpValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (INSTANCE.getExpValue() != 0) {
            return true;
        }
        return false;
    }
}
