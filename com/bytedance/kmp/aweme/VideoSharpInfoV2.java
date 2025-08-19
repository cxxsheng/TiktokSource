package com.bytedance.kmp.aweme;

import X.C0ERU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoSharpInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final int[] LJ;
    public final int[] LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<VideoSharpInfoV2> serializer() {
            return C0ERU.LIZ;
        }
    }

    public VideoSharpInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public VideoSharpInfoV2(int i, Integer num, Integer num2, Integer num3, Integer num4, int[] iArr, int[] iArr2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = iArr;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = iArr2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str;
        }
    }
}
