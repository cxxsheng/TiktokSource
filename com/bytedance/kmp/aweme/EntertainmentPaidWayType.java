package com.bytedance.kmp.aweme;

import X.C2391361Icd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391361Icd.class)
/* loaded from: classes49.dex */
public enum EntertainmentPaidWayType {
    EntertainmentPaidWayType_Default(1),
    EntertainmentPaidWayType_StandBy(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentPaidWayType.Companion
        public final KSerializer<EntertainmentPaidWayType> serializer() {
            return new KSerializer<EntertainmentPaidWayType>() { // from class: X.1Icd
                public final /* synthetic */ C2391351Icc LIZ = new C2391351Icc();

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

    EntertainmentPaidWayType(int i) {
        this.value = i;
    }
}
