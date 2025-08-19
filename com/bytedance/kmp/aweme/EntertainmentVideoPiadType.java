package com.bytedance.kmp.aweme;

import X.C2391781IdJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391781IdJ.class)
/* loaded from: classes49.dex */
public enum EntertainmentVideoPiadType {
    EntertainmentVideoPiadType_Default(0),
    EntertainmentVideoPiadType_IAP(1),
    EntertainmentVideoPiadType_IAA(2),
    EntertainmentVideoPiadType_VIP(3),
    EntertainmentVideoPiadType_Preaccess(4),
    EntertainmentVideoPiadType_TransFree(5),
    EntertainmentVideoPiadType_NewIAA(6),
    EntertainmentVideoPiadType_IAP_NewIAA(7),
    EntertainmentVideoPiadType_IAP_VIP(8),
    EntertainmentVideoPiadType_IAP_NewIAA_VIP(9);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentVideoPiadType.Companion
        public final KSerializer<EntertainmentVideoPiadType> serializer() {
            return new KSerializer<EntertainmentVideoPiadType>() { // from class: X.1IdJ
                public final /* synthetic */ C2391771IdI LIZ = new C2391771IdI();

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

    EntertainmentVideoPiadType(int i) {
        this.value = i;
    }
}
