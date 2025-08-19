package com.bytedance.kmp.aweme;

import X.C367620EMr;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LinkUserInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<LinkUserInfoStructV2> serializer() {
            return C367620EMr.LIZ;
        }
    }

    public LinkUserInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LinkUserInfoStructV2(int i, Integer num, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367620EMr.LIZIZ);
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
    }
}
