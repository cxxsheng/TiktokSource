package com.bytedance.kmp.aweme;

import X.C2393041IfL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393041IfL.class)
/* loaded from: classes49.dex */
public enum ChannelExclusiveEnum {
    NOT_AVAILABLE(0),
    SHORT_VIDEO(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ChannelExclusiveEnum.Companion
        public final KSerializer<ChannelExclusiveEnum> serializer() {
            return new KSerializer<ChannelExclusiveEnum>() { // from class: X.1IfL
                public final /* synthetic */ C2393031IfK LIZ = new C2393031IfK();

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

    ChannelExclusiveEnum(int i) {
        this.value = i;
    }
}
