package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C1676110tbq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("tmg_feed_game_config")
/* loaded from: classes28.dex */
public final class FeedDirectPlayGameConfig {

    @Group(isDefault = true, value = "默认")
    public static final C1676110tbq LIZ = new C1676110tbq(Boolean.TRUE, 2, 5, 2000L, 10, Boolean.FALSE, Boolean.TRUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(495));

    public static C1676110tbq LIZ() {
        return (C1676110tbq) LIZIZ.getValue();
    }
}
