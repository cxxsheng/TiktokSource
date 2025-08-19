package com.bytedance.kmp.aweme;

import X.C2391301IcX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391301IcX.class)
/* loaded from: classes49.dex */
public enum AiGenerationTaskMediaEnum {
    AiGenerationTaskMediaImage(1),
    AiGenerationTaskMediaVideo(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AiGenerationTaskMediaEnum.Companion
        public final KSerializer<AiGenerationTaskMediaEnum> serializer() {
            return new KSerializer<AiGenerationTaskMediaEnum>() { // from class: X.1IcX
                public final /* synthetic */ C2391291IcW LIZ = new C2391291IcW();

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

    AiGenerationTaskMediaEnum(int i) {
        this.value = i;
    }
}
