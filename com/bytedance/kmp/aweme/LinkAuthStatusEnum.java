package com.bytedance.kmp.aweme;

import X.C2390541IbJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390541IbJ.class)
/* loaded from: classes49.dex */
public enum LinkAuthStatusEnum {
    AVAILABLE(1),
    AUTHORIZED(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LinkAuthStatusEnum.Companion
        public final KSerializer<LinkAuthStatusEnum> serializer() {
            return new KSerializer<LinkAuthStatusEnum>() { // from class: X.1IbJ
                public final /* synthetic */ C2390531IbI LIZ = new C2390531IbI();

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

    LinkAuthStatusEnum(int i) {
        this.value = i;
    }
}
