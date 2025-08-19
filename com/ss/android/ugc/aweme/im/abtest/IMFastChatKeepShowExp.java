package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_feed_quick_msg_dismiss_optimize")
/* loaded from: classes.dex */
public final class IMFastChatKeepShowExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMFastChatKeepShowExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "im_feed_quick_msg_dismiss_optimize", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMFastChatKeepShowExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (LIZIZ() != 0 && LIZIZ() != 1) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
