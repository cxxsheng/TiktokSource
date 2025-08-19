package com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_public_group_entry_settings_for_entry_group")
/* loaded from: classes31.dex */
public final class IMGroupReviewSetting {

    @Group(isDefault = true)
    public static final GroupReviewTotalConfig LIZ = new GroupReviewTotalConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(361));

    public static GroupReviewTotalConfig LIZ() {
        return (GroupReviewTotalConfig) LIZIZ.getValue();
    }
}
