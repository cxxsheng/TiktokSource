package com.bytedance.kmp.aweme;

import X.C2391401Ich;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391401Ich.class)
/* loaded from: classes49.dex */
public enum MallType {
    MallType_WALKING_STREET(1),
    MallType_SHOPPING_MALL(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MallType.Companion
        public final KSerializer<MallType> serializer() {
            return new KSerializer<MallType>() { // from class: X.1Ich
                public final /* synthetic */ C2391391Icg LIZ = new C2391391Icg();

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

    MallType(int i) {
        this.value = i;
    }
}
