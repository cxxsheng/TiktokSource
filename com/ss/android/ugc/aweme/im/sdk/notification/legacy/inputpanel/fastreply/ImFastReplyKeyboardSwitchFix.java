package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_fast_reply_keyboard_switch_fix")
/* loaded from: classes31.dex */
public final class ImFastReplyKeyboardSwitchFix {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(602));
        LIZ = lazy;
        if (((Number) lazy.getValue()).longValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
