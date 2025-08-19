package com.bytedance.kmp.aweme;

import X.C2392781Iev;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392781Iev.class)
/* loaded from: classes49.dex */
public enum WaterMarkPosition {
    WaterMarkPosition_Unknown(0),
    WaterMarkPosition_TopLeft(1),
    WaterMarkPosition_TopRight(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.WaterMarkPosition.Companion
        public final KSerializer<WaterMarkPosition> serializer() {
            return new KSerializer<WaterMarkPosition>() { // from class: X.1Iev
                public final /* synthetic */ C2392771Ieu LIZ = new C2392771Ieu();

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

    WaterMarkPosition(int i) {
        this.value = i;
    }
}
