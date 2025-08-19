package com.bytedance.kmp.play_feedback.model;

import X.C370840EZb;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UploadImageResponse {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public static final class Companion {
        public final KSerializer<UploadImageResponse> serializer() {
            return C370840EZb.LIZ;
        }
    }

    public UploadImageResponse() {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
    }

    public UploadImageResponse(int i, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C370840EZb.LIZIZ);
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
            this.LIZJ = "";
        } else {
            this.LIZJ = str3;
        }
    }
}
