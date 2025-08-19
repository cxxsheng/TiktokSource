package com.bytedance.gamecp.cloudgame_impl.provider;

import X.C0X5B;
import X.C129G;
import X.C12BW;
import X.C1478570oTE;
import X.C19599911fW;
import X.C19600011fX;
import Y.AConsumerS126S0100000_39;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveEnvProvider extends C129G implements C12BW {
    public final /* synthetic */ C0X5B b = new C0X5B();
    public boolean c;
    public String d;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.b.autoDispose(disposable);
    }

    @Override // X.C129G, X.C129V
    public final void onRemove() {
        super.onRemove();
        this.b.LIZ();
    }

    public final boolean LIZJ() {
        String str = this.d;
        if (str == null || str.length() == 0 || this.c) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            this.d = str;
            Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19600011fX.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(str, this, 19), 116));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            Disposable disposableSubscribe2 = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(str, this, 20), 116));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            autoDispose(disposableSubscribe2);
        }
    }
}
