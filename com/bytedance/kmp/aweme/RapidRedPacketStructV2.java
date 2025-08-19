package com.bytedance.kmp.aweme;

import X.C0E9U;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RapidRedPacketStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final RapidPopWindowStructV2 LJ;
    public final Integer LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<RapidRedPacketStructV2> serializer() {
            return C0E9U.LIZ;
        }
    }

    public RapidRedPacketStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public RapidRedPacketStructV2(int i, Boolean bool, Integer num, Boolean bool2, Boolean bool3, RapidPopWindowStructV2 rapidPopWindowStructV2, Integer num2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9U.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rapidPopWindowStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str;
        }
    }
}
