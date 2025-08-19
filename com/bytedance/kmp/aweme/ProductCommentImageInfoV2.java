package com.bytedance.kmp.aweme;

import X.C365450EEi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProductCommentImageInfoV2 {
    public static final Companion Companion = new Companion();
    public final CommentAttitudeV2 LIZ;
    public final ProductLabelV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<ProductCommentImageInfoV2> serializer() {
            return C365450EEi.LIZ;
        }
    }

    public ProductCommentImageInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ProductCommentImageInfoV2(int i, CommentAttitudeV2 commentAttitudeV2, ProductLabelV2 productLabelV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365450EEi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = commentAttitudeV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = productLabelV2;
        }
    }
}
