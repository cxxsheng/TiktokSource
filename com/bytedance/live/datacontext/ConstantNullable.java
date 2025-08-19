package com.bytedance.live.datacontext;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import X.C1629670sOw;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ConstantNullable<T> extends ConstantMember<T> implements InterfaceC1702406ep<T> {
    public MaybeSubject<AbstractC1443570nYm<T>> LJ;
    public Maybe<AbstractC1443570nYm<T>> LJFF;

    @Override // X.InterfaceC1702506eq
    public final Maybe<AbstractC1443570nYm<T>> LIZIZ() {
        Maybe<AbstractC1443570nYm<T>> maybe = this.LJFF;
        if (maybe == null) {
            C1629670sOw c1629670sOw = C1629670sOw.a;
            Intrinsics.checkNotNullExpressionValue(c1629670sOw, "empty()");
            return c1629670sOw;
        }
        return maybe;
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public final void LJ() {
        MaybeSubject<AbstractC1443570nYm<T>> maybeSubject = this.LJ;
        if (maybeSubject != null) {
            maybeSubject.onComplete();
        }
        this.LJ = null;
        this.LJFF = null;
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public final void LJFF(T t2) {
        MaybeSubject<AbstractC1443570nYm<T>> maybeSubject = this.LJ;
        if (maybeSubject != null) {
            maybeSubject.onSuccess(C1579790r6U.LIZ(t2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstantNullable(ConstantMemberConfig<T> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Maybe<AbstractC1443570nYm<T>> maybeCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create()");
        this.LJ = maybeCreate;
        Scheduler scheduler = config.LIZJ;
        if (scheduler != null) {
            maybeCreate = maybeCreate.observeOn(scheduler);
            Intrinsics.checkNotNullExpressionValue(maybeCreate, "{\n            observeOn(observeOn)\n        }");
        }
        this.LJFF = maybeCreate;
    }

    @Override // X.InterfaceC1702406ep
    public final void LIZ(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = this.LIZIZ;
        if (hasValue() && t2 != null) {
            action.invoke(t2);
        } else {
            LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(action, (Function1<? super Bitmap, Unit>) 162), 434));
        }
    }
}
