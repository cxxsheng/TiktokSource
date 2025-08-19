package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.view;

import X.C01SQ;
import X.C0NPL;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ViewConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(544));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(545));

    public static C0NPL LIZIZ() {
        return (C0NPL) LIZIZ.getValue();
    }

    public static Integer LIZ(String rgbaString) {
        Intrinsics.checkNotNullParameter(rgbaString, "rgbaString");
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C01SQ.LIZ(rgbaString)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.v.vie43", "gcolfrg", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
