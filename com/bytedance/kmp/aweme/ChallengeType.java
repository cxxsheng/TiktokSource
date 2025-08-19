package com.bytedance.kmp.aweme;

import X.C2392821Iez;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392821Iez.class)
/* loaded from: classes49.dex */
public enum ChallengeType {
    CHALLENGE(0),
    HASHTAG(1),
    OFFICIAL(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ChallengeType.Companion
        public final KSerializer<ChallengeType> serializer() {
            return new KSerializer<ChallengeType>() { // from class: X.1Iez
                public final /* synthetic */ C2392811Iey LIZ = new C2392811Iey();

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

    ChallengeType(int i) {
        this.value = i;
    }
}
