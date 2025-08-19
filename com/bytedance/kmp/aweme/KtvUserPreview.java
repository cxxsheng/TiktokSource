package com.bytedance.kmp.aweme;

import X.C0ELV;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KtvUserPreview {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final WebcastImage LIZJ;
    public final WebcastImage LIZLLL;
    public final WebcastImage LJ;

    public static final class Companion {
        public final KSerializer<KtvUserPreview> serializer() {
            return C0ELV.LIZ;
        }
    }

    public KtvUserPreview() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public KtvUserPreview(int i, Long l, String str, WebcastImage webcastImage, WebcastImage webcastImage2, WebcastImage webcastImage3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = webcastImage;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = webcastImage2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = webcastImage3;
        }
    }
}
