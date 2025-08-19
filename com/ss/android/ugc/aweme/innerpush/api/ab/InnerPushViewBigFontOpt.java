package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("im_inner_push_view_big_font_optimize")
/* loaded from: classes.dex */
public final class InnerPushViewBigFontOpt {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;

    @Group("实验组1")
    public static final int EXP_1 = 1;

    @Group("实验组2")
    public static final int EXP_2 = 2;
    public static final InnerPushViewBigFontOpt INSTANCE = new InnerPushViewBigFontOpt();
    public static final Lazy expValue$delegate = LazyKt__LazyJVMKt.lazy((InnerPushViewBigFontOpt$expValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushViewBigFontOpt$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_inner_push_view_big_font_optimize", 31744, 0));
        }
    });

    private final int getExpValue() {
        return ((Number) expValue$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean isExp1() {
        if (INSTANCE.getExpValue() == 1) {
            return true;
        }
        return false;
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
