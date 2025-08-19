package com.bytedance.kmp.aweme;

import X.C2390981Ic1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390981Ic1.class)
/* loaded from: classes49.dex */
public enum PitayaRedPacketStatus {
    RedPacketLocked(1),
    RedPacketCanReceive(2),
    RedPacketReceived(3),
    RedPacketInvalid(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PitayaRedPacketStatus.Companion
        public final KSerializer<PitayaRedPacketStatus> serializer() {
            return new KSerializer<PitayaRedPacketStatus>() { // from class: X.1Ic1
                public final /* synthetic */ C2390971Ic0 LIZ = new C2390971Ic0();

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

    PitayaRedPacketStatus(int i) {
        this.value = i;
    }
}
