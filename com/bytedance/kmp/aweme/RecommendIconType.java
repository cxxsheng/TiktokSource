package com.bytedance.kmp.aweme;

import X.C2390161Iah;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390161Iah.class)
/* loaded from: classes49.dex */
public enum RecommendIconType {
    RecommendIconDefault(0),
    RecommendIconFriend(1),
    RecommendIconStoryBlock(2),
    RecommendIconNotSeeBlock(3),
    RecommendIconFans(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RecommendIconType.Companion
        public final KSerializer<RecommendIconType> serializer() {
            return new KSerializer<RecommendIconType>() { // from class: X.1Iah
                public final /* synthetic */ C2390151Iag LIZ = new C2390151Iag();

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

    RecommendIconType(int i) {
        this.value = i;
    }
}
