package com.bytedance.kmp.aweme;

import X.C366380EHx;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CreatorUserTag {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;

    public static final class Companion {
        public final KSerializer<CreatorUserTag> serializer() {
            return C366380EHx.LIZ;
        }
    }

    public CreatorUserTag() {
        this.LIZ = null;
    }

    public CreatorUserTag(int i, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366380EHx.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
    }
}
