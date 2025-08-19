package com.bytedance.kmp.aweme;

import X.C2389361IYp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389361IYp.class)
/* loaded from: classes49.dex */
public enum QaQuestionTypeV2 {
    QaQuestionTypeCommentV2(0),
    QaQuestionTypeItemV2(1),
    QaQuestionTypeTextV2(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.QaQuestionTypeV2.Companion
        public final KSerializer<QaQuestionTypeV2> serializer() {
            return new KSerializer<QaQuestionTypeV2>() { // from class: X.1IYp
                public final /* synthetic */ C2389351IYo LIZ = new C2389351IYo();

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

    QaQuestionTypeV2(int i) {
        this.value = i;
    }
}
