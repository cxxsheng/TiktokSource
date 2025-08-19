package com.bytedance.kmp.aweme;

import X.C2390781Ibh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390781Ibh.class)
/* loaded from: classes49.dex */
public enum PgcMusicType {
    PgcMusicType_Full(1),
    PgcMusicType_Clip(2),
    PgcMusicType_Unknown(3),
    PgcMusicType_AccompanimentFull(4),
    PgcMusicType_AccompanimentClip(5),
    PgcMusicType_OtherFull(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PgcMusicType.Companion
        public final KSerializer<PgcMusicType> serializer() {
            return new KSerializer<PgcMusicType>() { // from class: X.1Ibh
                public final /* synthetic */ C2390771Ibg LIZ = new C2390771Ibg();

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

    PgcMusicType(int i) {
        this.value = i;
    }
}
