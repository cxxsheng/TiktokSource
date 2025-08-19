package com.bytedance.kmp.aweme;

import X.C2392601Ied;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392601Ied.class)
/* loaded from: classes49.dex */
public enum AigcMediaEnum {
    AigcMediaImage(1),
    AigcMediaVideo(2),
    AigcMediaText(3),
    AigcMediaMusic(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AigcMediaEnum.Companion
        public final KSerializer<AigcMediaEnum> serializer() {
            return new KSerializer<AigcMediaEnum>() { // from class: X.1Ied
                public final /* synthetic */ C2392591Iec LIZ = new C2392591Iec();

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

    AigcMediaEnum(int i) {
        this.value = i;
    }
}
