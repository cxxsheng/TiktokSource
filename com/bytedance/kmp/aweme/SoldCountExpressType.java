package com.bytedance.kmp.aweme;

import X.C2390601IbP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390601IbP.class)
/* loaded from: classes49.dex */
public enum SoldCountExpressType {
    ExpressType_UnKnown(0),
    ExpressType_SoldCount(1),
    ExpressType_HalfYearSoldCount(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SoldCountExpressType.Companion
        public final KSerializer<SoldCountExpressType> serializer() {
            return new KSerializer<SoldCountExpressType>() { // from class: X.1IbP
                public final /* synthetic */ C2390591IbO LIZ = new C2390591IbO();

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

    SoldCountExpressType(int i) {
        this.value = i;
    }
}
