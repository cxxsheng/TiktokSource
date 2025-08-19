package com.ss.android.ugc.aweme.cjpay.preload.nfc.processor;

import X.InterfaceC546690LPk;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public abstract class AbsNfcPreloadProcessor {
    public final NfcRouteData LIZ;
    public final CoroutineScope LIZIZ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract boolean LIZJ();

    public abstract InterfaceC546690LPk LIZLLL();

    public abstract String LJ();

    public abstract void LJII();

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CJHelper.LIZJ().e("NfcPreloadProcessor", msg);
    }

    public final void LJFF(Function0<Unit> invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new AbsNfcPreloadProcessor$launch$1(invoker, null), 3, null);
    }

    public AbsNfcPreloadProcessor(NfcRouteData nfcRouteData, CoroutineScope preloadStateScope) {
        Intrinsics.checkNotNullParameter(nfcRouteData, "nfcRouteData");
        Intrinsics.checkNotNullParameter(preloadStateScope, "preloadStateScope");
        this.LIZ = nfcRouteData;
        this.LIZIZ = preloadStateScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIIIIZZ(com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor r13, kotlin.jvm.functions.Function2<? super com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor.LJIIIIZZ(com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
