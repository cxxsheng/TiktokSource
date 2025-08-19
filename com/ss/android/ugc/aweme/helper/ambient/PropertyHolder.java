package com.ss.android.ugc.aweme.helper.ambient;

import X.InterfaceC1177720gdz;
import android.animation.TypeEvaluator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class PropertyHolder<T> implements InterfaceC1177720gdz<T> {
    public T LIZ;
    public T LIZIZ;
    public final TypeEvaluator<T> LIZJ;
    public T LJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(482));
    public boolean LJFF = true;
    public int LJI = 5;

    public abstract void LJIIIIZZ(T t2);

    @Override // X.InterfaceC1177720gdz
    public final T LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1177720gdz
    public final boolean LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1177720gdz
    public final T LJI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1177720gdz
    public List<Integer> LJII() {
        return (List) this.LIZLLL.getValue();
    }

    public final boolean LJIIIZ() {
        return Intrinsics.areEqual(this.LJ, this.LIZIZ);
    }

    @Override // X.InterfaceC1177720gdz
    public final void LIZ(int i) {
        this.LJI = i;
    }

    @Override // X.InterfaceC1177720gdz
    public final void LJFF(boolean z) {
        this.LJFF = z;
    }

    @Override // X.InterfaceC1177720gdz
    public final void LIZIZ(T t2) {
        this.LJ = t2;
        LJIIIIZZ(t2);
    }

    @Override // X.InterfaceC1177720gdz
    public final T LIZLLL(float f) {
        TypeEvaluator<T> typeEvaluator = this.LIZJ;
        if (typeEvaluator != null) {
            return typeEvaluator.evaluate(f, this.LIZIZ, this.LIZ);
        }
        return null;
    }

    public PropertyHolder(T t2, T t3, TypeEvaluator<T> typeEvaluator) {
        this.LIZ = t2;
        this.LIZIZ = t3;
        this.LIZJ = typeEvaluator;
    }
}
