package com.ss.android.ugc.aweme.listen.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("listen_feed_simple_style")
/* loaded from: classes.dex */
public final class ListenAwemePlayerUISimplityOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ListenAwemePlayerUISimplityOptExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "listen_feed_simple_style", 31744, 0) == 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ListenAwemePlayerUISimplityOptExperiment$style$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment$style$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_feed_simple_style", 31744, 0));
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ListenAwemePlayerUISimplityOptExperiment$isPlayModeUp$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment$isPlayModeUp$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_feed_simple_style", 31744, 0))));
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ListenAwemePlayerUISimplityOptExperiment$isAlarmUp$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment$isAlarmUp$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "listen_feed_simple_style", 31744, 0) != 3) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
