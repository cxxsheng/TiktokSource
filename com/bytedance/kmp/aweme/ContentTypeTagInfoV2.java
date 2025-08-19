package com.bytedance.kmp.aweme;

import X.C0EEO;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ContentTypeTagInfoV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<ContentTypeTagInfoV2> serializer() {
            return C0EEO.LIZ;
        }
    }

    public ContentTypeTagInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ContentTypeTagInfoV2(int i, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEO.LIZIZ);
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
    }
}
