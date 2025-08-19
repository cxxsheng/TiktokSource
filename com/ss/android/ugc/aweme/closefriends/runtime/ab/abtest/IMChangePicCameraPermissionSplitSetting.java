package com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@SettingsKey("im_change_pic_camera_permission_split")
/* loaded from: classes30.dex */
public final class IMChangePicCameraPermissionSplitSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(126));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
