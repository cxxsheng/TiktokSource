package com.bytedance.kmp.aweme;

import X.C2391541Icv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391541Icv.class)
/* loaded from: classes49.dex */
public enum BrandAccountIndustryType {
    DEFAULT_INDUSTRY(0),
    AUTOMOBILE_INDUSTRY(1),
    FILM_INDUSTRY(2),
    GAME_INDUSTRY(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.BrandAccountIndustryType.Companion
        public final KSerializer<BrandAccountIndustryType> serializer() {
            return new KSerializer<BrandAccountIndustryType>() { // from class: X.1Icv
                public final /* synthetic */ C2391531Icu LIZ = new C2391531Icu();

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

    BrandAccountIndustryType(int i) {
        this.value = i;
    }
}
