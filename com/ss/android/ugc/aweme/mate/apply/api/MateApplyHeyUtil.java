package com.ss.android.ugc.aweme.mate.apply.api;

import com.GlobalProxyLancet;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes54.dex */
public final class MateApplyHeyUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static Flow LIZ(String str) {
        return FlowKt.flowOn(FlowKt.flow(new MateApplyHeyUtil$report$1(str, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }
}
