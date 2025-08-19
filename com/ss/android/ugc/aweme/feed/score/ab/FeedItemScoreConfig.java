package com.ss.android.ugc.aweme.feed.score.ab;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feed_item_score_ratio")
/* loaded from: classes12.dex */
public final class FeedItemScoreConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(505));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(BuildConfig.VERSION_CODE));

    public static float LIZ() {
        return ((Number) LIZ.getValue()).floatValue();
    }
}
