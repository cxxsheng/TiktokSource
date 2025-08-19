package com.ss.android.ugc.aweme.tools.infini.erase.utils;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("creative_edit_erase_switch")
/* loaded from: classes24.dex */
public final class EditEraseSwitch {

    @Group("默认不开启")
    public static final CreativeEditEraseConfig LIZ = new CreativeEditEraseConfig(false, 840, 30, 30, 3, 3, false, CameraPositionConfigMaxFrameSize.DEFAULT, 3, null, 9, 1, 1024, "点选消除", "涂抹消除", true, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(664));

    public static CreativeEditEraseConfig LIZ() {
        return (CreativeEditEraseConfig) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        return LIZ().getEnableDebugInfo();
    }

    public static boolean LIZLLL() {
        return LIZ().getEnableEditErase();
    }

    public static int LIZIZ() {
        if (LIZ().getUploadMaxSide() > 0) {
            return LIZ().getUploadMaxSide();
        }
        return CameraPositionConfigMaxFrameSize.DEFAULT;
    }
}
