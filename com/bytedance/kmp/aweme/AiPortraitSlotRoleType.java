package com.bytedance.kmp.aweme;

import X.C2392161Idv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392161Idv.class)
/* loaded from: classes49.dex */
public enum AiPortraitSlotRoleType {
    AiPortraitSlotRoleTypeInitiator(1),
    AiPortraitSlotRoleTypeAttendee(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AiPortraitSlotRoleType.Companion
        public final KSerializer<AiPortraitSlotRoleType> serializer() {
            return new KSerializer<AiPortraitSlotRoleType>() { // from class: X.1Idv
                public final /* synthetic */ C2392151Idu LIZ = new C2392151Idu();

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

    AiPortraitSlotRoleType(int i) {
        this.value = i;
    }
}
