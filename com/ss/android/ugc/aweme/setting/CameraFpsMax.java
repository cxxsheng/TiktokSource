package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("creative_tools_fps_degradation_max")
/* loaded from: classes9.dex */
public final class CameraFpsMax {
    public static final CameraFpsMax INSTANCE = new CameraFpsMax();

    /* renamed from: default, reason: not valid java name */
    @Group
    public static final int f57default = 30;

    @JvmStatic
    public static /* synthetic */ void getDefault$annotations() {
    }

    public static final int getDefault() {
        return f57default;
    }

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "creative_tools_fps_degradation_max", 31744, 30);
    }
}
