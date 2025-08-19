package com.ss.android.ugc.aweme.experiment;

import X.C21634819ex;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("motion_event_filter_v2")
/* loaded from: classes.dex */
public final class MotionEventFilterV2AB {

    @Group(english = "default", isDefault = true, value = "默认值")
    public static final C21634819ex LIZ = new C21634819ex();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MotionEventFilterV2AB$config$2) new Function0<C21634819ex>() { // from class: com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C21634819ex invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C21634819ex c21634819ex = MotionEventFilterV2AB.LIZ;
                C21634819ex c21634819ex2 = (C21634819ex) aBManager.getValueSafely(true, "motion_event_filter_v2", 31744, C21634819ex.class, c21634819ex);
                if (c21634819ex2 == null) {
                    C21634819ex c21634819ex3 = MotionEventFilterV2AB.LIZ;
                    return c21634819ex;
                }
                return c21634819ex2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.MotionEventFilterV2AB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                C21634819ex c21634819ex4 = MotionEventFilterV2AB.LIZ;
                return MotionEventFilterV2AB.LIZ;
            }
        }
    });

    public static final C21634819ex LIZ() {
        return (C21634819ex) LIZIZ.getValue();
    }
}
