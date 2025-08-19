package com.ss.android.ugc.aweme.cjpay.preload.nfc.rdt;

import X.InterfaceC546690LPk;
import com.GlobalProxyLancet;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class NfcRdtPreloadProcessor extends AbsNfcPreloadProcessor {
    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final /* bridge */ /* synthetic */ InterfaceC546690LPk LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final String LJ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new NfcRdtPreloadProcessor$beforePreload$1(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcRdtPreloadProcessor(NfcRouteData nfcRouteData, CoroutineScope preloadStateScope) {
        super(nfcRouteData, preloadStateScope);
        Intrinsics.checkNotNullParameter(nfcRouteData, "nfcRouteData");
        Intrinsics.checkNotNullParameter(preloadStateScope, "preloadStateScope");
    }
}
