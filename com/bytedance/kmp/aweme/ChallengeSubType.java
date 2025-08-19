package com.bytedance.kmp.aweme;

import X.C2392621Ief;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392621Ief.class)
/* loaded from: classes49.dex */
public enum ChallengeSubType {
    NORMAL_CHALLENGE(0),
    COMMERCE_CHALLENGE(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ChallengeSubType.Companion
        public final KSerializer<ChallengeSubType> serializer() {
            return new KSerializer<ChallengeSubType>() { // from class: X.1Ief
                public final /* synthetic */ C2392611Iee LIZ = new C2392611Iee();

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

    ChallengeSubType(int i) {
        this.value = i;
    }
}
