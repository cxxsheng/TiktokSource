package com.bytedance.kmp.aweme;

import X.C2389941IaL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389941IaL.class)
/* loaded from: classes49.dex */
public enum RecommendEntranceType {
    RecommendEntranceType_DefaultEntrance(1),
    RecommendEntranceType_ContentEntrance(2),
    RecommendEntranceType_ActorEntrance(4),
    RecommendEntranceType_AuthorEntrance(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RecommendEntranceType.Companion
        public final KSerializer<RecommendEntranceType> serializer() {
            return new KSerializer<RecommendEntranceType>() { // from class: X.1IaL
                public final /* synthetic */ C2389931IaK LIZ = new C2389931IaK();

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

    RecommendEntranceType(int i) {
        this.value = i;
    }
}
