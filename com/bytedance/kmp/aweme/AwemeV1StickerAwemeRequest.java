package com.bytedance.kmp.aweme;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AwemeV1StickerAwemeRequest {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<AwemeV1StickerAwemeRequest> serializer() {
            return AwemeV1StickerAwemeRequest$$serializer.LIZ;
        }
    }

    public AwemeV1StickerAwemeRequest() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AwemeV1StickerAwemeRequest(int i, Integer num, Integer num2, Long l, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, AwemeV1StickerAwemeRequest$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
