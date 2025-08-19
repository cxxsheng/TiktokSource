package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415800GBz;
import X.InterfaceC415580GBd;
import X.InterfaceC415770GBw;
import X.InterfaceC415790GBy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class PreConnectControllerKt$preConnectController$1 implements InterfaceC415580GBd {
    public volatile InterfaceC415770GBw LIZ;

    @Override // X.InterfaceC415770GBw
    public final void pause() {
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectControllerKt$preConnectController$1$pause$1(this, null), 2);
    }

    @Override // X.InterfaceC415770GBw
    public final void start() {
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectControllerKt$preConnectController$1$start$1(this, null), 2);
    }

    @Override // X.InterfaceC415580GBd
    public final boolean LIZ(InterfaceC415790GBy listener) {
        InterfaceC415580GBd interfaceC415580GBd;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == null) {
            C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectControllerKt$preConnectController$1$addListener$1(this, listener, null), 2);
            return true;
        }
        InterfaceC415770GBw interfaceC415770GBw = this.LIZ;
        if (interfaceC415770GBw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxyController");
            interfaceC415770GBw = null;
        }
        if ((interfaceC415770GBw instanceof InterfaceC415580GBd) && (interfaceC415580GBd = (InterfaceC415580GBd) interfaceC415770GBw) != null && interfaceC415580GBd.LIZ(listener)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super X.InterfaceC415770GBw> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$proxy$1
            if (r0 == 0) goto L60
            r4 = r6
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$proxy$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$proxy$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L60
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L4a
            if (r0 != r1) goto L66
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1 r2 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectController r1 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectController
            r1.<init>()
        L33:
            X.0GBw r0 = r2.LIZ
            if (r0 != 0) goto L39
            r2.LIZ = r1
        L39:
            X.0GBw r0 = r2.LIZ
            if (r0 != 0) goto L43
            java.lang.String r0 = "proxyController"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L43:
            return r0
        L44:
            X.0GBx r1 = new X.0GBx
            r1.<init>()
            goto L33
        L4a:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0GBw r0 = r5.LIZ
            if (r0 != 0) goto L5e
            r4.L$0 = r5
            r4.label = r1
            java.lang.Object r3 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZIZ(r4)
            if (r3 != r2) goto L5c
            return r2
        L5c:
            r2 = r5
            goto L26
        L5e:
            r2 = r5
            goto L39
        L60:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$proxy$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$proxy$1
            r4.<init>(r5, r6)
            goto L12
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
