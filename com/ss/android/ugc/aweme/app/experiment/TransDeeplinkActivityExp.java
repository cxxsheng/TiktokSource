package com.ss.android.ugc.aweme.app.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("trans_deeplink_activity_exp")
/* loaded from: classes.dex */
public final class TransDeeplinkActivityExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TransDeeplinkActivityExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.app.experiment.TransDeeplinkActivityExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "trans_deeplink_activity_exp", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ex.TransDeeplinkActivityExp$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
