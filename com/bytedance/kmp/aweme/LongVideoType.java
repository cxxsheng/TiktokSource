package com.bytedance.kmp.aweme;

import X.C2391181IcL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391181IcL.class)
/* loaded from: classes49.dex */
public enum LongVideoType {
    UNKNOWN_LONG_VIDEO(0),
    MUSIC_LONG_VIDEO(1),
    RECORD_LONG_VIDEO(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LongVideoType.Companion
        public final KSerializer<LongVideoType> serializer() {
            return new KSerializer<LongVideoType>() { // from class: X.1IcL
                public final /* synthetic */ C2391171IcK LIZ = new C2391171IcK();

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

    LongVideoType(int i) {
        this.value = i;
    }
}
