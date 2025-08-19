package com.bytedance.kmp.aweme;

import X.C2394061Igz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2394061Igz.class)
/* loaded from: classes49.dex */
public enum LabelElementType {
    ElementText(0),
    ElementMultiTexts(1),
    ElementImage(2),
    ElementMultiImages(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelElementType.Companion
        public final KSerializer<LabelElementType> serializer() {
            return new KSerializer<LabelElementType>() { // from class: X.1Igz
                public final /* synthetic */ C2394051Igy LIZ = new C2394051Igy();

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

    LabelElementType(int i) {
        this.value = i;
    }
}
