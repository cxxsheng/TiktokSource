package com.bytedance.ies.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_stranger_box_net_limit_refresh")
/* loaded from: classes.dex */
public final class ImStrangerBoxNetLimitRefreshExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImStrangerBoxNetLimitRefreshExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.ImStrangerBoxNetLimitRefreshExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                int intValue = ABManager.getInstance().getIntValue(true, "im_stranger_box_net_limit_refresh", 31744, 1);
                Lazy lazy = ImStrangerBoxNetLimitRefreshExperiment.LIZ;
                if (intValue != 0) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.ImStrangerBoxNetLimitRefreshExperiment$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
