package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("im_inner_push_refactor_opt")
/* loaded from: classes40.dex */
public final class InnerPushIMRefactorOpt {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;
    public static final InnerPushIMRefactorOpt INSTANCE = new InnerPushIMRefactorOpt();

    @Group("实验组1：平迁")
    public static final int EXP_1 = 1;

    @Group("实验组2：双端对齐")
    public static final int EXP_2 = 2;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(693));

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean enable() {
        if (getValue() != DEFAULT) {
            return true;
        }
        return false;
    }

    public final boolean isExp1() {
        if (getValue() == EXP_1) {
            return true;
        }
        return false;
    }

    public final boolean isExp2() {
        if (getValue() == EXP_2) {
            return true;
        }
        return false;
    }
}
