package com.ss.android.ugc.aweme.video.preload.experiment;

import X.C1654430t2s;
import X.C1IIL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("video_cover_preload_config")
/* loaded from: classes28.dex */
public final class VideoCoverPreloadExp {
    public static final VideoCoverPreloadExp LIZ = new VideoCoverPreloadExp();

    @Group(isDefault = true)
    public static final C1654430t2s LIZIZ = new C1654430t2s(false, false, false, 0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<C1654430t2s>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.VideoCoverPreloadExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1654430t2s invoke() {
            C1654430t2s c1654430t2s;
            if (C1IIL.LJFF()) {
                return new C1654430t2s(true, true, true, 10);
            }
            try {
                c1654430t2s = (C1654430t2s) ABManager.getInstance().getValueSafely(true, "video_cover_preload_config", 31744, C1654430t2s.class, VideoCoverPreloadExp.LIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.VideoCoverPreloadExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c1654430t2s != null) {
                return c1654430t2s;
            }
            return new C1654430t2s(false, false, false, 0);
        }
    });
}
