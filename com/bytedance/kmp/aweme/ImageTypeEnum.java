package com.bytedance.kmp.aweme;

import X.C2391601Id1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391601Id1.class)
/* loaded from: classes49.dex */
public enum ImageTypeEnum {
    TitleImage(1),
    LynxImage(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ImageTypeEnum.Companion
        public final KSerializer<ImageTypeEnum> serializer() {
            return new KSerializer<ImageTypeEnum>() { // from class: X.1Id1
                public final /* synthetic */ C2391591Id0 LIZ = new C2391591Id0();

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

    ImageTypeEnum(int i) {
        this.value = i;
    }
}
