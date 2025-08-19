package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("player_setting_first_video_use_surface_view")
/* loaded from: classes17.dex */
public final class FirstVideoUseSurfaceViewExp {
    public static final FirstVideoUseSurfaceViewExp LIZ = new FirstVideoUseSurfaceViewExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FirstVideoUseSurfaceViewExp$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FirstVideoUseSurfaceViewExp$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "player_setting_first_video_use_surface_view", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.FirstVideoUseSurfaceViewExp$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                FirstVideoUseSurfaceViewExp firstVideoUseSurfaceViewExp = FirstVideoUseSurfaceViewExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
