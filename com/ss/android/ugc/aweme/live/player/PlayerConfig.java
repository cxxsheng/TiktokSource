package com.ss.android.ugc.aweme.live.player;

import X.C0ZP4;

/* loaded from: classes16.dex */
public final class PlayerConfig {
    public final boolean LIZ;
    public final float LIZIZ;
    public final C0ZP4 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public static final class Builder {
        public boolean LIZ;
        public C0ZP4 LIZJ;
        public final float LIZIZ = 16.0f;
        public boolean LIZLLL = true;
        public final boolean LJ = true;
        public long LJFF = -1;

        public final Builder setShareFromOthor(boolean z) {
            this.LIZLLL = z;
            return this;
        }
    }

    public PlayerConfig(boolean z, float f, C0ZP4 c0zp4, boolean z2, boolean z3, long j) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = c0zp4;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = j;
    }
}
