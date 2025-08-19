package com.bytedance.kmp.aweme;

import X.C2393801IgZ;
import com.byted.mgl.merge.local.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393801IgZ.class)
/* loaded from: classes49.dex */
public enum AnchorBusinessType {
    ANCHOR_UNKNOWN(-1),
    WIKIPEDIA(0),
    WIKIHOW(1),
    ANCHOR_POI(2),
    ANCHOR_SHOP(3),
    ANCHOR_MICRO_APP(4),
    ANCHOR_ARTICLE(5),
    ANCHOR_SHOP_LINK(6),
    ANCHOR_SHOP_SEEDING(7),
    ANCHOR_YELP(8),
    ANCHOR_TRIPADVISOR(9),
    ANCHOR_GAME(10),
    ANCHOR_MEDIUM(11),
    ANCHOR_UG(12),
    ANCHOR_COUPON(13),
    ANCHOR_MICRO_GAME(14),
    ANCHOR_OPEN_PLATFORM(15),
    ANCHOR_MIXED_VIDEO(16),
    ANCHOR_BRAND_PEDIA(17),
    ANCHOR_MOVIE(18),
    ANCHOR_DONATION(19),
    ANCHOR_RECRUIT_AD(20),
    ANCHOR_STAR_RANKING(21),
    ANCHOR_STAR_CHALLENGE(22),
    ANCHOR_RESSO(23),
    ANCHOR_OVERSEA_GAME(24),
    ANCHOR_MOMENTS(25),
    ANCHOR_TT_VIAMAKER(26),
    ANCHOR_RESSO_EXCLUSIVE(27),
    ANCHOR_TT_EFFECT(28),
    ANCHOR_TT_TEMPLATE(29),
    ANCHOR_TT_GREEN_SCREEN(30),
    ANCHOR_TT_PICTURE(31),
    ANCHOR_TT_NEWS(32),
    ANCHOR_TT_SHOP(33),
    ANCHOR_TT_WIKI_ON_EDIT(34),
    ANCHOR_TT_COMPLEX_SHOP(35),
    ANCHOR_CAR(1000),
    ANCHOR_INTERNET_SERVICE(1001),
    ANCHOR_STICKER(1002),
    ANCHOR_MV(1003),
    ANCHOR_MARKET(10000),
    ANCHOR_PICTURE(10001),
    ANCHOR_MKT_WEBCAST(BuildConfig.VERSION_CODE),
    ANCHOR_CREATOR_MEETING(10003),
    ANCHOR_XIGUA(10004),
    ANCHOR_NOVEL(10005),
    ANCHOR_PHOTOGRAPHY(10006),
    ANCHOR_BEAUTY_SALONS(10007),
    ANCHOR_HOUSE_DECORATION(10008),
    ANCHOR_INSURANCE(10009),
    ANCHOR_EDUCATION(10010),
    ANCHOR_STAR_ATLAS_INSURANCE(10011),
    ANCHOR_STAR_ATLAS_EDUCATION(10012),
    ANCHOR_STAR_ATLAS_HOUSE_DECORATION(10013),
    ANCHOR_PHONE(10014),
    ANCHOR_TOURISM(10015),
    ANCHOR_INVESTMENT(10016),
    ANCHOR_ECAR(10017),
    ANCHOR_EGAME(10018),
    ANCHOR_ENTERPRISE_SERVICE(10024),
    ANCHOR_CONSULT(10025),
    SAIYAN_LEADS_SHOP(10028),
    ANCHOR_VS_ACTIVITY(11001),
    ANCHOR_WELFARE_PLATFORM(11002),
    ANCHOR_LIFE_MOVIE(13003),
    ANCHOR_GROUPON(13010),
    ANCHOR_POI_LIST(13012),
    ANCHOR_SHOP_NEW(14001),
    ANCHOR_SHOP_NEW_SHOP_SIMILAR(14002),
    ANCHOR_SHOP_NEW_WINDOW_SIMILAR(14003),
    ANCHOR_LITE_NOVEL(20001),
    ANCHOR_TEST(19999);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorBusinessType.Companion
        public final KSerializer<AnchorBusinessType> serializer() {
            return new KSerializer<AnchorBusinessType>() { // from class: X.1IgZ
                public final /* synthetic */ C2393791IgY LIZ = new C2393791IgY();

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

    AnchorBusinessType(int i) {
        this.value = i;
    }
}
