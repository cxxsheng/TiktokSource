package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_native_btn_show_with_bling_anim")
/* loaded from: classes.dex */
public final class NativeButtonShowWithBlingAnimAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NativeButtonShowWithBlingAnimAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonShowWithBlingAnimAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_native_btn_show_with_bling_anim", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ex.NativeButtonShowWithBlingAnimAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = NativeButtonShowWithBlingAnimAB.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (!aweme.isAd() || awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.pricingType == 2 || CommonAdDataBaseUtils.LJJJ(aweme)) {
            return false;
        }
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
