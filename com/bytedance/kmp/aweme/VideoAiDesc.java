package com.bytedance.kmp.aweme;

import X.C0ELK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoAiDesc {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final BasicPrefixStruct LIZJ;

    public static final class Companion {
        public final KSerializer<VideoAiDesc> serializer() {
            return C0ELK.LIZ;
        }
    }

    public VideoAiDesc() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public VideoAiDesc(int i, String str, String str2, BasicPrefixStruct basicPrefixStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELK.LIZIZ);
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
            this.LIZJ = basicPrefixStruct;
        }
    }
}
