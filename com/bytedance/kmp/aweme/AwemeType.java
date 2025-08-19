package com.bytedance.kmp.aweme;

import X.C2390261Iar;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390261Iar.class)
/* loaded from: classes49.dex */
public enum AwemeType {
    GENERAL(0),
    GDAD(1),
    IMAGE(2),
    VIDEO(4),
    STORY(11),
    VR(12),
    FORWARD(13),
    LIFE_VIDEO_STORY(14),
    LIFE_IMAGE_STORY(15),
    STORY_LIVE(22),
    STORY_PIC(23),
    NON_NATIVE_AD(29),
    NATIVE_AD(30),
    NATIVE_AD_FROM_DSP(31),
    SOFT_MARKET_AD(32),
    AWEME_MATERIAL_AD(33),
    NON_NATIVE_ADX(34),
    DUET_VIDEO(51),
    REACT_VIDEO(52),
    MV(53),
    INTERACTION_STICKERS(54),
    STICK_POINT_VIDEO(55),
    STATUS(56),
    ZAO(57),
    STITCH(58),
    LIVE_REPLAY(59),
    GREEN_SCREEN(60),
    IMAGE_VIDEO(61),
    MOMENT(62),
    LIVE_RECORD(63),
    BACK_RECORD(64),
    ADMIN_PROXY_POST(65),
    RECOMMEND_TMPL_MV(66),
    MUSIC_RECOMMEND_TMPL_MV(67),
    IMAGE_PUBLISH(68),
    CAMERA_RECOGNITION(69),
    TOPIC_SHOOT(70),
    ROOM(101),
    USER_VERIFY_ID_CARD(102),
    COMMERCE_LICENSE(103),
    HOT_SEARCH_CARD(104),
    VARIETY(105),
    HOT_SEARCH_DISCUSS(106),
    XIGUA(107),
    SURVEY(108),
    CANVAS(109),
    KARAOKE(110),
    FEED_DIVERSITY(111),
    SHOP_CARD(112),
    GROOT_GUIDE(113),
    HOT_SEARCH_ARTICLE_DETAIL(114),
    COMMENTARY_REPLAY(115),
    FEED_EVENT_CARD(116),
    MUSIC_CARD(117),
    AUDIO(118),
    SMART_MOVIE(119),
    LIFE_NEARBY_RANK_CARD(120),
    NEARBY_LIFE_CARD(BuildConfig.VERSION_CODE),
    CLOSE_FRIEND(122),
    POI_MALL_CARD(123),
    HOT_SEARCH_MICRO_TOUTIAO(124),
    UG_ACTIVITY_CARD(125),
    WANNA_SEARCH_CARD(126),
    COPYRIGHT_LONG_VIDEO_ALBUM(NitaOptAB.OPEN_ALL),
    COPYRIGHT_LONG_VIDEO_EPISODE(128),
    FEED_INTEREST_SELECT(129),
    FEED_SHOP_CARD(130),
    LIFE_PRODUCT_CARD(131),
    Ecom_Goods_Video(132),
    VIDEO_COMMENT(133),
    IMAGE_COMMENT(134),
    VR_VIDEO(135),
    COMMENT_UPLOAD_VIDEO(136),
    LIFE_PRODUCT_CARD_LYNX(140),
    EFFECT_VIDEO(141),
    EFFECT_DYNAMIC_VIDEO(142),
    QUESTION_VIDEO(143),
    PRODUCT_PROMOTION_WITH_MUSIC(144),
    FEED_CARD_TEMPLATE(145),
    PROD_CARD(146),
    FEED_ITEM_QUESTION(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO),
    YUMME_MIX(148),
    IMAGE_RELATED_CARD(150),
    SLIDES(151),
    COPYRIGHT_LONG_VIDEO_EPISODE_SHORT(152),
    CHAN_FEED_LIVE_REPLAY(153),
    CHAN_FEED_LIVE_APPOINTMENT(154),
    MUSIC_CARD_V2(155),
    INNER_SEARCH_FEED_GOODS(156),
    INNER_VIDEO_FEED_GOODS(157),
    AWEME_TYPE_MEDIUM_BANNER(161),
    AWEME_TYPE_AVATAR_LIVE(162),
    SINGLE_IMAGE(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AwemeType.Companion
        public final KSerializer<AwemeType> serializer() {
            return new KSerializer<AwemeType>() { // from class: X.1Iar
                public final /* synthetic */ C2390251Iaq LIZ = new C2390251Iaq();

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

    AwemeType(int i) {
        this.value = i;
    }
}
