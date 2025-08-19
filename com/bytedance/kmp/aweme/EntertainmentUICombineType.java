package com.bytedance.kmp.aweme;

import X.C2391581Icz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391581Icz.class)
/* loaded from: classes49.dex */
public enum EntertainmentUICombineType {
    EntertainmentUICombineType_DefaultMode(0),
    EntertainmentUICombineType_StandByMode(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentUICombineType.Companion
        public final KSerializer<EntertainmentUICombineType> serializer() {
            return new KSerializer<EntertainmentUICombineType>() { // from class: X.1Icz
                public final /* synthetic */ C2391571Icy LIZ = new C2391571Icy();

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

    EntertainmentUICombineType(int i) {
        this.value = i;
    }
}
