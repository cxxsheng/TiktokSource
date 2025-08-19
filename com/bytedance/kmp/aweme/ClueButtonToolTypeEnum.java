package com.bytedance.kmp.aweme;

import X.C2394001Igt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2394001Igt.class)
/* loaded from: classes49.dex */
public enum ClueButtonToolTypeEnum {
    FORM(101),
    PHONE(201),
    CONSULT(301);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ClueButtonToolTypeEnum.Companion
        public final KSerializer<ClueButtonToolTypeEnum> serializer() {
            return new KSerializer<ClueButtonToolTypeEnum>() { // from class: X.1Igt
                public final /* synthetic */ C2393991Igs LIZ = new C2393991Igs();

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

    ClueButtonToolTypeEnum(int i) {
        this.value = i;
    }
}
