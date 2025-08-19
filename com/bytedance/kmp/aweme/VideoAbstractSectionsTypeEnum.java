package com.bytedance.kmp.aweme;

import X.C2391921IdX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391921IdX.class)
/* loaded from: classes49.dex */
public enum VideoAbstractSectionsTypeEnum {
    SectionsBreakType(1),
    SectionsStepType(2),
    SectionsStepOrBreakType(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VideoAbstractSectionsTypeEnum.Companion
        public final KSerializer<VideoAbstractSectionsTypeEnum> serializer() {
            return new KSerializer<VideoAbstractSectionsTypeEnum>() { // from class: X.1IdX
                public final /* synthetic */ C2391911IdW LIZ = new C2391911IdW();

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

    VideoAbstractSectionsTypeEnum(int i) {
        this.value = i;
    }
}
