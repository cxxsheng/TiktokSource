package com.bytedance.kmp.aweme;

import X.C2391501Icr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391501Icr.class)
/* loaded from: classes49.dex */
public enum VideoAbstractPositionEnum {
    VideoAbstractPositionBottomType(1),
    VideoAbstractPositionTitleType(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VideoAbstractPositionEnum.Companion
        public final KSerializer<VideoAbstractPositionEnum> serializer() {
            return new KSerializer<VideoAbstractPositionEnum>() { // from class: X.1Icr
                public final /* synthetic */ C2391491Icq LIZ = new C2391491Icq();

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

    VideoAbstractPositionEnum(int i) {
        this.value = i;
    }
}
