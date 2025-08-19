package com.bytedance.kmp.aweme;

import X.C2392561IeZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392561IeZ.class)
/* loaded from: classes49.dex */
public enum TagStyleEnum {
    Weak(1),
    Strong(2),
    United(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TagStyleEnum.Companion
        public final KSerializer<TagStyleEnum> serializer() {
            return new KSerializer<TagStyleEnum>() { // from class: X.1IeZ
                public final /* synthetic */ C2392551IeY LIZ = new C2392551IeY();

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

    TagStyleEnum(int i) {
        this.value = i;
    }
}
