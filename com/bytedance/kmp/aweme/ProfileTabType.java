package com.bytedance.kmp.aweme;

import X.C2393161IfX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393161IfX.class)
/* loaded from: classes49.dex */
public enum ProfileTabType {
    POST(0),
    DONGTAI(1),
    FAVORITE(2),
    MUSIC(3),
    EFFECT(4),
    COMMERCE_ENTERPRISE_TAB(5),
    BRAND_TAB(7),
    RECOMMEND_USER(8),
    AGGREGATION_TAB(9),
    PRIVATE(10),
    FORWARD_TAB(11),
    VS_PROGRAM_TAB(14),
    VS_ORIGINAL_MUSIC(15),
    COLLECTION_TAB(16),
    SERIES_TAB(17),
    TEMPLATE_TAB(19),
    TEMPLATE(20),
    LIFE_COMMERCE_TAB(21),
    LIFE_COMMERCE_AWMAY_TAB(22),
    MIX_TAB(23),
    MOMENT_TAB(24),
    COLLECTS_TAB(25),
    SHOP_PRODUCT_TAB(26),
    HOSPITAL_TAB(27),
    MENTIONED_TAB(28),
    SERVICE_TAB(29),
    LVIDEO_TAB(30),
    MEDIA_COMMENT_TAB(31),
    LIVE_TAB(32),
    RECOMMEND_FEED_TAB(33),
    RECOMMEND_FEED_TAB_PH1(34),
    RECOMMEND_FEED_TAB_PH2(35),
    HOTSOON_XIAOCAN_COURSE_TAB(36),
    ENTERTAINMENT_TAB(37),
    Story_Tab(38),
    ENTERTAINMENT_SHOW_TAB(39),
    GAME_BUSINESS_TAB(40),
    SERIES_TAB_LYNX(41),
    SUBSCRIBE_MEMBER_TAB(42);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ProfileTabType.Companion
        public final KSerializer<ProfileTabType> serializer() {
            return new KSerializer<ProfileTabType>() { // from class: X.1IfX
                public final /* synthetic */ C2393151IfW LIZ = new C2393151IfW();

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

    ProfileTabType(int i) {
        this.value = i;
    }
}
