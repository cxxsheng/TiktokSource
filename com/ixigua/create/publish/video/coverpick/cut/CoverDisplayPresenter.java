package com.ixigua.create.publish.video.coverpick.cut;

import X.C1777190wEs;
import X.C1777280wF1;
import X.C1777290wF2;
import Y.AConsumerS122S0100000_35;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CoverDisplayPresenter {
    public final OperationService LIZ;
    public final C1777190wEs LIZIZ;
    public boolean LIZJ;
    public C1777290wF2 LIZLLL;
    public final C1777280wF1 LJ;
    public final Disposable LJFF;

    public CoverDisplayPresenter(OperationService operationService, C1777190wEs mView) {
        Intrinsics.checkNotNullParameter(operationService, "operationService");
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.LIZ = operationService;
        this.LIZIZ = mView;
        this.LJ = new C1777280wF1();
        mView.LIZIZ.setPresenter(this);
        Disposable disposableSubscribe = operationService.e.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 116), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJFF = disposableSubscribe;
    }
}
