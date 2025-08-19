package com.bytedance.kmp.live.room.message.data;

import X.C372350Ec2;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class TextPieceImage {
    public static final Companion Companion = new Companion();
    public final ImageModel LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPieceImage)) {
            return false;
        }
        TextPieceImage textPieceImage = (TextPieceImage) obj;
        return Intrinsics.areEqual(this.LIZ, textPieceImage.LIZ) && Float.compare(this.LIZIZ, textPieceImage.LIZIZ) == 0;
    }

    public final int hashCode() {
        ImageModel imageModel = this.LIZ;
        return ((imageModel == null ? 0 : imageModel.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPieceImage(imageModel=");
        sb.append(this.LIZ);
        sb.append(", scalingRate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextPieceImage> serializer() {
            return C372350Ec2.LIZ;
        }
    }

    public TextPieceImage() {
        this.LIZ = null;
        this.LIZIZ = 1.0f;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextPieceImage(int i, @ProtoNumber(number = 1) ImageModel imageModel, @ProtoNumber(number = 2) float f) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372350Ec2.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? null : imageModel;
        if ((i & 2) == 0) {
            this.LIZIZ = 1.0f;
        } else {
            this.LIZIZ = f;
        }
    }
}
