package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LHN;
import X.C0LHP;
import X.C544810LIe;
import android.os.Bundle;
import android.webkit.URLUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShareHtmlHandler extends IMShareHandler {
    public final C544810LIe LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final int LJFF() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LIZLLL() {
        return (String) this.LJIILIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LIZIZ() {
        if (!URLUtil.isValidUrl(LIZLLL())) {
            LJIIIIZZ(20017, "Invalid url");
            return false;
        }
        return super.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Type inference failed for: r14v3, types: [android.content.Context] */
    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.app.Activity r14, X.C543730LEa r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHtmlHandler.LIZJ(android.app.Activity, X.0LEa, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareHtmlHandler(long j, long j2, C544810LIe htmlObject, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        super(j, j2, request, intentBundle, onSuccess, onFail);
        Intrinsics.checkNotNullParameter(htmlObject, "htmlObject");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LJIIIZ = htmlObject;
        this.LJIIJ = "IM_IMShareHtmlHandler";
        this.LJIIJJI = 6;
        this.LJIIL = "im.share";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 229));
    }
}
