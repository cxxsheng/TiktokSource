package com.bytedance.kmp.aweme;

import X.C2393361Ifr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393361Ifr.class)
/* loaded from: classes49.dex */
public enum PoiPlatformSource {
    POI_PLATFORM_UNKNOWN(0),
    POI_PLATFORM_DCD_CAR(1),
    POI_PLATFORM_FF_HOUSE(2),
    POI_PLATFORM_DDL_TOURISM(3),
    POI_PLATFORM_MWEE_DISH(4),
    POI_PLATFORM_MP_CLAIMER(5),
    POI_PLATFORM_APP_CLAIMER(6),
    POI_PLATFORM_YZG_TOURISM(7),
    POI_PLATFORM_KRY_CATERING(8),
    POI_PLATFORM_KB_CATERING(9),
    POI_PLATFORM_HQ_TOURISM(10),
    POI_PLATFORM_LVMAMA_TOUR_TICKET(11),
    POI_PLATFORM_TONGCHENG_TOUR_TICKET(12),
    POI_PLATFORM_SHOP_DEPOSITE(13),
    POI_PLATFORM_XIECHENG(14),
    POI_PLATFORM_MWEE_V2(15),
    POI_PLATFORM_COMMERCE_STORE(16),
    POI_PLATFORM_MEITUAN(17),
    POI_PLATFORM_DIDATRAVEL(18),
    POI_PLATFORM_ELEME(19),
    POI_PLATFORM_ENTERPRISE(20),
    POI_PLATFORM_CNBOOKING(21),
    POI_PLATFORM_DUOGUAN(22),
    POI_PLATFORM_ZHOUMO_HOTEL(23),
    POI_PLATFORM_YHOUSE(24),
    POI_PLATFORM_BIAO_DIAN_YUN(25),
    POI_PLATFORM_ZAI_HUI(26),
    POI_PLATFORM_XIANG_KU(27),
    POI_PLATFORM_XIA_LV(28),
    POI_PLATFORM_TEST(100);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiPlatformSource.Companion
        public final KSerializer<PoiPlatformSource> serializer() {
            return new KSerializer<PoiPlatformSource>() { // from class: X.1Ifr
                public final /* synthetic */ C2393351Ifq LIZ = new C2393351Ifq();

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

    PoiPlatformSource(int i) {
        this.value = i;
    }
}
