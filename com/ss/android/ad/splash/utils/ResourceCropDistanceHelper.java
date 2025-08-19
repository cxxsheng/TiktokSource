package com.ss.android.ad.splash.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ResourceCropDistanceHelper {
    public static final /* synthetic */ int LJI = 0;
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 63));
    public final float LJFF;

    public final float LIZIZ() {
        return ((Number) this.LJ.getValue()).floatValue();
    }

    public final Pair<Float, Float> LIZ(Pair<Float, Float> originPair) {
        Intrinsics.checkNotNullParameter(originPair, "originPair");
        float f = 2;
        return new Pair<>(Float.valueOf((originPair.getFirst().floatValue() * LIZIZ()) - (((LIZIZ() * this.LIZ) / f) - (this.LIZJ / f))), Float.valueOf((originPair.getSecond().floatValue() * LIZIZ()) - (((LIZIZ() * this.LIZIZ) / f) - (this.LIZLLL / f))));
    }

    public ResourceCropDistanceHelper(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJFF = (f2 * LIZIZ()) - f4;
        LIZIZ();
    }
}
