package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_resource_url_valid_time")
/* loaded from: classes6.dex */
public final class ResourceUrlValidTimeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(312));

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
