package com.ss.android.ugc.aweme.feed;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_live_item_processor_switch")
/* loaded from: classes.dex */
public final class FeedLiveItemProcessorSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedLiveItemProcessorSwitch$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.FeedLiveItemProcessorSwitch$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedLiveItemProcessorSwitch.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("feed_live_item_processor_switch", "com/ss/android/ugc/aweme/feed/FeedLiveItemProcessorSwitch", "default", false));
        }
    });
}
