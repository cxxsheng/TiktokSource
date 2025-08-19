package com.bytedance.kmp.aweme;

import X.C2390081IaZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390081IaZ.class)
/* loaded from: classes49.dex */
public enum HasUserUrgeType {
    UserNotUrge(0),
    UserUrged(1),
    UserAllowToBeSentGift(2),
    UserHasBeenSentGift(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.HasUserUrgeType.Companion
        public final KSerializer<HasUserUrgeType> serializer() {
            return new KSerializer<HasUserUrgeType>() { // from class: X.1IaZ
                public final /* synthetic */ C2390071IaY LIZ = new C2390071IaY();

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

    HasUserUrgeType(int i) {
        this.value = i;
    }
}
