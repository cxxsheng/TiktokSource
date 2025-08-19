package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("enable_camera_position")
/* loaded from: classes37.dex */
public final class CameraPositionTagSupportSwitch {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final CameraPositionTagSupportSwitch INSTANCE = new CameraPositionTagSupportSwitch();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(598));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
