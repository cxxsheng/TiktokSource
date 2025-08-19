package com.bytedance.kmp.aweme;

import X.C363960E8p;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VisualSearchStructV3 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public static final class Companion {
        public final KSerializer<VisualSearchStructV3> serializer() {
            return C363960E8p.LIZ;
        }
    }

    public VisualSearchStructV3() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public VisualSearchStructV3(int i, Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363960E8p.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool5;
        }
    }
}
