package com.bytedance.kmp.aweme;

import X.C1IZD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZD.class)
/* loaded from: classes49.dex */
public enum SeriesChargeType {
    ChargeTypeAll(0),
    ChargeTypeFree(1),
    ChargeTypeSeriesVIP(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SeriesChargeType.Companion
        public final KSerializer<SeriesChargeType> serializer() {
            return new KSerializer<SeriesChargeType>() { // from class: X.1IZD
                public final /* synthetic */ C1IZC LIZ = new C1IZC();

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

    SeriesChargeType(int i) {
        this.value = i;
    }
}
