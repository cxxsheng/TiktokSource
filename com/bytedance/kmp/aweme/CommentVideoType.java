package com.bytedance.kmp.aweme;

import X.C2389581IZl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389581IZl.class)
/* loaded from: classes49.dex */
public enum CommentVideoType {
    CAMERA_VIDEO(3),
    UPLOAD_VIDEO(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommentVideoType.Companion
        public final KSerializer<CommentVideoType> serializer() {
            return new KSerializer<CommentVideoType>() { // from class: X.1IZl
                public final /* synthetic */ C2389571IZk LIZ = new C2389571IZk();

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return this.LIZ.LIZJ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    return this.LIZ.deserialize(decoder);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object value) {
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZ.serialize(encoder, value);
                }
            };
        }
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    CommentVideoType(int i) {
        this.value = i;
    }
}
