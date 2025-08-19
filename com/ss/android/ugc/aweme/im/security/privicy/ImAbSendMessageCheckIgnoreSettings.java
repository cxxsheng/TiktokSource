package com.ss.android.ugc.aweme.im.security.privicy;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_ab_send_message_check_ignore_settings")
/* loaded from: classes29.dex */
public final class ImAbSendMessageCheckIgnoreSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(692));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
