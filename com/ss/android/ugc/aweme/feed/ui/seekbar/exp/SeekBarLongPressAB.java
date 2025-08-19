package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import X.C1681350tkI;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("long_press_enable_seek_bar")
/* loaded from: classes28.dex */
public final class SeekBarLongPressAB {

    @Group(isDefault = true, value = "线上对照")
    public static final C1681350tkI LIZ = new C1681350tkI(400, 48, 48, 58, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(418));

    public static C1681350tkI LIZ() {
        return (C1681350tkI) LIZIZ.getValue();
    }
}
