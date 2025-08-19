package com.ss.android.ugc.aweme.live_ad.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_hotsoonR_single_row_draw_ad_event")
/* loaded from: classes.dex */
public final class HotsoonRSingleRowAdEventAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HotsoonRSingleRowAdEventAB$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowAdEventAB$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_hotsoonR_single_row_draw_ad_event", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ab.HotsoonRSingleRowAdEventAB$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
