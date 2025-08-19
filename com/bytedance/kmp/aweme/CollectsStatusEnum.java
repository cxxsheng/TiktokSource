package com.bytedance.kmp.aweme;

import X.C2389461IYz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389461IYz.class)
/* loaded from: classes49.dex */
public enum CollectsStatusEnum {
    COLLECTS_PRIVATE(0),
    COLLECTS_NORMAL(1),
    COLLECTS_DELETED(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CollectsStatusEnum.Companion
        public final KSerializer<CollectsStatusEnum> serializer() {
            return new KSerializer<CollectsStatusEnum>() { // from class: X.1IYz
                public final /* synthetic */ C2389451IYy LIZ = new C2389451IYy();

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

    CollectsStatusEnum(int i) {
        this.value = i;
    }
}
