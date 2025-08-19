package com.bytedance.kmp.aweme;

import X.C2392641Ieh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392641Ieh.class)
/* loaded from: classes49.dex */
public enum DiscountTemplate {
    DiscountNum(1),
    Save(2),
    Less(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.DiscountTemplate.Companion
        public final KSerializer<DiscountTemplate> serializer() {
            return new KSerializer<DiscountTemplate>() { // from class: X.1Ieh
                public final /* synthetic */ C2392631Ieg LIZ = new C2392631Ieg();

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

    DiscountTemplate(int i) {
        this.value = i;
    }
}
