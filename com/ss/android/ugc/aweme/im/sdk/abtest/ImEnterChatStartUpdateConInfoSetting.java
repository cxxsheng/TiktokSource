package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_enter_chat_update_con_info_setting")
/* loaded from: classes29.dex */
public final class ImEnterChatStartUpdateConInfoSetting {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_enter_chat_update_con_info_setting", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(550));
}
