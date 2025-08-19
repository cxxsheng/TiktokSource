package com.ss.android.ugc.aweme.trade.goods.container.view;

import X.C16TV;
import X.InterfaceC20823016Tp;
import X.InterfaceC20823216Tr;
import X.InterfaceC2178208Yn;
import Y.AConsumerS129S0100000_42;
import android.graphics.Rect;
import android.view.View;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PayFooterVisibleChecker {
    public final InterfaceC2178208Yn LIZ;
    public final InterfaceC20823216Tr LIZIZ;
    public final InterfaceC20823016Tp LIZJ;
    public final CompositeDisposable LIZLLL;
    public Rect LJ;
    public C16TV LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public Boolean LJIIIZ;

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(this.LJIIIZ, Boolean.TRUE)) {
            return;
        }
        if (this.LJIIIIZZ) {
            ALog.i("PayFVChecker", "startPayFooterVisibleCheck: already start");
            return;
        }
        this.LJIIIIZZ = true;
        ALog.i("PayFVChecker", "startPayFooterVisibleCheck");
        Disposable disposableSubscribe = Observable.just("").delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, view, 96), 106));
        if (disposableSubscribe != null) {
            this.LIZLLL.add(disposableSubscribe);
        }
    }

    public PayFooterVisibleChecker(InterfaceC2178208Yn recoverProvider, InterfaceC20823216Tr lynxViewStatusFetcher, InterfaceC20823016Tp checkResultCallback) {
        Intrinsics.checkNotNullParameter(recoverProvider, "recoverProvider");
        Intrinsics.checkNotNullParameter(lynxViewStatusFetcher, "lynxViewStatusFetcher");
        Intrinsics.checkNotNullParameter(checkResultCallback, "checkResultCallback");
        this.LIZ = recoverProvider;
        this.LIZIZ = lynxViewStatusFetcher;
        this.LIZJ = checkResultCallback;
        this.LIZLLL = new CompositeDisposable();
        this.LJ = new Rect();
    }
}
