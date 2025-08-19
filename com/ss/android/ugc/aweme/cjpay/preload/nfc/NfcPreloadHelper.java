package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.C0LR1;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class NfcPreloadHelper {
    public static C0LR1 LIZ;
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());

    public static void LIZ(String str) {
        CJHelper.LIZJ().i("NfcPreloadHelper", str);
    }

    public static void LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new NfcPreloadHelper$preload$1(intent, null), 3, null);
    }
}
