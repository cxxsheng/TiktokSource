package com.bytedance.kmp.aweme;

import X.C364120E9f;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TCVideoRedPacketStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Boolean LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<TCVideoRedPacketStructV2> serializer() {
            return C364120E9f.LIZ;
        }
    }

    public TCVideoRedPacketStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public TCVideoRedPacketStructV2(int i, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364120E9f.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str6;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool;
        }
    }
}
