package com.bytedance.kmp.aweme;

import X.C2389861IaD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389861IaD.class)
/* loaded from: classes49.dex */
public enum HasUserDigType {
    UserNotDigged(0),
    UserDigged(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.HasUserDigType.Companion
        public final KSerializer<HasUserDigType> serializer() {
            return new KSerializer<HasUserDigType>() { // from class: X.1IaD
                public final /* synthetic */ C2389851IaC LIZ = new C2389851IaC();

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

    HasUserDigType(int i) {
        this.value = i;
    }
}
