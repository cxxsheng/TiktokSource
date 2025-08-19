package com.bytedance.kmp.aweme;

import X.C2389481IZb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389481IZb.class)
/* loaded from: classes49.dex */
public enum SeriesLimitFreeType {
    SeriesLimitFreeType_Unknown(0),
    SeriesLimitFreeType_FeedAndContinuePlay(1),
    SeriesLimitFreeType_AllSceneFree(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SeriesLimitFreeType.Companion
        public final KSerializer<SeriesLimitFreeType> serializer() {
            return new KSerializer<SeriesLimitFreeType>() { // from class: X.1IZb
                public final /* synthetic */ C2389471IZa LIZ = new C2389471IZa();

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

    SeriesLimitFreeType(int i) {
        this.value = i;
    }
}
