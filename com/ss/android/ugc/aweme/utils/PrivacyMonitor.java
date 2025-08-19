package com.ss.android.ugc.aweme.utils;

import X.C821330W3s;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class PrivacyMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C821330W3s data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PrivacyMonitor$monitorRequest$1(data, null), 2, null);
    }
}
