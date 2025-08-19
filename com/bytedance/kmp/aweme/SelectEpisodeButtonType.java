package com.bytedance.kmp.aweme;

import X.C2389381IYr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389381IYr.class)
/* loaded from: classes49.dex */
public enum SelectEpisodeButtonType {
    SelectEpisodeButtonType_UNKNOWN(0),
    SelectEpisodeButtonType_LVIDEO_EPISODE(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SelectEpisodeButtonType.Companion
        public final KSerializer<SelectEpisodeButtonType> serializer() {
            return new KSerializer<SelectEpisodeButtonType>() { // from class: X.1IYr
                public final /* synthetic */ C2389371IYq LIZ = new C2389371IYq();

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

    SelectEpisodeButtonType(int i) {
        this.value = i;
    }
}
