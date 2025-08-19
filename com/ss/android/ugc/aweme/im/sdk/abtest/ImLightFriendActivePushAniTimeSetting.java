package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_light_friend_active_push_time_key")
/* loaded from: classes44.dex */
public final class ImLightFriendActivePushAniTimeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(257));

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
