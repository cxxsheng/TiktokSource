package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("libra_pad_mix_video_multi_screen")
/* loaded from: classes.dex */
public final class PadMixVideoMultiScreenExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadMixVideoMultiScreenExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner.PadMixVideoMultiScreenExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            int i = 1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "libra_pad_mix_video_multi_screen", 31744, -1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.gen6.compilation_inner.PadMixVideoMultiScreenExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                intValue = -1;
            }
            if (intValue == -1) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!IPadCommonServiceDelegate.INSTANCE.LJFF()) {
                    i = 0;
                }
            } else {
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
