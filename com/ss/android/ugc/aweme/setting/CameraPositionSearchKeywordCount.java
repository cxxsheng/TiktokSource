package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("camera_position_search_keyword_count_setting")
/* loaded from: classes33.dex */
public final class CameraPositionSearchKeywordCount {

    @Group(isDefault = true)
    public static final int DEFAULT = 15;
    public static final CameraPositionSearchKeywordCount INSTANCE = new CameraPositionSearchKeywordCount();
    public static final Lazy count$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(660));

    public final int getCount() {
        return ((Number) count$delegate.getValue()).intValue();
    }
}
