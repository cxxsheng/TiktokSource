package com.bytedance.kmp.aweme;

import X.C2389921IaJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389921IaJ.class)
/* loaded from: classes49.dex */
public enum PoiServiceIconType {
    PoiServiceIconType_Queue(10),
    PoiServiceIconType_Book(20),
    PoiServiceIconType_Menu(30),
    PoiServiceIconType_Groupon(40),
    PoiServiceIconType_Reserve(50),
    PoiServiceIconType_Delivery(60);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiServiceIconType.Companion
        public final KSerializer<PoiServiceIconType> serializer() {
            return new KSerializer<PoiServiceIconType>() { // from class: X.1IaJ
                public final /* synthetic */ C2389911IaI LIZ = new C2389911IaI();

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

    PoiServiceIconType(int i) {
        this.value = i;
    }
}
