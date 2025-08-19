package com.bytedance.kmp.aweme;

import X.C2393741IgT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393741IgT.class)
/* loaded from: classes49.dex */
public enum PoiProductScenicTicketStructTicketPick {
    Need(1),
    NoNeed(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiProductScenicTicketStructTicketPick.Companion
        public final KSerializer<PoiProductScenicTicketStructTicketPick> serializer() {
            return new KSerializer<PoiProductScenicTicketStructTicketPick>() { // from class: X.1IgT
                public final /* synthetic */ C2393731IgS LIZ = new C2393731IgS();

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

    PoiProductScenicTicketStructTicketPick(int i) {
        this.value = i;
    }
}
