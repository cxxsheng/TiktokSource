package com.bytedance.kmp.aweme;

import X.C2390121Iad;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390121Iad.class)
/* loaded from: classes33.dex */
public enum PastMemoryType {
    PastMemorySubType_ACTIVITY(1),
    PastMemorySubType_PROMOT(2),
    PastMemorySubType_TODAY_IN_HISTORY(3),
    PastMemorySubType_TODAY_IN_HISTORY_LOCAL(4),
    PastMemorySubType_MONTH_REVIEW(5),
    PastMemorySubType_MOMENT_RELIVE(6),
    PastMemorySubType_SPECIFIC_REVIEW(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PastMemoryType.Companion
        public final KSerializer<PastMemoryType> serializer() {
            return new KSerializer<PastMemoryType>() { // from class: X.1Iad
                public final /* synthetic */ C2390111Iac LIZ = new C2390111Iac();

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

    PastMemoryType(int i) {
        this.value = i;
    }
}
