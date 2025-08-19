package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("login_and_contact_guide_config")
/* loaded from: classes13.dex */
public final class LoginAndContactGuideSettings {

    @Group
    public static final LoginAndContactGuideConfig LIZ = new LoginAndContactGuideConfig(3, 3, 4, 2, 14, "发现抖音朋友", "登录后才能找到朋友，查看朋友发布的作品，收到朋友分享的视频。", "继续", "拒绝", "登录，发现更多抖音中的朋友", "发现通讯录朋友", "看看哪些通讯录朋友也在用抖音");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(493));

    public static LoginAndContactGuideConfig LIZ() {
        return (LoginAndContactGuideConfig) LIZIZ.getValue();
    }
}
