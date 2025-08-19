package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_face_drive_enable_async")
/* loaded from: classes2.dex */
public final class SupportFaceDriveSubmitAsyncTask {

    @Group("关闭")
    public static final boolean CLOSE = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final SupportFaceDriveSubmitAsyncTask INSTANCE = new SupportFaceDriveSubmitAsyncTask();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(547));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
