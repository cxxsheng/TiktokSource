package com.bytedance.kmp.aweme;

import X.C2391261IcT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391261IcT.class)
/* loaded from: classes49.dex */
public enum StarAtlasReviewStatus {
    IN_REVIEWING(1),
    REVIEW_REJECTED(2),
    REVIEW_PASSED(3),
    ADVERTISER_REJECTED(4),
    PUBLISH_SUCCESS(5),
    PUBLISH_READY(6),
    PUBLISH_SCHEDULE(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.StarAtlasReviewStatus.Companion
        public final KSerializer<StarAtlasReviewStatus> serializer() {
            return new KSerializer<StarAtlasReviewStatus>() { // from class: X.1IcT
                public final /* synthetic */ C2391251IcS LIZ = new C2391251IcS();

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

    StarAtlasReviewStatus(int i) {
        this.value = i;
    }
}
