package com.bytedance.kmp.aweme;

import X.C2392381IeH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392381IeH.class)
/* loaded from: classes49.dex */
public enum AiPortraitTaskStatusEnum {
    AiPortraitRunning(1),
    AiPortraitFinished(2),
    AiPortraitFailed(3),
    AiPortraitGeneratedButNotReviewed(4),
    AiPortraitInitiated(6),
    AiPortraitExpired(7),
    AiPortraitDeleted(9);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AiPortraitTaskStatusEnum.Companion
        public final KSerializer<AiPortraitTaskStatusEnum> serializer() {
            return new KSerializer<AiPortraitTaskStatusEnum>() { // from class: X.1IeH
                public final /* synthetic */ C2392371IeG LIZ = new C2392371IeG();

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

    AiPortraitTaskStatusEnum(int i) {
        this.value = i;
    }
}
