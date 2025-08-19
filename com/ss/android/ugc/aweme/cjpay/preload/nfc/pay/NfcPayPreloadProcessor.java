package com.ss.android.ugc.aweme.cjpay.preload.nfc.pay;

import X.C0LRG;
import X.C0LRH;
import X.C0LRI;
import X.C0LRJ;
import X.C467510IEw;
import X.InterfaceC546690LPk;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class NfcPayPreloadProcessor extends AbsNfcPreloadProcessor {
    public final C0LRI LIZJ;
    public final C0LRJ LIZLLL;
    public final C467510IEw LJ;

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final InterfaceC546690LPk LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final void LIZ() {
        LJFF(new ALambdaS870S0100000_39(this, 475));
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final boolean LIZJ() {
        this.LIZJ.getClass();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0LRG c0lrg = C0LRH.LIZ;
        C0LRG c0lrg2 = (C0LRG) settingsManager.getValueSafely("cj_nfc_config", C0LRG.class, c0lrg);
        if (c0lrg2 != null) {
            c0lrg = c0lrg2;
        }
        if (c0lrg.LIZ() && (!StringsKt__StringsKt.isBlank(r4.LIZ.getToken())) && (!StringsKt__StringsKt.isBlank(r4.LIZ.getTid()))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor
    public final String LJ() {
        C0LRJ c0lrj = this.LIZLLL;
        c0lrj.getClass();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(curUserId);
            sb.append(c0lrj.LIZ.getToken());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcPayPreloadProcessor(NfcRouteData nfcRouteData, CoroutineScope preloadStateScope) {
        super(nfcRouteData, preloadStateScope);
        Intrinsics.checkNotNullParameter(nfcRouteData, "nfcRouteData");
        Intrinsics.checkNotNullParameter(preloadStateScope, "preloadStateScope");
        this.LIZJ = new C0LRI(nfcRouteData);
        this.LIZLLL = new C0LRJ(nfcRouteData);
        this.LJ = new C467510IEw(nfcRouteData);
    }
}
