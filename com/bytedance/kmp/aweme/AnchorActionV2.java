package com.bytedance.kmp.aweme;

import X.C366590EIs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorActionV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final AnchorDetailPageInfoV2 LIZJ;

    public static final class Companion {
        public final KSerializer<AnchorActionV2> serializer() {
            return C366590EIs.LIZ;
        }
    }

    public AnchorActionV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AnchorActionV2(int i, String str, Integer num, AnchorDetailPageInfoV2 anchorDetailPageInfoV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366590EIs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = anchorDetailPageInfoV2;
        }
    }
}
