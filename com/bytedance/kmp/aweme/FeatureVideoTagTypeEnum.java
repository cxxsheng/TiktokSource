package com.bytedance.kmp.aweme;

import X.C2393081IfP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393081IfP.class)
/* loaded from: classes49.dex */
public enum FeatureVideoTagTypeEnum {
    FEATURE_MV(0),
    FEATURE_SINGING(1),
    FEATURE_FULL_VERSION(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FeatureVideoTagTypeEnum.Companion
        public final KSerializer<FeatureVideoTagTypeEnum> serializer() {
            return new KSerializer<FeatureVideoTagTypeEnum>() { // from class: X.1IfP
                public final /* synthetic */ C2393071IfO LIZ = new C2393071IfO();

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

    FeatureVideoTagTypeEnum(int i) {
        this.value = i;
    }
}
