package com.bytedance.kmp.aweme;

import X.C2391081IcB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391081IcB.class)
/* loaded from: classes49.dex */
public enum AdSource {
    USER_PUBLISH(1),
    ADVERTISER_PUBLISH(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdSource.Companion
        public final KSerializer<AdSource> serializer() {
            return new KSerializer<AdSource>() { // from class: X.1IcB
                public final /* synthetic */ C2391071IcA LIZ = new C2391071IcA();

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

    AdSource(int i) {
        this.value = i;
    }
}
