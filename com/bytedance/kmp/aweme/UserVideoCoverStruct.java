package com.bytedance.kmp.aweme;

import X.C365990EGk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserVideoCoverStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final VideoStructV2 LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<UserVideoCoverStruct> serializer() {
            return C365990EGk.LIZ;
        }
    }

    public UserVideoCoverStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public UserVideoCoverStruct(int i, String str, VideoStructV2 videoStructV2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365990EGk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = videoStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
