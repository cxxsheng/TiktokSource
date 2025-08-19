package com.bytedance.kmp.aweme;

import X.C0ELE;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoMuteStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<VideoMuteStruct> serializer() {
            return C0ELE.LIZ;
        }
    }

    public VideoMuteStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public VideoMuteStruct(int i, Boolean bool, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
