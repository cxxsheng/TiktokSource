package com.bytedance.kmp.aweme;

import X.C2391661Id7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391661Id7.class)
/* loaded from: classes49.dex */
public enum RelationDynamicLabelType {
    Label_Following(0),
    Label_Forward(1),
    LABEL_DIGG_LIST(2),
    LABEL_FORWARD_WITH_AVATAR(3),
    LABEL_COMMENT_WITH_AVATAR(4),
    LABEL_RECOMMEND_FOLLOW(5),
    LABEL_SUGGESTED_ACCOUNT(6),
    LABEL_FOLLOWED_BY_SINGLE(7),
    LABEL_FOLLOWED_BY_MULTI(8),
    LABEL_YOUR_CONTACT(9),
    LABEL_FROM_YOUR_CONTACTS(10),
    LABEL_PEOPLE_MAY_KNOW(11),
    LABEL_YOUR_CONNECTIONS(12),
    LABEL_CONNECTED_TO_YOU(13),
    LABEL_SUGGESTED_FOU_YOU(14),
    LABEL_FOLLOWED_BY_WITH_AVATAR(15),
    LABEL_COMMON_FROM_DISTRICT(16),
    LABEL_ANCHOR_FROM_HOTSPOT(17),
    LABEL_TT_FOLLOWING(18),
    LABEL_TT_RECENTLY_FOLLOWED(19),
    LABEL_TT_YOUR_FRIEND(20),
    LABEL_POI_NEARBY(21),
    LABEL_DIGG_LIST_WITH_AVATAR(22),
    LABEL_TT_FOLLOWS_YOU(23),
    LABEL_TT_TWITTER_CONNECTION(24),
    LABEL_FIRST_SUBMISSION(25),
    LABEL_NEARBY_CIRCLE(26),
    LABEL_NEARBY_CHOSEN(27),
    LABEL_RED_PACKET(28),
    LABEL_POI_COLLECTED(29),
    LABEL_HOMETOWN(30),
    LABEL_SCHOOL(31),
    LABEL_CELEBRITIES(32),
    LABEL_MARK_FRIEND(33),
    LABEL_FAMILIAR_FEED_DIGG_DETAIL(34),
    LABEL_FAMILIAR_FEED_DIGG_AGGREGATION(35),
    LABEL_FAMILIAR_FEED_COMMENT_DETAIL(36),
    LABEL_FAMILIAR_FEED_COMMENT_AGGREGATION(37),
    LABEL_FAMILIAR_FEED_COMMENT_DETAIL_NOT_EXPOSE(38),
    LABEL_NEARBY_FEED_EXPOSURE(39),
    LABEL_POI_FRIEND(40),
    LABEL_URGED_ITEM(41),
    LABEL_PRODUCT_TAG(43),
    LABEL_PRODUCT_TAG_OFTEN(44),
    LABEL_NEARBY_FRIEND(45),
    LABEL_YOU_SEE(46),
    LABEL_YOU_COMMENT(47),
    LABEL_YOU_DIGG(48),
    LABEL_NEARBY_ROOM(49),
    LABEL_COLLECT_MIX_ITEMS(50),
    LABEL_COLLECT_ITEM(51),
    LABEL_FOLLOW_GUIDE(54),
    LABEL_FRIEND_WATCH_DIGG(70),
    LABEL_FRIEND_WATCH_MENTION(71),
    LABEL_FRIEND_WATCH_MSG(72),
    LABEL_FOLLOW_UNREAD_ENTRANCE(73),
    LABEL_RECOMMEND_TO_FRIEND(75),
    LABEL_GOV_CERTIFICATION(78),
    LABEL_MEDIA_CERTIFICATION(79),
    LABEL_FROM_COVID(81),
    LABEL_COLLECTED_NOT_WATCH_FINISH(82),
    LABEL_FROM_PAGE_RECENT_UPDATE(89),
    LABEL_HAS_NOT_USED_ORDER(90),
    LABEL_LIFE_BIZ(91),
    LABEL_FAMILIAR_AGGREGATE_DIGG(95),
    LABEL_FAMILIAR_AGGREGATE_COMMENT(96),
    LABEL_FAMILIAR_COMMENT_DETAIL(97),
    LABLE_FRIEND_VISIBLE(98),
    LABEL_FAMILIAR_AGGREGATE_VIEW(104),
    LABEL_FOR_COMMON(100000);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RelationDynamicLabelType.Companion
        public final KSerializer<RelationDynamicLabelType> serializer() {
            return new KSerializer<RelationDynamicLabelType>() { // from class: X.1Id7
                public final /* synthetic */ C2391651Id6 LIZ = new C2391651Id6();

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

    RelationDynamicLabelType(int i) {
        this.value = i;
    }
}
