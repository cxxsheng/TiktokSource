package com.ss.android.ugc.aweme.feed.mensa.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_long_desc_text_future_thread")
/* loaded from: classes.dex */
public final class FeedLongDescTextFutureThreadOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedLongDescTextFutureThreadOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.mensa.config.FeedLongDescTextFutureThreadOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            try {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_long_desc_text_future_thread", 31744, 0));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.con1.FeedLongDescTextFutureThreadOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
    });
}
