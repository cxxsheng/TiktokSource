package com.bytedance.kmp.aweme;

import X.C2390041IaV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390041IaV.class)
/* loaded from: classes49.dex */
public enum CommerceLabelType {
    LABEL_SHOP_ENTRY_TOP(1),
    LABEL_SHOP_ENTRY_BELOW(2),
    LABEL_COMMERCE_FRIEND_ATTR(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommerceLabelType.Companion
        public final KSerializer<CommerceLabelType> serializer() {
            return new KSerializer<CommerceLabelType>() { // from class: X.1IaV
                public final /* synthetic */ C2390031IaU LIZ = new C2390031IaU();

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

    CommerceLabelType(int i) {
        this.value = i;
    }
}
