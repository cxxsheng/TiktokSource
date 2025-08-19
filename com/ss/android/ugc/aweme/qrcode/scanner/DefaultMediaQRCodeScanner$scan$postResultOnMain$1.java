package com.ss.android.ugc.aweme.qrcode.scanner;

import X.AbstractC20719615vj;
import X.C2077007y9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DefaultMediaQRCodeScanner$scan$postResultOnMain$1 implements Function1<AbstractC20719615vj, Unit> {
    public final /* synthetic */ Function1<AbstractC20719615vj, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultMediaQRCodeScanner$scan$postResultOnMain$1(Function1<? super AbstractC20719615vj, Unit> function1) {
        this.a = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20719615vj abstractC20719615vj) {
        LIZ(abstractC20719615vj);
        return Unit.INSTANCE;
    }

    public final void LIZ(AbstractC20719615vj result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C2077007y9.LIZ(0L, new ALambdaS567S0200000_42((Function1) this.a, (Function1<? super AbstractC20719615vj, Unit>) result, (AbstractC20719615vj) 43));
    }
}
