package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("disable_auto_play")
/* loaded from: classes.dex */
public final class MixAutoPlayExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((MixAutoPlayExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.components.absettings.MixAutoPlayExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "disable_auto_play", 31744, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.abs1.MixAutoPlayExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Integer.valueOf(intValue);
            }
        });
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
