package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@SettingsKey("camera_position_config_request_cache_count_setting")
/* loaded from: classes32.dex */
public final class CameraPositionConfigRequestCacheCount {

    @Group(isDefault = true)
    public static final int DEFAULT = 3;
    public static final CameraPositionConfigRequestCacheCount INSTANCE = new CameraPositionConfigRequestCacheCount();
    public static final Lazy count$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(651));

    public final int getCount() {
        return ((Number) count$delegate.getValue()).intValue();
    }
}
