package com.bytedance.kmp.aweme;

import X.C2391201IcN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391201IcN.class)
/* loaded from: classes49.dex */
public enum PlatformType {
    OTHER(0),
    FACEBOOK(1),
    TWITTER(2),
    YOUTUBE(3),
    QZONE(4),
    WECHAT(5),
    SINA(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PlatformType.Companion
        public final KSerializer<PlatformType> serializer() {
            return new KSerializer<PlatformType>() { // from class: X.1IcN
                public final /* synthetic */ C2391191IcM LIZ = new C2391191IcM();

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

    PlatformType(int i) {
        this.value = i;
    }
}
