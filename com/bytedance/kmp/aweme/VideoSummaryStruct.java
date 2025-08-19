package com.bytedance.kmp.aweme;

import X.C0EL7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoSummaryStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final VideoSummaryPrefixStruct LIZIZ;

    public static final class Companion {
        public final KSerializer<VideoSummaryStruct> serializer() {
            return C0EL7.LIZ;
        }
    }

    public VideoSummaryStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public VideoSummaryStruct(int i, String str, VideoSummaryPrefixStruct videoSummaryPrefixStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL7.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = videoSummaryPrefixStruct;
        }
    }
}
