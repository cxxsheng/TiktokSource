package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@SettingsKey("camera_position_search_page_size_setting")
/* loaded from: classes32.dex */
public final class CameraPositionSearchPageSize {

    @Group(isDefault = true)
    public static final int DEFAULT = 20;
    public static final CameraPositionSearchPageSize INSTANCE = new CameraPositionSearchPageSize();
    public static final Lazy size$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(652));

    public final int getSize() {
        return ((Number) size$delegate.getValue()).intValue();
    }
}
