package com.bytedance.kmp.aweme;

import X.C2390721Ibb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390721Ibb.class)
/* loaded from: classes49.dex */
public enum EntertainmentItemLabelPosition {
    EntertainmentItemLabelPosition_LeftTop(1),
    EntertainmentItemLabelPosition_LeftBottom(2),
    EntertainmentItemLabelPosition_RightTop(3),
    EntertainmentItemLabelPosition_RightBottom(4),
    EntertainmentItemLabelPosition_Center(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentItemLabelPosition.Companion
        public final KSerializer<EntertainmentItemLabelPosition> serializer() {
            return new KSerializer<EntertainmentItemLabelPosition>() { // from class: X.1Ibb
                public final /* synthetic */ C2390711Iba LIZ = new C2390711Iba();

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

    EntertainmentItemLabelPosition(int i) {
        this.value = i;
    }
}
