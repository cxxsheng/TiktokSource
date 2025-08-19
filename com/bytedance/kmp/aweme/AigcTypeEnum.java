package com.bytedance.kmp.aweme;

import X.C2393241Iff;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393241Iff.class)
/* loaded from: classes49.dex */
public enum AigcTypeEnum {
    AigcTypeText2Image(1),
    AigcTypeImage2Image(2),
    AigcTypeAiDance(3),
    AigcTypeLoraPortrait(4),
    AigcTypeAigcGeneral(5),
    AigcTypeLoraPortraitUgc(6),
    AigcTypeAiTemplate(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AigcTypeEnum.Companion
        public final KSerializer<AigcTypeEnum> serializer() {
            return new KSerializer<AigcTypeEnum>() { // from class: X.1Iff
                public final /* synthetic */ C2393231Ife LIZ = new C2393231Ife();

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

    AigcTypeEnum(int i) {
        this.value = i;
    }
}
