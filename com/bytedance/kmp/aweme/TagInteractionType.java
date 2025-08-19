package com.bytedance.kmp.aweme;

import X.C2392341IeD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392341IeD.class)
/* loaded from: classes49.dex */
public enum TagInteractionType {
    TAG_INTERACTION_CUSTOM(1),
    TAG_INTERACTION_USER(2),
    TAG_INTERACTION_POI(3),
    TAG_INTERACTION_PRODUCT(4),
    TAG_INTERACTION_BRAND(5),
    TagInteractionType_TAG_INTERACTION_LIFE_CARD_IMAGE(7),
    TAG_SHOOT_POSITION(8);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TagInteractionType.Companion
        public final KSerializer<TagInteractionType> serializer() {
            return new KSerializer<TagInteractionType>() { // from class: X.1IeD
                public final /* synthetic */ C2392331IeC LIZ = new C2392331IeC();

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

    TagInteractionType(int i) {
        this.value = i;
    }
}
