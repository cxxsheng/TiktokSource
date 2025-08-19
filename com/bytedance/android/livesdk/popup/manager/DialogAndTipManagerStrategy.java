package com.bytedance.android.livesdk.popup.manager;

import X.C1774606qT;
import X.C1FXW;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DialogAndTipManagerStrategy implements C1FXW {
    public static final DialogAndTipManagerStrategy a = new DialogAndTipManagerStrategy();
    public static final CompositeDisposable b = new CompositeDisposable();

    @Override // X.C1FXW
    public final void LIZJ(LivePopupWindowManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        b.clear();
    }

    @Override // X.C1FXW
    public final boolean LIZ(LivePopupInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LJI) {
            C1774606qT.LIZIZ().getClass();
            if (C1774606qT.LIZJ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.C1FXW
    public final void LIZIZ(LivePopupWindowManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Observable<Boolean> observable = C1774606qT.LIZIZ().LIZIZ;
        final AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(116);
        RxUtilKt.LIZIZ(observable.filter(new Predicate(aFLambdaS356S0000000_4) { // from class: X.1EPT
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_4, "function");
                this.a = aFLambdaS356S0000000_4;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(manager, NitaOptAB.OPEN_ALL), 74)), b);
    }
}
