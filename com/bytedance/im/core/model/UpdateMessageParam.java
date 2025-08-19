package com.bytedance.im.core.model;

import kotlin.jvm.JvmStatic;

/* loaded from: classes29.dex */
public final class UpdateMessageParam {
    public static final Companion LJIIIIZZ = new Companion();
    public static final UpdateMessageParam LJIIIZ;
    public static final UpdateMessageParam LJIIJ;
    public static final UpdateMessageParam LJIIJJI;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;

    /* loaded from: classes5.dex */
    public static final class Companion {
    }

    @JvmStatic
    public static final UpdateMessageParam LIZ() {
        LJIIIIZZ.getClass();
        return LJIIIZ;
    }

    public static final class Builder {
        public boolean LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII = true;

        public final UpdateMessageParam LIZ() {
            return new UpdateMessageParam(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
        }
    }

    static {
        Builder builder = new Builder();
        builder.LIZIZ = true;
        LJIIIZ = builder.LIZ();
        Builder builder2 = new Builder();
        builder2.LIZJ = true;
        LJIIJ = builder2.LIZ();
        Builder builder3 = new Builder();
        builder3.LIZLLL = true;
        LJIIJJI = builder3.LIZ();
    }

    public UpdateMessageParam(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
    }
}
