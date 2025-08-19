package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_sdk_max_stranger_count_per_refresh")
/* loaded from: classes19.dex */
public final class SdkOptionsMaxStrangerCountPerRefreshSettings {
    public static final SdkOptionsMaxStrangerCountPerRefreshSettings INSTANCE = new SdkOptionsMaxStrangerCountPerRefreshSettings();

    @Group(isDefault = true, value = "Online")
    public static final int DEFAULT = CameraPositionSearchWaitTime.DEFAULT;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(94));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
