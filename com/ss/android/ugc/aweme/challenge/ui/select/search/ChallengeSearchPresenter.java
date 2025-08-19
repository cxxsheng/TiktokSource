package com.ss.android.ugc.aweme.challenge.ui.select.search;

import X.C1332780kg5;
import X.C2244551CmQ;
import X.InterfaceC1332700kfx;
import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeSearchPresenter extends C2244551CmQ<Object, InterfaceC1332700kfx> {
    public final ChallengeSelectParams a;
    public final IChallengeSelectCallback b;
    public Disposable c;
    public Disposable d;
    public String e;
    public final Lazy f;

    @Override // X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJJJJL() {
        final DmtEditText dmtEditTextVB;
        InterfaceC1332700kfx interfaceC1332700kfx = (InterfaceC1332700kfx) this.mView;
        if (interfaceC1332700kfx != null && (dmtEditTextVB = interfaceC1332700kfx.VB()) != null) {
            Disposable disposable = this.c;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<String> observableDistinctUntilChanged = new Observable<String>(dmtEditTextVB) { // from class: X.0kgS
                public final TextView a;

                {
                    Intrinsics.checkNotNullParameter(dmtEditTextVB, "textView");
                    this.a = dmtEditTextVB;
                }

                @Override // io.reactivex.Observable
                public final void subscribeActual(Observer<? super String> observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    C1333030kgU c1333030kgU = new C1333030kgU(this.a, observer);
                    observer.onSubscribe(c1333030kgU);
                    this.a.addTextChangedListener(c1333030kgU);
                }
            }.distinctUntilChanged();
            final ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 34);
            this.c = observableDistinctUntilChanged.filter(new Predicate(aLambdaS912S0100000_28) { // from class: X.0kfz
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS912S0100000_28, "function");
                    this.a = aLambdaS912S0100000_28;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).switchMap(new AFunctionS461S0100000_28(new ALambdaS912S0100000_28(this, 35), 2)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 36), 21), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 37), 21));
        }
    }

    public ChallengeSearchPresenter(ChallengeSelectParams selectParams, C1332780kg5 callback) {
        Intrinsics.checkNotNullParameter(selectParams, "selectParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = selectParams;
        this.b = callback;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(91));
    }
}
