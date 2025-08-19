package com.bytedance.kmp.aweme;

import X.C0ER5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesIcpStructV2 {
    public static final Companion Companion = new Companion();
    public final SeriesIcpPosStructV2 LIZ;
    public final SeriesIcpPosStructV2 LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final SeriesIcpPosStructV2 LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;

    public static final class Companion {
        public final KSerializer<SeriesIcpStructV2> serializer() {
            return C0ER5.LIZ;
        }
    }

    public SeriesIcpStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }

    public SeriesIcpStructV2(int i, SeriesIcpPosStructV2 seriesIcpPosStructV2, SeriesIcpPosStructV2 seriesIcpPosStructV22, String str, Integer num, Integer num2, Integer num3, String str2, SeriesIcpPosStructV2 seriesIcpPosStructV23, String str3, Integer num4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ER5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = seriesIcpPosStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = seriesIcpPosStructV22;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = seriesIcpPosStructV23;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num4;
        }
    }
}
