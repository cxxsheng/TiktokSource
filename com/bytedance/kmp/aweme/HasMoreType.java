package com.bytedance.kmp.aweme;

import X.C2389621IZp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389621IZp.class)
/* loaded from: classes49.dex */
public enum HasMoreType {
    TrueMore(1),
    FalseMore(0);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.HasMoreType.Companion
        public final KSerializer<HasMoreType> serializer() {
            return new KSerializer<HasMoreType>() { // from class: X.1IZp
                public final /* synthetic */ C2389611IZo LIZ = new C2389611IZo();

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

    HasMoreType(int i) {
        this.value = i;
    }
}
