package com.bytedance.kmp.aweme;

import X.C2392141Idt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392141Idt.class)
/* loaded from: classes49.dex */
public enum VideoCodecType {
    H264(0),
    H265(1),
    BYTEVC2(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VideoCodecType.Companion
        public final KSerializer<VideoCodecType> serializer() {
            return new KSerializer<VideoCodecType>() { // from class: X.1Idt
                public final /* synthetic */ C2392131Ids LIZ = new C2392131Ids();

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

    VideoCodecType(int i) {
        this.value = i;
    }
}
