package com.ss.android.ugc.aweme.ml.video.ab;

import X.C3251017u;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("homepage_mediumvideo_skeleton_background_opt")
/* loaded from: classes.dex */
public final class MLChannelSkeletonBackgroundOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C3251017u LIZ = new C3251017u();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MLChannelSkeletonBackgroundOpt$config$2) new Function0<C3251017u>() { // from class: com.ss.android.ugc.aweme.ml.video.ab.MLChannelSkeletonBackgroundOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C3251017u invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C3251017u c3251017u = MLChannelSkeletonBackgroundOpt.LIZ;
                C3251017u c3251017u2 = (C3251017u) aBManager.getValueSafely(true, "homepage_mediumvideo_skeleton_background_opt", 31744, C3251017u.class, c3251017u);
                if (c3251017u2 == null) {
                    C3251017u c3251017u3 = MLChannelSkeletonBackgroundOpt.LIZ;
                    return c3251017u;
                }
                return c3251017u2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.ab.MLChannelSkeletonBackgroundOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C3251017u c3251017u4 = MLChannelSkeletonBackgroundOpt.LIZ;
                return MLChannelSkeletonBackgroundOpt.LIZ;
            }
        }
    });
}
