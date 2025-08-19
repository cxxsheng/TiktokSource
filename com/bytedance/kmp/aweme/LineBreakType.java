package com.bytedance.kmp.aweme;

import X.C2390341Iaz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390341Iaz.class)
/* loaded from: classes49.dex */
public enum LineBreakType {
    TruncatingTail(0),
    TruncatingMiddle(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LineBreakType.Companion
        public final KSerializer<LineBreakType> serializer() {
            return new KSerializer<LineBreakType>() { // from class: X.1Iaz
                public final /* synthetic */ C2390331Iay LIZ = new C2390331Iay();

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

    LineBreakType(int i) {
        this.value = i;
    }
}
