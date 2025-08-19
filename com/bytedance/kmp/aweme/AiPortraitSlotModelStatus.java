package com.bytedance.kmp.aweme;

import X.C2391941IdZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391941IdZ.class)
/* loaded from: classes49.dex */
public enum AiPortraitSlotModelStatus {
    AiPortraitSlotModelStatusNormal(0),
    AiPortraitSlotModelStatusDeleted(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AiPortraitSlotModelStatus.Companion
        public final KSerializer<AiPortraitSlotModelStatus> serializer() {
            return new KSerializer<AiPortraitSlotModelStatus>() { // from class: X.1IdZ
                public final /* synthetic */ C2391931IdY LIZ = new C2391931IdY();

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

    AiPortraitSlotModelStatus(int i) {
        this.value = i;
    }
}
