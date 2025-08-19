package com.bytedance.kmp.aweme;

import X.C2390101Iab;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390101Iab.class)
/* loaded from: classes49.dex */
public enum LifeVideoImageType {
    LifeVideoIcon(1),
    LifeVideoApp(2),
    LifeVideoBanner(3),
    LifeVideoCover(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LifeVideoImageType.Companion
        public final KSerializer<LifeVideoImageType> serializer() {
            return new KSerializer<LifeVideoImageType>() { // from class: X.1Iab
                public final /* synthetic */ C2390091Iaa LIZ = new C2390091Iaa();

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

    LifeVideoImageType(int i) {
        this.value = i;
    }
}
