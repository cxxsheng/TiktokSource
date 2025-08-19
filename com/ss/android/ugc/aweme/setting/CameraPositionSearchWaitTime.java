package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@SettingsKey("camera_position_search_wait_time_setting")
/* loaded from: classes32.dex */
public final class CameraPositionSearchWaitTime {

    @Group(isDefault = true)
    public static final int DEFAULT = 200;
    public static final CameraPositionSearchWaitTime INSTANCE = new CameraPositionSearchWaitTime();
    public static final Lazy waitTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(653));

    public final int getWaitTime() {
        return ((Number) waitTime$delegate.getValue()).intValue();
    }
}
