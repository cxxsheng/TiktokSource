package com.bytedance.android.shopping.api.video;

import X.C594450NDc;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimPlayerStrategyConfig {
    public static final C594450NDc LJIIIIZZ = new Object() { // from class: X.0NDc
    };
    public final AVScene LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final SelectBitrateResolutionStrategy LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public SimPlayerStrategyConfig() {
        this(null, false, false, 0, false, null, false, false, 255, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimPlayerStrategyConfig) {
            return CheckNpe.checkEqual(((SimPlayerStrategyConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimPlayerStrategyConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public SimPlayerStrategyConfig(AVScene scene, boolean z, boolean z2, int i, boolean z3, SelectBitrateResolutionStrategy videoBitrateStrategy, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        scene = (i2 & 1) != 0 ? AVScene.CONTENT_DEFAULT : scene;
        z = (i2 & 2) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        i = (i2 & 8) != 0 ? 3 : i;
        z3 = (i2 & 16) != 0 ? false : z3;
        videoBitrateStrategy = (i2 & 32) != 0 ? SelectBitrateResolutionStrategy.DEFAULT : videoBitrateStrategy;
        z4 = (i2 & 64) != 0 ? false : z4;
        z5 = (i2 & 128) != 0 ? false : z5;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoBitrateStrategy, "videoBitrateStrategy");
        this.LIZ = scene;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = z3;
        this.LJFF = videoBitrateStrategy;
        this.LJI = z4;
        this.LJII = z5;
    }
}
