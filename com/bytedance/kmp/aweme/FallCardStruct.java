package com.bytedance.kmp.aweme;

import X.C0E93;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FallCardStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final HighValueAreaV2 LIZIZ;
    public final FallCardCoverBgColorV2 LIZJ;
    public final FallLabelStruct LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final Boolean LJI;
    public final Boolean LJII;

    public static final class Companion {
        public final KSerializer<FallCardStruct> serializer() {
            return C0E93.LIZ;
        }
    }

    public FallCardStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public FallCardStruct(int i, String str, HighValueAreaV2 highValueAreaV2, FallCardCoverBgColorV2 fallCardCoverBgColorV2, FallLabelStruct fallLabelStruct, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E93.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = highValueAreaV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = fallCardCoverBgColorV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = fallLabelStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool3;
        }
    }
}
