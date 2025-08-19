package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_enter_chat_record_thread_pool_status_setting")
/* loaded from: classes29.dex */
public final class IMEnterChatRecordThreadPoolSetting {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("im_enter_chat_record_thread_pool_status_setting", true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(524));
}
