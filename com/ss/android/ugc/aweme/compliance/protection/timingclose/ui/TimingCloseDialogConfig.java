package com.ss.android.ugc.aweme.compliance.protection.timingclose.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TimingCloseDialogConfig {
    public static final Lazy<TimingCloseDialogConfig> LJIIJJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS326S0000000_28.get$arr$(248));
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, Boolean.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimingCloseDialogConfig) {
            return CheckNpe.checkEqual(((TimingCloseDialogConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimingCloseDialogConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public TimingCloseDialogConfig(boolean z, int i, int i2, int i3, String primaryTitle, String secondaryTitle, String leftBtnDesc, String rightBtnDesc, String linkDesc, String linkSchema, boolean z2) {
        Intrinsics.checkNotNullParameter(primaryTitle, "primaryTitle");
        Intrinsics.checkNotNullParameter(secondaryTitle, "secondaryTitle");
        Intrinsics.checkNotNullParameter(leftBtnDesc, "leftBtnDesc");
        Intrinsics.checkNotNullParameter(rightBtnDesc, "rightBtnDesc");
        Intrinsics.checkNotNullParameter(linkDesc, "linkDesc");
        Intrinsics.checkNotNullParameter(linkSchema, "linkSchema");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = primaryTitle;
        this.LJFF = secondaryTitle;
        this.LJI = leftBtnDesc;
        this.LJII = rightBtnDesc;
        this.LJIIIIZZ = linkDesc;
        this.LJIIIZ = linkSchema;
        this.LJIIJ = z2;
    }
}
