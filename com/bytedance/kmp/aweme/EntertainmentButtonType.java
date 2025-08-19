package com.bytedance.kmp.aweme;

import X.C2390501IbF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390501IbF.class)
/* loaded from: classes49.dex */
public enum EntertainmentButtonType {
    EntertainmentButtonTypeUnknown(0),
    AdCharge(1),
    SeriesVIP(2),
    Charge(3),
    PreAccess(4),
    EntertainmentButtonType_AdChargeFreeWatch(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentButtonType.Companion
        public final KSerializer<EntertainmentButtonType> serializer() {
            return new KSerializer<EntertainmentButtonType>() { // from class: X.1IbF
                public final /* synthetic */ C2390491IbE LIZ = new C2390491IbE();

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

    EntertainmentButtonType(int i) {
        this.value = i;
    }
}
