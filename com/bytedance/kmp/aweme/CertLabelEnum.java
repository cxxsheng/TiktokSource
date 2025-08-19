package com.bytedance.kmp.aweme;

import X.C2392181Idx;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392181Idx.class)
/* loaded from: classes49.dex */
public enum CertLabelEnum {
    NoLabel(0),
    LabelYellow(1),
    LabelBlue(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CertLabelEnum.Companion
        public final KSerializer<CertLabelEnum> serializer() {
            return new KSerializer<CertLabelEnum>() { // from class: X.1Idx
                public final /* synthetic */ C2392171Idw LIZ = new C2392171Idw();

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

    CertLabelEnum(int i) {
        this.value = i;
    }
}
