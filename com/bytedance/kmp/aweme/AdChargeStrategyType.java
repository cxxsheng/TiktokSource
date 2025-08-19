package com.bytedance.kmp.aweme;

import X.C2390221Ian;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390221Ian.class)
/* loaded from: classes49.dex */
public enum AdChargeStrategyType {
    AdChargeStrategyDefaul(0),
    AdChargeStrategyGrowth(1),
    AdChargeStrategyGrant(2),
    AdChargeStrategyGrowthIAA(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdChargeStrategyType.Companion
        public final KSerializer<AdChargeStrategyType> serializer() {
            return new KSerializer<AdChargeStrategyType>() { // from class: X.1Ian
                public final /* synthetic */ C2390211Iam LIZ = new C2390211Iam();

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

    AdChargeStrategyType(int i) {
        this.value = i;
    }
}
