package com.bytedance.kmp.live.bean;

import X.C384820Ew9;
import com.bytedance.kmp.live.bean.base.ImageModel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SpliceLabel {
    public static final Companion Companion = new Companion();
    public static final int LJIIJJI = 8;
    public final String LIZ;
    public final String LIZIZ;
    public final ImageModel LIZJ;
    public final ImageModel LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;

    public static final class Companion {
        public final KSerializer<SpliceLabel> serializer() {
            return C384820Ew9.LIZ;
        }
    }

    public SpliceLabel() {
        this.LIZ = "";
        this.LIZIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public SpliceLabel(int i, String str, String str2, ImageModel imageModel, ImageModel imageModel2, long j, long j2, long j3, long j4, long j5, long j6, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384820Ew9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = "";
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = imageModel;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = imageModel2;
        }
        if ((i & 16) == 0) {
            this.LJ = 0L;
        } else {
            this.LJ = j;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j2;
        }
        if ((i & 64) == 0) {
            this.LJI = 0L;
        } else {
            this.LJI = j3;
        }
        if ((i & 128) == 0) {
            this.LJII = 0L;
        } else {
            this.LJII = j4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0L;
        } else {
            this.LJIIIIZZ = j5;
        }
        this.LJIIIZ = (i & 512) != 0 ? j6 : 0L;
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str3;
        }
    }
}
