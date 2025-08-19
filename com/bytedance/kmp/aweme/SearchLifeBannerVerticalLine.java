package com.bytedance.kmp.aweme;

import X.C0EG0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchLifeBannerVerticalLine {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<SearchLifeBannerVerticalLine> serializer() {
            return C0EG0.LIZ;
        }
    }

    public SearchLifeBannerVerticalLine() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SearchLifeBannerVerticalLine(int i, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EG0.LIZIZ);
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
