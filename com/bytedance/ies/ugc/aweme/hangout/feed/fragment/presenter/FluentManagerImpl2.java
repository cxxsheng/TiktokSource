package com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter;

import X.C1ADO;
import X.C1ADX;
import X.C1AF4;
import X.C1AFW;
import X.C2180391AEw;
import com.bytedance.ies.fluent2.rxjava.FluentRxManagerKt;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentManagerImpl2<Item, Response, ReqParam> implements C1AFW<Item, Response, ReqParam> {
    public final C2180391AEw<Item, Response, ReqParam> LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C1AFW
    public final boolean LJIILIIL() {
        return this.LIZIZ;
    }

    @Override // X.C1AFW
    public final C1AF4<Item> beginTransaction() {
        return this.LIZ.beginTransaction();
    }

    @Override // X.InterfaceC2180421AEz
    public final List<Item> get() {
        return this.LIZ.get();
    }

    @Override // X.C1AFW
    public final void retry() {
        this.LIZ.retry();
    }

    @Override // X.InterfaceC2180421AEz
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.C1AFW
    public final Observable<C1ADX> LIZJ() {
        return (Observable) FluentRxManagerKt.LIZ(this.LIZ).LIZJ.getValue();
    }

    @Override // X.C1AFW
    public final C1ADX LJIIJJI() {
        return this.LIZ.LJIIIIZZ().LIZ();
    }

    @Override // X.C1AFW
    public final Response LJIIL() {
        Response responseLJIILL = this.LIZ.LJIILL();
        if (responseLJIILL == null) {
            return this.LIZ.LJIILJJIL();
        }
        return responseLJIILL;
    }

    @Override // X.C1AFW
    public final C1ADX LJIILLIIL() {
        return this.LIZ.LIZJ().LIZ();
    }

    @Override // X.C1AFW
    public final Observable<C1ADX> LJIIZILJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Observable) value;
    }

    @Override // X.C1AFW
    public final Observable<C1ADO<ReqParam>> getStatus() {
        Observable<C1ADO<ReqParam>> observable = (Observable) FluentRxManagerKt.LIZ(this.LIZ).LIZIZ.getValue();
        Intrinsics.checkNotNull(observable, "null cannot be cast to non-null type io.reactivex.Observable<com.bytedance.ies.fluent2.status.RequestStatus<ReqParam of com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FluentManagerImpl2>>");
        return observable;
    }

    @Override // X.C1AFW
    public final void LJ(int i) {
        this.LIZ.LJ(i);
    }

    public FluentManagerImpl2(C2180391AEw<Item, Response, ReqParam> manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 51));
    }

    @Override // X.C1AFW
    public final void LIZ(boolean z, boolean z2) {
        this.LIZIZ = true;
        this.LIZ.LIZ(z, false);
    }
}
