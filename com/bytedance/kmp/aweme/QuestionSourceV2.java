package com.bytedance.kmp.aweme;

import X.C1IZZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZZ.class)
/* loaded from: classes49.dex */
public enum QuestionSourceV2 {
    QuestionSourceFeedDetailV2(0),
    QuestionSourceQuestionCenterV2(1),
    QuestionSourceRepliedCommentV2(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.QuestionSourceV2.Companion
        public final KSerializer<QuestionSourceV2> serializer() {
            return new KSerializer<QuestionSourceV2>() { // from class: X.1IZZ
                public final /* synthetic */ C1IZY LIZ = new C1IZY();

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

    QuestionSourceV2(int i) {
        this.value = i;
    }
}
