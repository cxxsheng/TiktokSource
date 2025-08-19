package com.bytedance.kmp.aweme;

import X.C2393101IfR;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393101IfR.class)
/* loaded from: classes49.dex */
public enum LVideoContainerType {
    LVideoContainerType_UNKNOWN(0),
    LVideoContainerType_LONG(1),
    LVideoContainerType_SHORT(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LVideoContainerType.Companion
        public final KSerializer<LVideoContainerType> serializer() {
            return new KSerializer<LVideoContainerType>() { // from class: X.1IfR
                public final /* synthetic */ C2393091IfQ LIZ = new C2393091IfQ();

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

    LVideoContainerType(int i) {
        this.value = i;
    }
}
