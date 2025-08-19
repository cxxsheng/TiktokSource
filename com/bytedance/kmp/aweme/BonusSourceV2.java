package com.bytedance.kmp.aweme;

import X.C2390681IbX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390681IbX.class)
/* loaded from: classes49.dex */
public enum BonusSourceV2 {
    BonusSourceV2_Office(1),
    BonusSourceV2_User(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.BonusSourceV2.Companion
        public final KSerializer<BonusSourceV2> serializer() {
            return new KSerializer<BonusSourceV2>() { // from class: X.1IbX
                public final /* synthetic */ C2390671IbW LIZ = new C2390671IbW();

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

    BonusSourceV2(int i) {
        this.value = i;
    }
}
