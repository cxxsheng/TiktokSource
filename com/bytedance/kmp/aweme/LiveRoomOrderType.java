package com.bytedance.kmp.aweme;

import X.C2390961Ibz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390961Ibz.class)
/* loaded from: classes49.dex */
public enum LiveRoomOrderType {
    RoomDescTimeOrder(1),
    RoomIntimacyOrder(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LiveRoomOrderType.Companion
        public final KSerializer<LiveRoomOrderType> serializer() {
            return new KSerializer<LiveRoomOrderType>() { // from class: X.1Ibz
                public final /* synthetic */ C2390951Iby LIZ = new C2390951Iby();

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

    LiveRoomOrderType(int i) {
        this.value = i;
    }
}
