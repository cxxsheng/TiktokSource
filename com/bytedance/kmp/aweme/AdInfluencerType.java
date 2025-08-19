package com.bytedance.kmp.aweme;

import X.C2390441Ib9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390441Ib9.class)
/* loaded from: classes49.dex */
public enum AdInfluencerType {
    AD_INFLUENCER_NONE(0),
    AD_INFLUENCER_AUTH(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdInfluencerType.Companion
        public final KSerializer<AdInfluencerType> serializer() {
            return new KSerializer<AdInfluencerType>() { // from class: X.1Ib9
                public final /* synthetic */ C2390431Ib8 LIZ = new C2390431Ib8();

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

    AdInfluencerType(int i) {
        this.value = i;
    }
}
