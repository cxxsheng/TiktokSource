package com.bytedance.kmp.aweme;

import X.C2390581IbN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390581IbN.class)
/* loaded from: classes49.dex */
public enum RedPacketType {
    STAR_RED_PACKET(1),
    USER_RED_PACKET(2),
    REGULATION_RED_PACKET(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RedPacketType.Companion
        public final KSerializer<RedPacketType> serializer() {
            return new KSerializer<RedPacketType>() { // from class: X.1IbN
                public final /* synthetic */ C2390571IbM LIZ = new C2390571IbM();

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

    RedPacketType(int i) {
        this.value = i;
    }
}
