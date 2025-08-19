package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("friends_visible_privacy_tag_text")
/* loaded from: classes37.dex */
public final class FriendsVisiblePrivacyTagTextSetting {

    @Group(isDefault = true)
    public static final String LIZ;
    public static final Lazy LIZIZ;

    static {
        String str;
        if (PrivacyPermissionService.LIZIZ.LJIILJJIL().needChangeMutualFollowText()) {
            str = "互相关注可见";
        } else {
            str = "朋友可见";
        }
        LIZ = str;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(603));
    }
}
