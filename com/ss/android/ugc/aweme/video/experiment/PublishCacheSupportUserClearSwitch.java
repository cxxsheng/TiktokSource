package com.ss.android.ugc.aweme.video.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("publish_cache_support_user_clear_switch")
/* loaded from: classes11.dex */
public final class PublishCacheSupportUserClearSwitch {
    public static final PublishCacheSupportUserClearSwitch INSTANCE = new PublishCacheSupportUserClearSwitch();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(697));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
