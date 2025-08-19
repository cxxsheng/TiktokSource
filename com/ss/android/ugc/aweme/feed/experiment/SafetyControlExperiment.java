package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SafetyControlExperiment {
    public static Boolean LIZIZ;
    public static Boolean LIZJ;
    public static final boolean LJI;
    public static final SafetyControlExperiment LIZ = new SafetyControlExperiment();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((SafetyControlExperiment$isNeedVideoPlayCheckTimeout$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment$isNeedVideoPlayCheckTimeout$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "is_need_video_play_check_timeout", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((SafetyControlExperiment$isNeedVideoPlayCheckTimeoutInterval$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment$isNeedVideoPlayCheckTimeoutInterval$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_play_check_timeout_interval", 31744, 480));
        }
    });
    public static final int LJFF = 6;

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_play_check_story_delete", 31744, 1) != 1) {
            z = false;
        }
        LJI = z;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZJ == null) {
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "is_need_familiar_video_play_check", 31744, false)) {
                z = false;
            }
            LIZJ = Boolean.valueOf(z);
        }
        Boolean bool = LIZJ;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZIZ == null) {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "is_need_video_play_check", 31744, 1) != 1) {
                z = false;
            }
            LIZIZ = Boolean.valueOf(z);
        }
        Boolean bool = LIZIZ;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }
}
