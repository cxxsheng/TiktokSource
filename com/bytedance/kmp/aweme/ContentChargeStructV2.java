package com.bytedance.kmp.aweme;

import X.C363850E8e;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ContentChargeStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final PreviewConfigV2 LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Long LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public static final class Companion {
        public final KSerializer<ContentChargeStructV2> serializer() {
            return C363850E8e.LIZ;
        }
    }

    public ContentChargeStructV2() {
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
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }

    public ContentChargeStructV2(int i, Boolean bool, Boolean bool2, PreviewConfigV2 previewConfigV2, Boolean bool3, Boolean bool4, Long l, Boolean bool5, Boolean bool6, String str, Boolean bool7, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363850E8e.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = previewConfigV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool6;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool7;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str3;
        }
    }
}
