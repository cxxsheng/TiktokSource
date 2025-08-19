package com.bytedance.kmp.aweme;

import X.C2392401IeJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392401IeJ.class)
/* loaded from: classes49.dex */
public enum CertLabelStyleEnum {
    CertLabelStyleEnum_NoLabel(0),
    CertLabelStyleEnum_LabelYellow(1),
    CertLabelStyleEnum_LabelBlue(2),
    CertLabelStyleEnum_LabelLinearYellowV(3),
    CertLabelStyleEnum_LabelBlackGoldV(4),
    CertLabelStyleEnum_LabelLinearBlueV(5),
    CertLabelStyleEnum_LabelBlackBlueV(6),
    CertLabelStyleEnum_LabelRedV(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CertLabelStyleEnum.Companion
        public final KSerializer<CertLabelStyleEnum> serializer() {
            return new KSerializer<CertLabelStyleEnum>() { // from class: X.1IeJ
                public final /* synthetic */ C2392391IeI LIZ = new C2392391IeI();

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

    CertLabelStyleEnum(int i) {
        this.value = i;
    }
}
