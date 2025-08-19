package com.ss.android.ugc.aweme.specact.mesentra;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ug_notice_optimize")
/* loaded from: classes.dex */
public final class MessageEntranceAbManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MessageEntranceAbManager$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceAbManager$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "ug_notice_optimize", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.MessageEntranceAbManager$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
