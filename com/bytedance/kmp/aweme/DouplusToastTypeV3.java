package com.bytedance.kmp.aweme;

import X.C2393841Igd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393841Igd.class)
/* loaded from: classes49.dex */
public enum DouplusToastTypeV3 {
    DOUPLUS_PROMOTION(1),
    DOUPLUS_USERSIDE(2),
    DOUPLUS_FORNEWUSER(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.DouplusToastTypeV3.Companion
        public final KSerializer<DouplusToastTypeV3> serializer() {
            return new KSerializer<DouplusToastTypeV3>() { // from class: X.1Igd
                public final /* synthetic */ C2393831Igc LIZ = new C2393831Igc();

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

    DouplusToastTypeV3(int i) {
        this.value = i;
    }
}
