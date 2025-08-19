package com.bytedance.kmp.aweme;

import X.C2391721IdD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391721IdD.class)
/* loaded from: classes49.dex */
public enum AiGenerationTaskStateEnum {
    AiGenerationTaskQueuing(1),
    AiGenerationTaskGenerated(2),
    AiGenerationTaskFailure(3),
    AiGenerationTaskNotFound(4),
    AiGenerationTaskGeneratedButNotReviewed(5),
    AiGenerationTaskDeleted(9);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AiGenerationTaskStateEnum.Companion
        public final KSerializer<AiGenerationTaskStateEnum> serializer() {
            return new KSerializer<AiGenerationTaskStateEnum>() { // from class: X.1IdD
                public final /* synthetic */ C2391711IdC LIZ = new C2391711IdC();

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

    AiGenerationTaskStateEnum(int i) {
        this.value = i;
    }
}
