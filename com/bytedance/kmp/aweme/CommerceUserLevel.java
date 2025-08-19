package com.bytedance.kmp.aweme;

import X.C2390481IbD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390481IbD.class)
/* loaded from: classes49.dex */
public enum CommerceUserLevel {
    WITHOUT_LEVEL(0),
    ONE(1),
    TWO(2),
    THREE(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommerceUserLevel.Companion
        public final KSerializer<CommerceUserLevel> serializer() {
            return new KSerializer<CommerceUserLevel>() { // from class: X.1IbD
                public final /* synthetic */ C2390471IbC LIZ = new C2390471IbC();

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

    CommerceUserLevel(int i) {
        this.value = i;
    }
}
