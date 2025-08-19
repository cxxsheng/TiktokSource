package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_camera_create_lazy_time_key")
/* loaded from: classes17.dex */
public final class ImCameraLazyTimeExperiment {

    @Group(isDefault = true, value = "首帧结束")
    public static final int DEFAULT = 0;
    public static final ImCameraLazyTimeExperiment INSTANCE = new ImCameraLazyTimeExperiment();

    @Group("动画结束")
    public static final int V1 = 1;
    public static final Lazy isFrameAvailable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(835));

    public final boolean isFrameAvailable() {
        return ((Boolean) isFrameAvailable$delegate.getValue()).booleanValue();
    }
}
