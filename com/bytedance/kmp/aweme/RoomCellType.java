package com.bytedance.kmp.aweme;

import X.C2392961IfD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392961IfD.class)
/* loaded from: classes49.dex */
public enum RoomCellType {
    ROOM_CELL_FIRST(0),
    ROOM_CELL_SECOND(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RoomCellType.Companion
        public final KSerializer<RoomCellType> serializer() {
            return new KSerializer<RoomCellType>() { // from class: X.1IfD
                public final /* synthetic */ C2392951IfC LIZ = new C2392951IfC();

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

    RoomCellType(int i) {
        this.value = i;
    }
}
