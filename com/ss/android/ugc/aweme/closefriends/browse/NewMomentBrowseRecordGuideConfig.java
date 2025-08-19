package com.ss.android.ugc.aweme.closefriends.browse;

import X.C1451805fV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

@SettingsKey("new_moment_browse_record_guide_alert_config")
/* loaded from: classes23.dex */
public final class NewMomentBrowseRecordGuideConfig {
    public static final NewMomentBrowseRecordGuideConfig LIZ = new NewMomentBrowseRecordGuideConfig();

    @Group(isDefault = true, value = "默认值")
    public static final C1451805fV LIZIZ = new C1451805fV();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(104));

    public static C1451805fV LIZ() {
        return (C1451805fV) LIZJ.getValue();
    }
}
