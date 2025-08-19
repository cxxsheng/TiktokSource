package com.ss.android.ugc.aweme.closefriends.dialog;

import X.C1452105fY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

@SettingsKey("close_friends_explanation_alert_config")
/* loaded from: classes23.dex */
public final class CloseFriendsExplanationConfig {
    public static final CloseFriendsExplanationConfig LIZ = new CloseFriendsExplanationConfig();

    @Group(isDefault = true, value = "默认值")
    public static final C1452105fY LIZIZ = new C1452105fY("关于密友", "标记你的朋友为密友", "有些内容，只分享给最亲密的人看", "快速识别密友发布的内容", "密友可见的内容会有紫色的特殊标记", "我知道了");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(106));

    public static C1452105fY LIZ() {
        return (C1452105fY) LIZJ.getValue();
    }
}
