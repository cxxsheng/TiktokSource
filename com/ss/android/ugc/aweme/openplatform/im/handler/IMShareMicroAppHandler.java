package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LHN;
import X.C0LHP;
import X.C535900KtF;
import X.C544660LHp;
import X.C544780LIb;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShareMicroAppHandler extends IMShareHandler {
    public final Lazy LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LJ() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final int LJFF() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LJI() {
        if (C544660LHp.LIZ().LJ() == 1) {
            return true;
        }
        return false;
    }

    public final C544780LIb LJIILIIL() {
        return (C544780LIb) this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LIZIZ() {
        String str;
        boolean z;
        String str2;
        C544780LIb c544780LIbLJIILIIL;
        String str3;
        C544780LIb c544780LIbLJIILIIL2 = LJIILIIL();
        if (c544780LIbLJIILIIL2 != null) {
            str = c544780LIbLJIILIIL2.LIZ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
            return false;
        }
        C544780LIb c544780LIbLJIILIIL3 = LJIILIIL();
        if (c544780LIbLJIILIIL3 != null && (str2 = c544780LIbLJIILIIL3.LIZIZ) != null && str2.length() != 0 && (c544780LIbLJIILIIL = LJIILIIL()) != null && (str3 = c544780LIbLJIILIIL.LJ) != null && str3.length() != 0) {
            return super.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkParams fail; microAppInfo=");
        sb.append(LJIILIIL());
        C535900KtF.LIZJ("IMShareMicroAppHandler", StringBuilderCache.release(sb), null);
        LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(X.C0LHN r7, kotlin.coroutines.Continuation<? super X.C544790LIc> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$1
            if (r0 == 0) goto L21
            r4 = r8
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$1 r4 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            goto L27
        L21:
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$1 r4 = new com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$1
            r4.<init>(r6, r8)
            goto L12
        L27:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L49
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L49
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$2 r0 = new com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$2     // Catch: java.lang.Exception -> L49
            r0.<init>(r7, r6, r5)     // Catch: java.lang.Exception -> L49
            r4.label = r2     // Catch: java.lang.Exception -> L49
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)     // Catch: java.lang.Exception -> L49
            if (r1 != r3) goto L48
            return r3
        L48:
            return r1
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.i.ha.ims13"
            java.lang.String r2 = "recarms"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "IMShareMicroAppHandler"
            java.lang.String r0 = "requestCardMsg error"
            X.C535900KtF.LIZJ(r1, r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler.LJIILJJIL(X.0LHN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Type inference failed for: r14v3, types: [android.content.Context] */
    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.app.Activity r14, X.C543730LEa r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler.LIZJ(android.app.Activity, X.0LEa, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMicroAppHandler(long j, long j2, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        super(j, j2, request, intentBundle, onSuccess, onFail);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(request, 234));
        this.LJIIJ = 11;
        this.LJIIJJI = "im.share";
    }
}
