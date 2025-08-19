package com.ss.android.ugc.campaign.coin.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dy_pendant_center_activity_change_opt")
/* loaded from: classes.dex */
public final class PendantCenterActivityChangeOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PendantCenterActivityChangeOptExp$open$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.campaign.coin.exp.PendantCenterActivityChangeOptExp$open$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "dy_pendant_center_activity_change_opt", 31744, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.exp1.PendantCenterActivityChangeOptExp$open$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = PendantCenterActivityChangeOptExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
