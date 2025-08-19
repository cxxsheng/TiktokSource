package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("video_detail_nita_preload_v4")
/* loaded from: classes.dex */
public final class VideoDetailNitaPreloadV4 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoDetailNitaPreloadV4$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            try {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_detail_nita_preload_v4", 31744, 0));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.VideoDetailNitaPreloadV4$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }
}
