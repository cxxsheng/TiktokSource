package com.bytedance.kmp.aweme;

import X.C1IZJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZJ.class)
/* loaded from: classes49.dex */
public enum AnchorReviewStatusEnum {
    REVIEWING(0),
    PASSED(1),
    DENIED(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorReviewStatusEnum.Companion
        public final KSerializer<AnchorReviewStatusEnum> serializer() {
            return new KSerializer<AnchorReviewStatusEnum>() { // from class: X.1IZJ
                public final /* synthetic */ C1IZI LIZ = new C1IZI();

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

    AnchorReviewStatusEnum(int i) {
        this.value = i;
    }
}
