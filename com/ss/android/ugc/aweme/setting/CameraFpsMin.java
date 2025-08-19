package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("creative_tools_fps_degradation_min")
/* loaded from: classes9.dex */
public final class CameraFpsMin {
    public static final CameraFpsMin INSTANCE = new CameraFpsMin();

    /* renamed from: default, reason: not valid java name */
    @Group
    public static final int f58default = 7;

    @JvmStatic
    public static /* synthetic */ void getDefault$annotations() {
    }

    public static final int getDefault() {
        return f58default;
    }

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "creative_tools_fps_degradation_min", 31744, 7);
    }
}
