package com.bytedance.kmp.aweme;

import X.C1IZB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZB.class)
/* loaded from: classes49.dex */
public enum QuestionReviewStatusV2 {
    ReviewStatusSelfSeeV2(0),
    ReviewStatusPassV2(1),
    ReviewStatusNotPassV2(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.QuestionReviewStatusV2.Companion
        public final KSerializer<QuestionReviewStatusV2> serializer() {
            return new KSerializer<QuestionReviewStatusV2>() { // from class: X.1IZB
                public final /* synthetic */ C1IZA LIZ = new C1IZA();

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

    QuestionReviewStatusV2(int i) {
        this.value = i;
    }
}
