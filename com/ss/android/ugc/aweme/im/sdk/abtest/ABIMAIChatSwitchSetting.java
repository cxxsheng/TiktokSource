package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_private_chat_ai_reply_switch")
/* loaded from: classes31.dex */
public final class ABIMAIChatSwitchSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(413));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
