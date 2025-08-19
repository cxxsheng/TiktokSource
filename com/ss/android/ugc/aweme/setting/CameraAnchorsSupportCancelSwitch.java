package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("studio_enable_camera_support_cancel_anchor")
/* loaded from: classes40.dex */
public final class CameraAnchorsSupportCancelSwitch {

    @Group(isDefault = true, value = "关闭")
    public static final boolean CLOSE = false;

    @Group("开启")
    public static final boolean OPEN = true;
    public static final CameraAnchorsSupportCancelSwitch INSTANCE = new CameraAnchorsSupportCancelSwitch();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(870));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
