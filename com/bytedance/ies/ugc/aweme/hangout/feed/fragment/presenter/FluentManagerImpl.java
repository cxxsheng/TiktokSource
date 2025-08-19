package com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter;

import X.C10FI;
import X.C10FP;
import X.C1ADI;
import X.C1ADO;
import X.C1ADX;
import X.C1AF4;
import X.C1AFU;
import X.C1AFW;
import X.C1AFZ;
import X.C2180481AFf;
import X.C2180591AFq;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS238S0000000_38;
import Y.AFunctionS477S0100000_46;
import com.bytedance.ies.fluent.net.RetryType;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentManagerImpl<Item, Response, ReqParam> implements C1AFW<Item, Response, ReqParam> {
    public final C2180481AFf<Item, Response, ReqParam> LIZ;
    public boolean LIZIZ;

    @Override // X.C1AFW
    public final boolean LJIILIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2180421AEz
    public final List<Item> get() {
        return this.LIZ.get();
    }

    @Override // X.C1AFW
    public final void retry() {
        this.LIZ.LIZJ(RetryType.ANY);
    }

    @Override // X.InterfaceC2180421AEz
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.C1AFW
    public final C1ADX LJIIJJI() {
        C10FP c10fp = this.LIZ.LIZLLL.LJIIIZ;
        if (c10fp != null) {
            return C1ADI.LIZ(c10fp);
        }
        return null;
    }

    @Override // X.C1AFW
    public final C1ADX LJIILLIIL() {
        C10FP c10fp = this.LIZ.LIZLLL.LJII;
        if (c10fp != null) {
            return C1ADI.LIZ(c10fp);
        }
        return null;
    }

    @Override // X.C1AFW
    public final Response LJIIL() {
        C2180591AFq c2180591AFq;
        Object extra = this.LIZ.LIZ.getExtra();
        if (!(extra instanceof C2180591AFq) || (c2180591AFq = (C2180591AFq) extra) == null) {
            return null;
        }
        return c2180591AFq.LIZIZ;
    }

    @Override // X.C1AFW
    public final Observable<C1ADX> LJIIZILJ() {
        Observable map = this.LIZ.LIZ().map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(25), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C1AFW
    public final C1AF4<Item> beginTransaction() {
        C2180481AFf<Item, Response, ReqParam> c2180481AFf = this.LIZ;
        final C1AFZ<Item> c1afzLJ = c2180481AFf.LIZ.LJ(new C1AFU(c2180481AFf.LIZIZ));
        return new C1AF4<Item>(c1afzLJ) { // from class: X.1AFY
            public final C1AFZ<Item> LIZ;

            @Override // X.C1AF4
            public final C1AF4<Item> clear() {
                this.LIZ.clear();
                return this;
            }

            @Override // X.C1AF4
            public final C1AF4<Item> LIZ(Item item) {
                this.LIZ.LIZ(item);
                return this;
            }

            {
                Intrinsics.checkNotNullParameter(c1afzLJ, "transaction");
                this.LIZ = c1afzLJ;
            }

            @Override // X.C1AF4
            public final void LIZJ(Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(this, "this");
                LJ(function0);
            }

            @Override // X.C1AF4
            public final C1AF4<Item> LIZLLL(List<? extends Item> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.LIZ.LIZLLL(items, false);
                return this;
            }

            public final void LJ(Function0 function0) {
                this.LIZ.LIZJ(new ALambdaS877S0100000_46(function0, (Function0<Unit>) 52), new ALambdaS835S0100000_4((Function1) null, (Function1<? super Throwable, Unit>) 81));
            }

            @Override // X.C1AF4
            public final C1AF4<Item> delete(int i, int i2) {
                this.LIZ.delete(i, i2);
                return this;
            }

            @Override // X.C1AF4
            public final C1AF4<Item> LIZIZ(int i, List<? extends Item> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.LIZ.LIZIZ(i, items);
                return this;
            }
        };
    }

    @Override // X.C1AFW
    public final Observable<C1ADO<ReqParam>> getStatus() {
        Observable<C1ADO<ReqParam>> observable = (Observable<C1ADO<ReqParam>>) this.LIZ.LIZLLL.LIZ.map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(26), 1));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    @Override // X.C1AFW
    public final Observable<C1ADX> LIZJ() {
        Observable<R> map = this.LIZ.LIZLLL.LIZ.filter(new C10FI()).map(new AFunctionS238S0000000_38(0));
        Intrinsics.checkNotNullExpressionValue(map, "eventDispatcher.provideS…   .map { it.statusType }");
        Observable<C1ADX> map2 = map.map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(24), 1));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    @Override // X.C1AFW
    public final void LJ(int i) {
        C2180481AFf<Item, Response, ReqParam> c2180481AFf = this.LIZ;
        if (i >= 0) {
            if (i < c2180481AFf.size()) {
                c2180481AFf.LIZLLL.LIZLLL.onNext(Integer.valueOf(i));
                return;
            }
            return;
        }
        c2180481AFf.getClass();
    }

    public FluentManagerImpl(C2180481AFf<Item, Response, ReqParam> manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        Observable<R> map = manager.LIZLLL.LIZ.filter(new C10FI()).map(new AFunctionS238S0000000_38(0));
        Intrinsics.checkNotNullExpressionValue(map, "eventDispatcher.provideS…   .map { it.statusType }");
        map.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 19), 9), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 20), 9));
    }

    @Override // X.C1AFW
    public final void LIZ(boolean z, boolean z2) {
        this.LIZ.LIZIZ(z, z2);
    }
}
