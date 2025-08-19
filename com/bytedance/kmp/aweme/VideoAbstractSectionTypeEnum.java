package com.bytedance.kmp.aweme;

import X.C2391701IdB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391701IdB.class)
/* loaded from: classes49.dex */
public enum VideoAbstractSectionTypeEnum {
    SectionBreakType(1),
    SectionStepType(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VideoAbstractSectionTypeEnum.Companion
        public final KSerializer<VideoAbstractSectionTypeEnum> serializer() {
            return new KSerializer<VideoAbstractSectionTypeEnum>() { // from class: X.1IdB
                public final /* synthetic */ C2391691IdA LIZ = new C2391691IdA();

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

    VideoAbstractSectionTypeEnum(int i) {
        this.value = i;
    }
}
