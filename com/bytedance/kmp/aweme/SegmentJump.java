package com.bytedance.kmp.aweme;

import X.C364100E9d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SegmentJump {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public static final class Companion {
        public final KSerializer<SegmentJump> serializer() {
            return C364100E9d.LIZ;
        }
    }

    public SegmentJump() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public SegmentJump(int i, Integer num, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Boolean bool4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364100E9d.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool4;
        }
    }
}
