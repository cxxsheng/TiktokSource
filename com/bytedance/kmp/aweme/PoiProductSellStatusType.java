package com.bytedance.kmp.aweme;

import X.C2394121Ih5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2394121Ih5.class)
/* loaded from: classes49.dex */
public enum PoiProductSellStatusType {
    POI_PRODUCT_SELL_STATUS_NOT_ON_SALE(1),
    POI_PRODUCT_SELL_STATUS_ON_SALE(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiProductSellStatusType.Companion
        public final KSerializer<PoiProductSellStatusType> serializer() {
            return new KSerializer<PoiProductSellStatusType>() { // from class: X.1Ih5
                public final /* synthetic */ C2394081Ih1 LIZ = new C2394081Ih1();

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

    PoiProductSellStatusType(int i) {
        this.value = i;
    }
}
