package com.bytedance.kmp.aweme;

import X.C2392661Iej;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392661Iej.class)
/* loaded from: classes49.dex */
public enum FamiliarConfidence {
    FamiliarConfidence_NONE(0),
    FamiliarConfidence_HIGH(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FamiliarConfidence.Companion
        public final KSerializer<FamiliarConfidence> serializer() {
            return new KSerializer<FamiliarConfidence>() { // from class: X.1Iej
                public final /* synthetic */ C2392651Iei LIZ = new C2392651Iei();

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

    FamiliarConfidence(int i) {
        this.value = i;
    }
}
