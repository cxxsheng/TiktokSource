package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("hangout_feed_preload_config")
/* loaded from: classes13.dex */
public final class HangoutFeedPreloadConfig {

    @Group
    public static final HangoutFeedPreloadData LIZ = new HangoutFeedPreloadData(6, 0, 512000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(131));
}
