package com.bytedance.kmp.aweme;

import X.C2393181IfZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393181IfZ.class)
/* loaded from: classes48.dex */
public enum RoomStatus {
    PREPARE(1),
    PLAYING(2),
    PAUSE(3),
    FINISH(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RoomStatus.Companion
        public final KSerializer<RoomStatus> serializer() {
            return new KSerializer<RoomStatus>() { // from class: X.1IfZ
                public final /* synthetic */ C2393171IfY LIZ = new C2393171IfY();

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

    RoomStatus(int i) {
        this.value = i;
    }
}
