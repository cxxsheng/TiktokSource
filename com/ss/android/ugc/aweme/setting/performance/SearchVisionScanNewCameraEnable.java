package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("search_vision_scan_new_camera_enable")
/* loaded from: classes9.dex */
public final class SearchVisionScanNewCameraEnable {
    public static final SearchVisionScanNewCameraEnable INSTANCE = new SearchVisionScanNewCameraEnable();

    @Group("打开")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(456));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
