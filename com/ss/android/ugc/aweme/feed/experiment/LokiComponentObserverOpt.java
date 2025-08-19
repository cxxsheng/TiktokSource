package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_loki_components_observer_opt")
/* loaded from: classes.dex */
public final class LokiComponentObserverOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LokiComponentObserverOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.LokiComponentObserverOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_loki_components_observer_opt", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.LokiComponentObserverOpt$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
