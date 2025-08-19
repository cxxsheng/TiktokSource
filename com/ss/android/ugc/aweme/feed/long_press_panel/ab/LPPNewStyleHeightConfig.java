package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import X.C1091130eOK;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("lpp_style_for_play_control_height_config")
/* loaded from: classes18.dex */
public final class LPPNewStyleHeightConfig {

    @Group(isDefault = true, value = "高度配置")
    public static final C1091130eOK LIZ = new C1091130eOK(0.3f, 0.66f, 0.4f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(387));

    public static C1091130eOK LIZIZ() {
        return (C1091130eOK) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (LIZIZ().LIZ() == LIZIZ().LIZIZ()) {
            return true;
        }
        return false;
    }
}
