package com.bytedance.kmp.aweme;

import X.C2393261Ifh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393261Ifh.class)
/* loaded from: classes49.dex */
public enum CircleContentEnum {
    ItemContent(0),
    LiveRoomContent(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CircleContentEnum.Companion
        public final KSerializer<CircleContentEnum> serializer() {
            return new KSerializer<CircleContentEnum>() { // from class: X.1Ifh
                public final /* synthetic */ C2393251Ifg LIZ = new C2393251Ifg();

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

    CircleContentEnum(int i) {
        this.value = i;
    }
}
