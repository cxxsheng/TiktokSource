package io.github.alexzhirkevich.compottie;

import X.AbstractC385380Ex3;
import X.C385960Exz;
import X.C386730EzE;
import X.C388910F6o;
import X.InterfaceC385360Ex1;
import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.time.Duration;

/* loaded from: classes54.dex */
public final class LottieAnimatableImpl implements InterfaceC385360Ex1 {
    public final ParcelableSnapshotMutableState a;
    public final ParcelableSnapshotMutableState b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;
    public final DerivedSnapshotState h;
    public final ParcelableSnapshotMutableState i;
    public final ParcelableSnapshotMutableState j;
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;

    /* renamed from: m, reason: collision with root package name */
    public final DerivedSnapshotState f14261m;
    public final C386730EzE n;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC385370Ex2
    public final AbstractC385380Ex3 LJIIIIZZ() {
        return (AbstractC385380Ex3) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC385370Ex2
    public final int LJIIL() {
        return ((Number) this.b.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC385370Ex2
    public final LottieComposition getComposition() {
        return (LottieComposition) this.i.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC385370Ex2
    public final float getProgress() {
        return ((Number) this.k.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC385370Ex2
    public final float getSpeed() {
        return ((Number) this.f.getValue()).floatValue();
    }

    @Override // X.C0EV9
    public final Float getValue() {
        return Float.valueOf(getProgress());
    }

    public LottieAnimatableImpl() {
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.a = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.b = C388910F6o.LJ(1, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.c = C388910F6o.LJ(1, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.d = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.e = C388910F6o.LJ(null, C385960Exz.LIZ);
        Float fValueOf = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.f = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.g = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.h = C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 35));
        C388910F6o.LJIILIIL();
        this.i = C388910F6o.LJ(null, C385960Exz.LIZ);
        Float fValueOf2 = Float.valueOf(0.0f);
        C388910F6o.LJIILIIL();
        this.j = C388910F6o.LJ(fValueOf2, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.k = C388910F6o.LJ(fValueOf2, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.l = C388910F6o.LJ(Long.MIN_VALUE, C385960Exz.LIZ);
        this.f14261m = C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 36));
        C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 37));
        this.n = new C386730EzE();
    }

    public final void LJIILJJIL(int i) {
        this.b.setValue(Integer.valueOf(i));
    }

    public final void LJIILL(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL(float f) {
        LottieComposition composition;
        this.j.setValue(Float.valueOf(f));
        if (((Boolean) this.g.getValue()).booleanValue() && (composition = getComposition()) != null) {
            f -= f % (1 / composition.LIZ.LIZ);
        }
        this.k.setValue(Float.valueOf(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJI(int i, long j) {
        long jLongValue;
        float fLIZIZ;
        float fLIZ;
        float fFloatValue;
        float f;
        if (getComposition() == null) {
            return true;
        }
        if (((Number) this.l.getValue()).longValue() == Long.MIN_VALUE) {
            jLongValue = 0;
        } else {
            jLongValue = j - ((Number) this.l.getValue()).longValue();
        }
        this.l.setValue(Long.valueOf(j));
        AbstractC385380Ex3 abstractC385380Ex3LJIIIIZZ = LJIIIIZZ();
        if (abstractC385380Ex3LJIIIIZZ != null) {
            fLIZIZ = abstractC385380Ex3LJIIIIZZ.LIZIZ();
        } else {
            fLIZIZ = 0.0f;
        }
        AbstractC385380Ex3 abstractC385380Ex3LJIIIIZZ2 = LJIIIIZZ();
        if (abstractC385380Ex3LJIIIIZZ2 != null) {
            fLIZ = abstractC385380Ex3LJIIIIZZ2.LIZ();
        } else {
            fLIZ = 1.0f;
        }
        float fM3359getInWholeMillisecondsimpl = ((jLongValue / 1000000.0f) / Duration.m3359getInWholeMillisecondsimpl(r7.LIZIZ)) * ((Number) this.h.getValue()).floatValue();
        if (((Number) this.h.getValue()).floatValue() < 0.0f) {
            fFloatValue = fLIZIZ - (((Number) this.j.getValue()).floatValue() + fM3359getInWholeMillisecondsimpl);
        } else {
            fFloatValue = (((Number) this.j.getValue()).floatValue() + fM3359getInWholeMillisecondsimpl) - fLIZ;
        }
        if (fFloatValue < 0.0f) {
            LJIILLIIL(RangesKt___RangesKt.coerceIn(((Number) this.j.getValue()).floatValue(), fLIZIZ, fLIZ) + fM3359getInWholeMillisecondsimpl);
            return true;
        }
        float f2 = fLIZ - fLIZIZ;
        int i2 = ((int) (fFloatValue / f2)) + 1;
        if (LJIIL() + i2 > i) {
            LJIILLIIL(((Number) this.f14261m.getValue()).floatValue());
            LJIILJJIL(i);
            return false;
        }
        LJIILJJIL(LJIIL() + i2);
        float f3 = fFloatValue - ((i2 - 1) * f2);
        if (((Number) this.h.getValue()).floatValue() < 0.0f) {
            f = fLIZ - f3;
        } else {
            f = fLIZIZ + f3;
        }
        LJIILLIIL(f);
        return true;
    }

    @Override // X.InterfaceC385360Ex1
    public final Object LJIILIIL(LottieComposition lottieComposition, float f, int i, boolean z, Continuation<? super Unit> continuation) {
        Object objLIZ = C386730EzE.LIZ(this.n, new LottieAnimatableImpl$snapTo$2(this, lottieComposition, f, i, z, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC385360Ex1
    public final Object LIZLLL(LottieComposition lottieComposition, int i, int i2, boolean z, float f, AbstractC385380Ex3 abstractC385380Ex3, float f2, boolean z2, LottieCancellationBehavior lottieCancellationBehavior, boolean z3, Continuation continuation) {
        Object objLIZ = C386730EzE.LIZ(this.n, new LottieAnimatableImpl$animate$2(this, i, i2, z, f, abstractC385380Ex3, lottieComposition, f2, z3, z2, lottieCancellationBehavior, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
