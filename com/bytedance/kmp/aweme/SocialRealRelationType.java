package com.bytedance.kmp.aweme;

import X.C2390421Ib7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390421Ib7.class)
/* loaded from: classes49.dex */
public enum SocialRealRelationType {
    SocialRealRelationType_NONE(-1),
    SocialRealRelationType_UNKNOWN(0),
    SocialRealRelationType_LOW(1),
    SocialRealRelationType_HIGH(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SocialRealRelationType.Companion
        public final KSerializer<SocialRealRelationType> serializer() {
            return new KSerializer<SocialRealRelationType>() { // from class: X.1Ib7
                public final /* synthetic */ C2390411Ib6 LIZ = new C2390411Ib6();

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

    SocialRealRelationType(int i) {
        this.value = i;
    }
}
