package com.bytedance.kmp.aweme;

import X.C2393381Ift;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393381Ift.class)
/* loaded from: classes49.dex */
public enum PromotionElasticType {
    NORMAL(1),
    NEW(2),
    RECOMMEND(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PromotionElasticType.Companion
        public final KSerializer<PromotionElasticType> serializer() {
            return new KSerializer<PromotionElasticType>() { // from class: X.1Ift
                public final /* synthetic */ C2393371Ifs LIZ = new C2393371Ifs();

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

    PromotionElasticType(int i) {
        this.value = i;
    }
}
