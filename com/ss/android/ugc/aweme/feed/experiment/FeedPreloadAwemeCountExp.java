package com.ss.android.ugc.aweme.feed.experiment;

import X.C1IIL;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_preload_count_exp")
/* loaded from: classes21.dex */
public final class FeedPreloadAwemeCountExp {
    public static final FeedPreloadAwemeCountExp LIZ = new FeedPreloadAwemeCountExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedPreloadAwemeCountExp$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedPreloadAwemeCountExp$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            if (C1IIL.LJFF()) {
                intValue = 4;
            } else {
                intValue = SettingsManager.getInstance().getIntValue("feed_preload_count_exp", 3);
            }
            return Integer.valueOf(intValue);
        }
    });
}
