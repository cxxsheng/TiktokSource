package com.bytedance.live.datacontext;

import X.C1606490rnY;
import X.InterfaceC1702506eq;
import Y.AActionS592S0100000_32;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class ConstantMember<T> implements InterfaceC1702506eq<T> {
    public final ConstantMemberConfig<T> LIZ;
    public T LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public boolean LIZLLL = true;

    public abstract void LJ();

    public abstract void LJFF(T t2);

    @Override // X.InterfaceC1702506eq
    public final boolean hasValue() {
        return this.LIZJ.get();
    }

    @Override // X.InterfaceC1702506eq
    public final T getValue() {
        if (hasValue()) {
            return this.LIZIZ;
        }
        return this.LIZ.LIZLLL.invoke();
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZLLL(T t2) {
        return LIZJ(new ALambdaS854S0100000_23(t2, 29));
    }

    public ConstantMember(ConstantMemberConfig constantMemberConfig) throws Throwable {
        this.LIZ = constantMemberConfig;
        constantMemberConfig.LIZ.subscribe(new AActionS592S0100000_32(this, 41));
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZJ(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        if (this.LIZLLL) {
            if (!this.LIZJ.compareAndSet(false, true)) {
                return false;
            }
            T tInvoke = creator.invoke();
            this.LIZIZ = tInvoke;
            LJFF(tInvoke);
            return true;
        }
        PublishSubject<Throwable> publishSubject = C1606490rnY.LIZ;
        C1606490rnY.LIZ.onNext(new IllegalStateException("member is not alive"));
        return false;
    }
}
