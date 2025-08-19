package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("hangout_longpress_panel_config")
/* loaded from: classes42.dex */
public final class HangoutLongPressPanelAB {

    @Group(isDefault = true, value = "长按面板配置")
    public static final HangoutLongPressPanelConfig LIZ = new HangoutLongPressPanelConfig(3, new HangoutLongPressPanelTexts(null, null, null, null, null, null, null, null, 255, null));
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(6));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(7));
    }
}
