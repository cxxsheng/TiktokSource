package com.ss.android.ugc.aweme.video.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_player_bmf_sr_plugin_delay")
/* loaded from: classes.dex */
public final class PlayerBmfSrPluginDelayExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayerBmfSrPluginDelayExp$delayInS$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrPluginDelayExp$delayInS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "enable_player_bmf_sr_plugin_delay", 31744, 0L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerBmfSrPluginDelayExp$delayInS$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = PlayerBmfSrPluginDelayExp.LIZ;
                longValue = 0;
            }
            return Long.valueOf(longValue);
        }
    });
}
