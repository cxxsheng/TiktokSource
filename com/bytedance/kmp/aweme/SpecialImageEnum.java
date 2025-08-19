package com.bytedance.kmp.aweme;

import X.C2390841Ibn;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390841Ibn.class)
/* loaded from: classes49.dex */
public enum SpecialImageEnum {
    ProductImage(1),
    LifeEvaluationImage(2),
    ProductCommentImage(3),
    GoodEvaluationImage(4),
    SpecialImageEnum_LifeCardTransImage(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SpecialImageEnum.Companion
        public final KSerializer<SpecialImageEnum> serializer() {
            return new KSerializer<SpecialImageEnum>() { // from class: X.1Ibn
                public final /* synthetic */ C2390831Ibm LIZ = new C2390831Ibm();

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

    SpecialImageEnum(int i) {
        this.value = i;
    }
}
