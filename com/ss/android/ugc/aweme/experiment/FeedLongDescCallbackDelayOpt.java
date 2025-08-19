package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_long_desc_callback_delay")
/* loaded from: classes.dex */
public final class FeedLongDescCallbackDelayOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedLongDescCallbackDelayOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FeedLongDescCallbackDelayOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            try {
                boolean z = false;
                if (ABManager.getInstance().getIntValue(true, "feed_long_desc_callback_delay", 31744, 0) == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.FeedLongDescCallbackDelayOpt$isEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return Boolean.FALSE;
            }
        }
    });
}
