package com.ss.android.ugc.aweme.experiment;

import X.C887703Se;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("video_detail_launch_opt_v5_ab")
/* loaded from: classes6.dex */
public final class VideoDetailLaunchOptAB {
    public static final VideoDetailLaunchOptAB LIZ = new VideoDetailLaunchOptAB();

    @Group(isDefault = true, value = "default")
    public static final LaunchConfig LIZIZ = new LaunchConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((VideoDetailLaunchOptAB$config$2) new Function0<LaunchConfig>() { // from class: com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LaunchConfig invoke() {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            VideoDetailLaunchOptAB.LIZ.getClass();
            LaunchConfig launchConfig = VideoDetailLaunchOptAB.LIZIZ;
            LaunchConfig launchConfig2 = (LaunchConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, VideoDetailLaunchOptAB.class, LaunchConfig.class, launchConfig);
            if (launchConfig2 == null && (launchConfig2 = (LaunchConfig) ABManager.getInstance().getValueSafely(true, "video_detail_launch_opt_v5_ab", 31744, LaunchConfig.class, launchConfig)) == null) {
                return launchConfig;
            }
            return launchConfig2;
        }
    });

    @JvmStatic
    public static final long LIZ() {
        return LIZIZ().LIZIZ();
    }

    public static final LaunchConfig LIZIZ() {
        return (LaunchConfig) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        if (!LIZIZ().LJFF()) {
            return false;
        }
        String[] strArrLIZLLL = LIZIZ().LIZLLL();
        if (strArrLIZLLL == null || strArrLIZLLL.length == 0) {
            return true;
        }
        if (str == null || str.length() == 0 || !ArraysKt___ArraysKt.contains(strArrLIZLLL, str)) {
            return false;
        }
        return true;
    }
}
