package com.bytedance.kmp.aweme;

import X.C2391141IcH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391141IcH.class)
/* loaded from: classes49.dex */
public enum EntertainmentItemRightStatus {
    EntertainmentItemRightStatus_Default(0),
    EntertainmentItemRightStatus_UnPaid(1),
    EntertainmentItemRightStatus_Paid(2),
    EntertainmentItemRightStatus_PartPaid(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentItemRightStatus.Companion
        public final KSerializer<EntertainmentItemRightStatus> serializer() {
            return new KSerializer<EntertainmentItemRightStatus>() { // from class: X.1IcH
                public final /* synthetic */ C2391131IcG LIZ = new C2391131IcG();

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

    EntertainmentItemRightStatus(int i) {
        this.value = i;
    }
}
