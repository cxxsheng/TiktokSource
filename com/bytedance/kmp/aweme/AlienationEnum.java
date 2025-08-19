package com.bytedance.kmp.aweme;

import X.C2393441Ifz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393441Ifz.class)
/* loaded from: classes49.dex */
public enum AlienationEnum {
    AlienationEnum_Template(2),
    AlienationEnum_Effect(1),
    AlienationEnum_Default(0);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AlienationEnum.Companion
        public final KSerializer<AlienationEnum> serializer() {
            return new KSerializer<AlienationEnum>() { // from class: X.1Ifz
                public final /* synthetic */ C2393431Ify LIZ = new C2393431Ify();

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

    AlienationEnum(int i) {
        this.value = i;
    }
}
