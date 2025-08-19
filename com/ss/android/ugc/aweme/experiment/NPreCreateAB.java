package com.ss.android.ugc.aweme.experiment;

import X.C3099011y;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("nita_pre_inflate")
/* loaded from: classes.dex */
public final class NPreCreateAB {

    @Group(english = "default", isDefault = true, value = "默认值")
    public static final C3099011y LIZ = new C3099011y();
    public static final C3099011y LIZIZ;
    public static final Lazy LIZJ;

    @JvmStatic
    public static final boolean LIZ() {
        return ((C3099011y) LIZJ.getValue()).LIZ();
    }

    static {
        C3099011y c3099011y = new C3099011y();
        c3099011y.LIZIZ();
        LIZIZ = c3099011y;
        LIZJ = LazyKt__LazyJVMKt.lazy((NPreCreateAB$config$2) new Function0<C3099011y>() { // from class: com.ss.android.ugc.aweme.experiment.NPreCreateAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C3099011y invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    C3099011y c3099011y2 = NPreCreateAB.LIZ;
                    C3099011y c3099011y3 = (C3099011y) aBManager.getValueSafely(true, "nita_pre_inflate", 31744, C3099011y.class, c3099011y2);
                    if (c3099011y3 == null) {
                        C3099011y c3099011y4 = NPreCreateAB.LIZ;
                        return c3099011y2;
                    }
                    return c3099011y3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.NPreCreateAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    C3099011y c3099011y5 = NPreCreateAB.LIZ;
                    return NPreCreateAB.LIZ;
                }
            }
        });
    }
}
