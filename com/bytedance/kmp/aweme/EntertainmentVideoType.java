package com.bytedance.kmp.aweme;

import X.C2392001Idf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392001Idf.class)
/* loaded from: classes49.dex */
public enum EntertainmentVideoType {
    EntertainmentVideoType_SeriesAweme(1),
    EntertainmentVideoType_MixAweme(2),
    EntertainmentVideoType_SingleVideo(3),
    EntertainmentVideoType_LongVideo(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentVideoType.Companion
        public final KSerializer<EntertainmentVideoType> serializer() {
            return new KSerializer<EntertainmentVideoType>() { // from class: X.1Idf
                public final /* synthetic */ C2391991Ide LIZ = new C2391991Ide();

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

    EntertainmentVideoType(int i) {
        this.value = i;
    }
}
