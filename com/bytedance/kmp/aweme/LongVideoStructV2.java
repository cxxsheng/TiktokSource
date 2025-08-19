package com.bytedance.kmp.aweme;

import X.C0E91;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LongVideoStructV2 {
    public static final Companion Companion = new Companion();
    public final VideoStructV2 LIZ;
    public final Integer LIZIZ;
    public final Double LIZJ;
    public final VideoControlV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<LongVideoStructV2> serializer() {
            return C0E91.LIZ;
        }
    }

    public LongVideoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public LongVideoStructV2(int i, VideoStructV2 videoStructV2, Integer num, Double d, VideoControlV2 videoControlV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E91.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = videoStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = d;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = videoControlV2;
        }
    }
}
