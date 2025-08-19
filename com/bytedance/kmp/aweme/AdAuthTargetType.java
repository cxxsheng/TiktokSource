package com.bytedance.kmp.aweme;

import X.C2389761Ia3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389761Ia3.class)
/* loaded from: classes49.dex */
public enum AdAuthTargetType {
    SINGLE_VIDEO(1),
    USER_VIDEO(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdAuthTargetType.Companion
        public final KSerializer<AdAuthTargetType> serializer() {
            return new KSerializer<AdAuthTargetType>() { // from class: X.1Ia3
                public final /* synthetic */ C2389751Ia2 LIZ = new C2389751Ia2();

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

    AdAuthTargetType(int i) {
        this.value = i;
    }
}
