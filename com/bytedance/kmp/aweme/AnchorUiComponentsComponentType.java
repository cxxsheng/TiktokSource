package com.bytedance.kmp.aweme;

import X.C1IY4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IY4.class)
/* loaded from: classes50.dex */
public enum AnchorUiComponentsComponentType {
    ICON(1),
    TEXT(2),
    TAG(3),
    ARROW(4),
    SEPARATOR(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorUiComponentsComponentType.Companion
        public final KSerializer<AnchorUiComponentsComponentType> serializer() {
            return new KSerializer<AnchorUiComponentsComponentType>() { // from class: X.1IY4
                public final /* synthetic */ C1IY8 LIZ = new C1IY8();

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

    AnchorUiComponentsComponentType(int i) {
        this.value = i;
    }
}
