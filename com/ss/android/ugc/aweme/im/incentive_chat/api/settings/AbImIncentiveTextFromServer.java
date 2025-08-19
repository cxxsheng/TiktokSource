package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_incentive_chat_card_text_is_from_server")
/* loaded from: classes44.dex */
public final class AbImIncentiveTextFromServer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(231));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
