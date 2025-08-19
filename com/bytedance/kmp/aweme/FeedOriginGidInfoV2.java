package com.bytedance.kmp.aweme;

import X.C0EFA;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedOriginGidInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Long LJFF;

    public static final class Companion {
        public final KSerializer<FeedOriginGidInfoV2> serializer() {
            return C0EFA.LIZ;
        }
    }

    public FeedOriginGidInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FeedOriginGidInfoV2(int i, Integer num, String str, Integer num2, Integer num3, Integer num4, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l;
        }
    }
}
