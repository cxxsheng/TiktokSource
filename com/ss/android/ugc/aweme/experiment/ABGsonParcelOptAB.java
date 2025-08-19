package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ab_gson_parcel_opt_ab")
/* loaded from: classes.dex */
public final class ABGsonParcelOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABGsonParcelOptAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "ab_gson_parcel_opt_ab", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ABGsonParcelOptAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) > 0) {
            return true;
        }
        return false;
    }
}
