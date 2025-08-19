package com.bytedance.kmp.aweme;

import X.C2389701IZx;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389701IZx.class)
/* loaded from: classes49.dex */
public enum ReactDuetLimit {
    CAN(0),
    CAN_NOT(1),
    AD_CAN_NOT(2),
    FRIEND_CAN(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ReactDuetLimit.Companion
        public final KSerializer<ReactDuetLimit> serializer() {
            return new KSerializer<ReactDuetLimit>() { // from class: X.1IZx
                public final /* synthetic */ C2389691IZw LIZ = new C2389691IZw();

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

    ReactDuetLimit(int i) {
        this.value = i;
    }
}
