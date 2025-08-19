package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_inner_push_interaction_optimize")
/* loaded from: classes17.dex */
public final class InnerPushIntensifyActionAreaExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;

    @Group("仅将回复改为回复按钮，按钮偏小")
    public static final int STYLE_1 = 1;

    @Group("仅将回复改为回复按钮，按钮偏圆")
    public static final int STYLE_2 = 2;

    @Group("将右侧回复热区扩展并增加分割线")
    public static final int STYLE_3 = 3;

    @Group("线上样式 + 下拉手势进入")
    public static final int STYLE_4 = 4;
    public static final InnerPushIntensifyActionAreaExperiment INSTANCE = new InnerPushIntensifyActionAreaExperiment();
    public static final Lazy expValue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(732));

    @JvmStatic
    public static final int actionStyle() {
        return INSTANCE.getExpValue();
    }

    @JvmStatic
    public static final boolean canSlidePullDown() {
        if (INSTANCE.getExpValue() == 4) {
            return true;
        }
        return false;
    }

    private final int getExpValue() {
        return ((Number) expValue$delegate.getValue()).intValue();
    }
}
