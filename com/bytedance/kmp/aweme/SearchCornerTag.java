package com.bytedance.kmp.aweme;

import X.C0EGH;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchCornerTag {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<SearchCornerTag> serializer() {
            return C0EGH.LIZ;
        }
    }

    public SearchCornerTag() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SearchCornerTag(int i, Long l, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
