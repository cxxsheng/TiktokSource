package com.bytedance.kmp.aweme;

import X.C1IZ7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZ7.class)
/* loaded from: classes49.dex */
public enum NearbyTabBubbleType {
    Nearby(0),
    Life(1),
    Mall(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.NearbyTabBubbleType.Companion
        public final KSerializer<NearbyTabBubbleType> serializer() {
            return new KSerializer<NearbyTabBubbleType>() { // from class: X.1IZ7
                public final /* synthetic */ C1IZ6 LIZ = new C1IZ6();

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

    NearbyTabBubbleType(int i) {
        this.value = i;
    }
}
