package com.ss.android.ugc.aweme.ad.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_special_card_load_time")
/* loaded from: classes.dex */
public final class AdSpecialCardLoadTimeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdSpecialCardLoadTimeExp$loadTime$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.ab.AdSpecialCardLoadTimeExp$loadTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1000;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "ad_special_card_load_time", 31744, 1000);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ab.AdSpecialCardLoadTimeExp$loadTime$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdSpecialCardLoadTimeExp.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
