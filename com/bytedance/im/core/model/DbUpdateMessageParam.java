package com.bytedance.im.core.model;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbUpdateMessageParam {
    public static final Companion LJIIIZ = new Companion();
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public static final class Companion {
    }

    @JvmStatic
    public static final Builder LIZIZ() {
        LJIIIZ.getClass();
        return new Builder();
    }

    public static final class Builder {
        public boolean LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII;
        public boolean LJIIIIZZ;

        public final DbUpdateMessageParam LIZ() {
            return new DbUpdateMessageParam(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
        }
    }

    @JvmStatic
    public static final DbUpdateMessageParam LIZ(UpdateMessageParam updateMessageParam) {
        LJIIIZ.getClass();
        Intrinsics.checkNotNullParameter(updateMessageParam, "updateMessageParam");
        Builder builder = new Builder();
        builder.LIZ = updateMessageParam.LIZIZ;
        builder.LIZIZ = updateMessageParam.LIZJ;
        builder.LIZJ = updateMessageParam.LIZLLL;
        builder.LIZLLL = updateMessageParam.LJ;
        builder.LJ = updateMessageParam.LJFF;
        return builder.LIZ();
    }

    public DbUpdateMessageParam(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
    }
}
