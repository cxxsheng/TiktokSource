package com.ss.android.ugc.aweme.ad.base.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_live_data_observe_scatter_mob_disable")
/* loaded from: classes.dex */
public final class AdLiveDataObserveScatterMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdLiveDataObserveScatterMob$config$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.base.exp.AdLiveDataObserveScatterMob$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "ad_live_data_observe_scatter_mob_disable", 31744, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.exp1.AdLiveDataObserveScatterMob$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdLiveDataObserveScatterMob.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
