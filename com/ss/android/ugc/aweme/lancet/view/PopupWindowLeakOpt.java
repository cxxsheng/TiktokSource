package com.ss.android.ugc.aweme.lancet.view;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("popup_window_leak_opt")
/* loaded from: classes37.dex */
public final class PopupWindowLeakOpt {

    @Group("All")
    public static final int ALL = 2;

    @Group("Detail")
    public static final int DETAIL = 1;

    @Group(isDefault = true, value = "线上对照")
    public static final int GROUP_A = 0;
    public static final PopupWindowLeakOpt INSTANCE = new PopupWindowLeakOpt();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(454));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(451));
    public static final Lazy forAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(452));
    public static final Lazy forDetail$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(453));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getForAll() {
        return ((Boolean) forAll$delegate.getValue()).booleanValue();
    }

    public final boolean getForDetail() {
        return ((Boolean) forDetail$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
