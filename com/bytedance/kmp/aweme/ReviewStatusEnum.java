package com.bytedance.kmp.aweme;

import X.C2392741Ier;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392741Ier.class)
/* loaded from: classes49.dex */
public enum ReviewStatusEnum {
    COLLECTS_SELF_SEE(1),
    COLLECTS_RESET(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ReviewStatusEnum.Companion
        public final KSerializer<ReviewStatusEnum> serializer() {
            return new KSerializer<ReviewStatusEnum>() { // from class: X.1Ier
                public final /* synthetic */ C2392731Ieq LIZ = new C2392731Ieq();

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

    ReviewStatusEnum(int i) {
        this.value = i;
    }
}
