package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_group_chat_config")
/* loaded from: classes31.dex */
public final class IMGroupChatConfigSetting {

    @Group(isDefault = true)
    public static final GroupChatConfig LIZ = new GroupChatConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(280));

    public static GroupChatConfig LIZ() {
        return (GroupChatConfig) LIZIZ.getValue();
    }
}
