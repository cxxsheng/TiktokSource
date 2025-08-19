package com.bytedance.kmp.aweme;

import X.C2392521IeV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392521IeV.class)
/* loaded from: classes49.dex */
public enum PrivateTabStyle {
    DISABLE(1),
    LIKE_FIRST(2),
    PRIVATE_FIRST(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PrivateTabStyle.Companion
        public final KSerializer<PrivateTabStyle> serializer() {
            return new KSerializer<PrivateTabStyle>() { // from class: X.1IeV
                public final /* synthetic */ C2392511IeU LIZ = new C2392511IeU();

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

    PrivateTabStyle(int i) {
        this.value = i;
    }
}
