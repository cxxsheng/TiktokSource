package com.bytedance.kmp.aweme;

import X.C1IZN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZN.class)
/* loaded from: classes49.dex */
public enum CollectsSystemType {
    NotSystem(0),
    SystemSeelater(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CollectsSystemType.Companion
        public final KSerializer<CollectsSystemType> serializer() {
            return new KSerializer<CollectsSystemType>() { // from class: X.1IZN
                public final /* synthetic */ C1IZM LIZ = new C1IZM();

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

    CollectsSystemType(int i) {
        this.value = i;
    }
}
