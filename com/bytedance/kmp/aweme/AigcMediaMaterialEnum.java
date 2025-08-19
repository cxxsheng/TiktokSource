package com.bytedance.kmp.aweme;

import X.C2392801Iex;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392801Iex.class)
/* loaded from: classes49.dex */
public enum AigcMediaMaterialEnum {
    AigcMediaMaterialUrl(1),
    AigcMediaMaterialByte(2),
    AigcMediaMaterialText(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AigcMediaMaterialEnum.Companion
        public final KSerializer<AigcMediaMaterialEnum> serializer() {
            return new KSerializer<AigcMediaMaterialEnum>() { // from class: X.1Iex
                public final /* synthetic */ C2392791Iew LIZ = new C2392791Iew();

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

    AigcMediaMaterialEnum(int i) {
        this.value = i;
    }
}
