package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_ad_native_btn_hide_desc")
/* loaded from: classes.dex */
public final class NativeButtonHideDescAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NativeButtonHideDescAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "enable_ad_native_btn_hide_desc", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ex.NativeButtonHideDescAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = NativeButtonHideDescAB.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (((Number) LIZ.getValue()).intValue() == 1 && !CommonAdUtilsKt.LJIIJ(aweme)) {
            return true;
        }
        return false;
    }
}
