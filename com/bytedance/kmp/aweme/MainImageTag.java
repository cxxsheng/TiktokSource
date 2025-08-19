package com.bytedance.kmp.aweme;

import X.C0EOS;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MainImageTag {
    public static final Companion Companion = new Companion();
    public final TagInfo LIZ;
    public final TagInfo LIZIZ;

    public static final class Companion {
        public final KSerializer<MainImageTag> serializer() {
            return C0EOS.LIZ;
        }
    }

    public MainImageTag() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public MainImageTag(int i, TagInfo tagInfo, TagInfo tagInfo2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = tagInfo;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = tagInfo2;
        }
    }
}
