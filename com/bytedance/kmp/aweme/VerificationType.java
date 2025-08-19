package com.bytedance.kmp.aweme;

import X.C2391061Ic9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391061Ic9.class)
/* loaded from: classes49.dex */
public enum VerificationType {
    UNCERTIFIED(0),
    DEFAULT(1),
    ORIGINAL_MUSICIAN(2),
    EFFECT_ARTIST(3),
    SERIES_CREATOR(4),
    OFFICAL_EFFECT_ARTIST(5),
    TEMPLATE_CREATOR(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VerificationType.Companion
        public final KSerializer<VerificationType> serializer() {
            return new KSerializer<VerificationType>() { // from class: X.1Ic9
                public final /* synthetic */ C2391051Ic8 LIZ = new C2391051Ic8();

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

    VerificationType(int i) {
        this.value = i;
    }
}
