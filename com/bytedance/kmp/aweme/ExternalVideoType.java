package com.bytedance.kmp.aweme;

import X.C2392441IeN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392441IeN.class)
/* loaded from: classes49.dex */
public enum ExternalVideoType {
    EXTERNAL_GENERAL(0),
    EXTERNAL_XIGUA(1),
    EXTERNAL_DONGCHEDI(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ExternalVideoType.Companion
        public final KSerializer<ExternalVideoType> serializer() {
            return new KSerializer<ExternalVideoType>() { // from class: X.1IeN
                public final /* synthetic */ C2392431IeM LIZ = new C2392431IeM();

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

    ExternalVideoType(int i) {
        this.value = i;
    }
}
