package com.ss.android.ugc.aweme.shortvideo.payment.util;

import X.InterfaceC2318008vv;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class PaymentMusicCheckUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, InterfaceC2318008vv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PaymentMusicCheckUtils$getMusicCheckResponse$1(str, callback, null), 3, null);
    }
}
