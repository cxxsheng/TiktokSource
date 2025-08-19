package com.bytedance.kmp.aweme;

import X.C2392041Idj;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392041Idj.class)
/* loaded from: classes49.dex */
public enum MediaType {
    MediaTypePic(2),
    MediaTypeVideo(4),
    MediaTypeForward(21),
    MediaTypeCarousel(42);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MediaType.Companion
        public final KSerializer<MediaType> serializer() {
            return new KSerializer<MediaType>() { // from class: X.1Idj
                public final /* synthetic */ C2392031Idi LIZ = new C2392031Idi();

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

    MediaType(int i) {
        this.value = i;
    }
}
