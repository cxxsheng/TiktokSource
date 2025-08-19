package com.bytedance.kmp.aweme;

import X.C2393461Ig1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393461Ig1.class)
/* loaded from: classes49.dex */
public enum ClickDisplayType {
    DisplayDefault(0),
    DisplaySecondPage(1),
    DisplayToast(2),
    DisplayOther(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ClickDisplayType.Companion
        public final KSerializer<ClickDisplayType> serializer() {
            return new KSerializer<ClickDisplayType>() { // from class: X.1Ig1
                public final /* synthetic */ C2393451Ig0 LIZ = new C2393451Ig0();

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

    ClickDisplayType(int i) {
        this.value = i;
    }
}
