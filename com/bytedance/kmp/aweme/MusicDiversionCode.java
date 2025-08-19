package com.bytedance.kmp.aweme;

import X.C2392901If7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392901If7.class)
/* loaded from: classes49.dex */
public enum MusicDiversionCode {
    NotDiversion(0),
    ToLuna(1),
    LunaMV(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MusicDiversionCode.Companion
        public final KSerializer<MusicDiversionCode> serializer() {
            return new KSerializer<MusicDiversionCode>() { // from class: X.1If7
                public final /* synthetic */ C2392891If6 LIZ = new C2392891If6();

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

    MusicDiversionCode(int i) {
        this.value = i;
    }
}
