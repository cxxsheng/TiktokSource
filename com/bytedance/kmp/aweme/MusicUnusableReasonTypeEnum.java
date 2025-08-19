package com.bytedance.kmp.aweme;

import X.C2389321IYl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389321IYl.class)
/* loaded from: classes49.dex */
public enum MusicUnusableReasonTypeEnum {
    USABLE(0),
    COPYRIGHT(1),
    OTHER_REASON(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MusicUnusableReasonTypeEnum.Companion
        public final KSerializer<MusicUnusableReasonTypeEnum> serializer() {
            return new KSerializer<MusicUnusableReasonTypeEnum>() { // from class: X.1IYl
                public final /* synthetic */ C2389311IYk LIZ = new C2389311IYk();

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

    MusicUnusableReasonTypeEnum(int i) {
        this.value = i;
    }
}
