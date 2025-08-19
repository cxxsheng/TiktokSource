package com.bytedance.kmp.aweme;

import X.C2389441IYx;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389441IYx.class)
/* loaded from: classes49.dex */
public enum AnchorPreSeparatorType {
    AnchorPreSeparatorType_Default(0),
    AnchorPreSeparatorType_Vertical(1),
    AnchorPreSeparatorType_Dots(2),
    AnchorPreSeparatorType_Custom(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorPreSeparatorType.Companion
        public final KSerializer<AnchorPreSeparatorType> serializer() {
            return new KSerializer<AnchorPreSeparatorType>() { // from class: X.1IYx
                public final /* synthetic */ C2389431IYw LIZ = new C2389431IYw();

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

    AnchorPreSeparatorType(int i) {
        this.value = i;
    }
}
