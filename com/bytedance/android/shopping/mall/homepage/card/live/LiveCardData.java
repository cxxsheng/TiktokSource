package com.bytedance.android.shopping.mall.homepage.card.live;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveCardData {

    @SerializedName("accessibility_label")
    public final String accessibilityLabel;

    @SerializedName("btm_cd")
    public final String btmCD;

    @SerializedName("card_common")
    public final CommonData.CardCommon cardCommon;

    @SerializedName("card_mute")
    public final Boolean cardMute;

    @SerializedName("gold_coin_info")
    public final CommonData.CoinData coinData;

    @SerializedName("desc_icon")
    public final String descIcon;

    @SerializedName("disable_vane")
    public final Boolean disableVane;

    @SerializedName("element_style")
    public final CommonData.ElementStyle elementStyle;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final CommonData.Extra extra;

    @SerializedName("ab_value")
    public final FavoriteLiveCardABValue favoriteLiveCardABValue;

    @SerializedName("ab_values")
    public final FavoriteLiveCardABValues favoriteLiveCardABValues;

    @SerializedName("impression")
    public final CommonData.Impression impression;

    @SerializedName("is_ad")
    public final Boolean isAd;

    @SerializedName("is_instant_rec_card")
    public final String isInstantRecCard;

    @SerializedName("item_style")
    public final FavoriteItemStyle itemStyle;

    @SerializedName("live")
    public final Live live;

    @SerializedName("marketing_data")
    public final CommonData.MarketingData marketIngData;

    @SerializedName("need_animation")
    public Boolean needAnimation;

    @SerializedName("need_show_ad_tag_ui")
    public final Boolean needShowAdTagUI;

    @SerializedName("play_icon")
    public final String playIcon;

    @SerializedName("product")
    public final CommonData.Product product;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("show_just_now_ui")
    public final Boolean showJustNowUI;

    @SerializedName("store")
    public final CommonData.Store store;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("user")
    public final CommonData.User user;

    @SerializedName("wind_vane_data")
    public final CommonData.WindVaneEventData windVaneData;
    public String windVaneHaveRcInfo;

    @SerializedName("wind_vane_params")
    public final Object windVaneParams;

    public static final class Live {

        @SerializedName("arrive_time_point")
        public final String arriveTimePoint;

        @SerializedName("avatar")
        public final Avatar avatar;

        @SerializedName("cover")
        public final Cover cover;

        @SerializedName("desc_text")
        public final String descText;

        @SerializedName("feed_live_rec_reason_content")
        public final String feedLiveRecReasonContent;

        @SerializedName("feed_live_rec_reason_type")
        public final String feedLiveRecReasonType;

        @SerializedName("follow_status")
        public final Integer followStatus;

        @SerializedName("is_guess_instant")
        public final String isGuessInstant;

        @SerializedName("live_description")
        public final String liveDescription;

        @SerializedName("nick_name")
        public final String nickName;

        @SerializedName("number")
        public final Integer number;

        @SerializedName("platform_text_activity")
        public final PlatformTextActivity platformTextActivity;

        @SerializedName("product_count")
        public final Integer productCount;

        @SerializedName("relation_tags")
        public final List<String> relationTags;

        @SerializedName("room_id")
        public final String roomId;

        @SerializedName("sec_uid")
        public final String secUid;

        @SerializedName("feed_live_cover_show_product_image")
        public final Integer showProductImage;

        @SerializedName("status")
        public final Integer status;

        @SerializedName("stream_data")
        public final String streamData;

        @SerializedName("tags")
        public final List<Tag> tags;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        @SerializedName("total_number")
        public final Integer totalNumber;

        @SerializedName("uid")
        public final String uid;

        public static final class PlatformTextActivity {
        }

        public static final class Tag {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName("end_time")
            public final Integer endTime;

            @SerializedName("icon")
            public final Icon icon;

            @SerializedName("left_seconds")
            public final Integer leftSeconds;

            @SerializedName("type")
            public final Integer type;

            public final Tag copy(Integer num, String str, Icon icon, Integer num2, Integer num3) {
                return new Tag(num, str, icon, num2, num3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Tag)) {
                    return false;
                }
                Tag tag = (Tag) obj;
                return Intrinsics.areEqual(this.type, tag.type) && Intrinsics.areEqual(this.content, tag.content) && Intrinsics.areEqual(this.icon, tag.icon) && Intrinsics.areEqual(this.endTime, tag.endTime) && Intrinsics.areEqual(this.leftSeconds, tag.leftSeconds);
            }

            public int hashCode() {
                Integer num = this.type;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.content;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Icon icon = this.icon;
                int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
                Integer num2 = this.endTime;
                int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.leftSeconds;
                return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Tag(type=");
                sb.append(this.type);
                sb.append(", content=");
                sb.append(this.content);
                sb.append(", icon=");
                sb.append(this.icon);
                sb.append(", endTime=");
                sb.append(this.endTime);
                sb.append(", leftSeconds=");
                sb.append(this.leftSeconds);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            /* loaded from: classes2.dex */
            public static final class Icon {

                @SerializedName("height")
                public final Integer height;

                @SerializedName("uri")
                public final String uri;

                @SerializedName("url_list")
                public final List<String> urlList;

                @SerializedName("width")
                public final Integer width;

                public final Icon copy(String str, List<String> list, Integer num, Integer num2) {
                    return new Icon(str, list, num, num2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Icon)) {
                        return false;
                    }
                    Icon icon = (Icon) obj;
                    return Intrinsics.areEqual(this.uri, icon.uri) && Intrinsics.areEqual(this.urlList, icon.urlList) && Intrinsics.areEqual(this.width, icon.width) && Intrinsics.areEqual(this.height, icon.height);
                }

                public int hashCode() {
                    String str = this.uri;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    List<String> list = this.urlList;
                    int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                    Integer num = this.width;
                    int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                    Integer num2 = this.height;
                    return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
                }

                public String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Icon(uri=");
                    sb.append(this.uri);
                    sb.append(", urlList=");
                    sb.append(this.urlList);
                    sb.append(", width=");
                    sb.append(this.width);
                    sb.append(", height=");
                    sb.append(this.height);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                public final Integer getHeight() {
                    return this.height;
                }

                public final String getUri() {
                    return this.uri;
                }

                public final List<String> getUrlList() {
                    return this.urlList;
                }

                public final Integer getWidth() {
                    return this.width;
                }

                public Icon() {
                    this(null, null, null, null);
                }

                public Icon(String str, List<String> list, Integer num, Integer num2) {
                    this.uri = str;
                    this.urlList = list;
                    this.width = num;
                    this.height = num2;
                }
            }

            public final String getContent() {
                return this.content;
            }

            public final Integer getEndTime() {
                return this.endTime;
            }

            public final Icon getIcon() {
                return this.icon;
            }

            public final Integer getLeftSeconds() {
                return this.leftSeconds;
            }

            public final Integer getType() {
                return this.type;
            }

            public Tag() {
                this(null, null, null, null, null);
            }

            public Tag(Integer num, String str, Icon icon, Integer num2, Integer num3) {
                this.type = num;
                this.content = str;
                this.icon = icon;
                this.endTime = num2;
                this.leftSeconds = num3;
            }
        }

        public final Live copy(String str, String str2, String str3, Integer num, Integer num2, Cover cover, String str4, Avatar avatar, String str5, Integer num3, Integer num4, Integer num5, String str6, List<String> list, String str7, PlatformTextActivity platformTextActivity, List<Tag> list2, String str8, String str9, Integer num6, String str10, String str11, String str12) {
            return new Live(str, str2, str3, num, num2, cover, str4, avatar, str5, num3, num4, num5, str6, list, str7, platformTextActivity, list2, str8, str9, num6, str10, str11, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Live)) {
                return false;
            }
            Live live = (Live) obj;
            return Intrinsics.areEqual(this.uid, live.uid) && Intrinsics.areEqual(this.secUid, live.secUid) && Intrinsics.areEqual(this.roomId, live.roomId) && Intrinsics.areEqual(this.status, live.status) && Intrinsics.areEqual(this.number, live.number) && Intrinsics.areEqual(this.cover, live.cover) && Intrinsics.areEqual(this.title, live.title) && Intrinsics.areEqual(this.avatar, live.avatar) && Intrinsics.areEqual(this.nickName, live.nickName) && Intrinsics.areEqual(this.productCount, live.productCount) && Intrinsics.areEqual(this.totalNumber, live.totalNumber) && Intrinsics.areEqual(this.followStatus, live.followStatus) && Intrinsics.areEqual(this.streamData, live.streamData) && Intrinsics.areEqual(this.relationTags, live.relationTags) && Intrinsics.areEqual(this.liveDescription, live.liveDescription) && Intrinsics.areEqual(this.platformTextActivity, live.platformTextActivity) && Intrinsics.areEqual(this.tags, live.tags) && Intrinsics.areEqual(this.isGuessInstant, live.isGuessInstant) && Intrinsics.areEqual(this.arriveTimePoint, live.arriveTimePoint) && Intrinsics.areEqual(this.showProductImage, live.showProductImage) && Intrinsics.areEqual(this.feedLiveRecReasonType, live.feedLiveRecReasonType) && Intrinsics.areEqual(this.feedLiveRecReasonContent, live.feedLiveRecReasonContent) && Intrinsics.areEqual(this.descText, live.descText);
        }

        public int hashCode() {
            String str = this.uid;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.secUid;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.roomId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.status;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.number;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Cover cover = this.cover;
            int iHashCode6 = (iHashCode5 + (cover == null ? 0 : cover.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Avatar avatar = this.avatar;
            int iHashCode8 = (iHashCode7 + (avatar == null ? 0 : avatar.hashCode())) * 31;
            String str5 = this.nickName;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num3 = this.productCount;
            int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.totalNumber;
            int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.followStatus;
            int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
            String str6 = this.streamData;
            int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List<String> list = this.relationTags;
            int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
            String str7 = this.liveDescription;
            int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
            PlatformTextActivity platformTextActivity = this.platformTextActivity;
            int iHashCode16 = (iHashCode15 + (platformTextActivity == null ? 0 : platformTextActivity.hashCode())) * 31;
            List<Tag> list2 = this.tags;
            int iHashCode17 = (iHashCode16 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str8 = this.isGuessInstant;
            int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.arriveTimePoint;
            int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Integer num6 = this.showProductImage;
            int iHashCode20 = (iHashCode19 + (num6 == null ? 0 : num6.hashCode())) * 31;
            String str10 = this.feedLiveRecReasonType;
            int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.feedLiveRecReasonContent;
            int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.descText;
            return iHashCode22 + (str12 != null ? str12.hashCode() : 0);
        }

        public String toString() {
            return "Live(uid=" + this.uid + ", secUid=" + this.secUid + ", roomId=" + this.roomId + ", status=" + this.status + ", number=" + this.number + ", cover=" + this.cover + ", title=" + this.title + ", avatar=" + this.avatar + ", nickName=" + this.nickName + ", productCount=" + this.productCount + ", totalNumber=" + this.totalNumber + ", followStatus=" + this.followStatus + ", streamData=" + this.streamData + ", relationTags=" + this.relationTags + ", liveDescription=" + this.liveDescription + ", platformTextActivity=" + this.platformTextActivity + ", tags=" + this.tags + ", isGuessInstant=" + this.isGuessInstant + ", arriveTimePoint=" + this.arriveTimePoint + ", showProductImage=" + this.showProductImage + ", feedLiveRecReasonType=" + this.feedLiveRecReasonType + ", feedLiveRecReasonContent=" + this.feedLiveRecReasonContent + ", descText=" + this.descText + ')';
        }

        /* loaded from: classes.dex */
        public static final class Avatar {

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final Avatar copy(String str, List<String> list, Integer num, Integer num2) {
                return new Avatar(str, list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Avatar)) {
                    return false;
                }
                Avatar avatar = (Avatar) obj;
                return Intrinsics.areEqual(this.uri, avatar.uri) && Intrinsics.areEqual(this.urlList, avatar.urlList) && Intrinsics.areEqual(this.width, avatar.width) && Intrinsics.areEqual(this.height, avatar.height);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Avatar(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public Avatar() {
                this(null, null, null, null);
            }

            public Avatar(String str, List<String> list, Integer num, Integer num2) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
            }
        }

        /* loaded from: classes.dex */
        public static final class Cover {

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final Cover copy(String str, List<String> list, Integer num, Integer num2) {
                return new Cover(str, list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Cover)) {
                    return false;
                }
                Cover cover = (Cover) obj;
                return Intrinsics.areEqual(this.uri, cover.uri) && Intrinsics.areEqual(this.urlList, cover.urlList) && Intrinsics.areEqual(this.width, cover.width) && Intrinsics.areEqual(this.height, cover.height);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cover(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public Cover() {
                this(null, null, null, null);
            }

            public Cover(String str, List<String> list, Integer num, Integer num2) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
            }
        }

        /* loaded from: classes4.dex */
        public static final class Link {

            @SerializedName("live")
            public final String live;

            @SerializedName("live_with_product")
            public final String liveWithProduct;

            public final Link copy(String str, String str2) {
                return new Link(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Link)) {
                    return false;
                }
                Link link = (Link) obj;
                return Intrinsics.areEqual(this.live, link.live) && Intrinsics.areEqual(this.liveWithProduct, link.liveWithProduct);
            }

            public int hashCode() {
                String str = this.live;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.liveWithProduct;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Link(live=");
                sb.append(this.live);
                sb.append(", liveWithProduct=");
                sb.append(this.liveWithProduct);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getLive() {
                return this.live;
            }

            public final String getLiveWithProduct() {
                return this.liveWithProduct;
            }

            public Link() {
                this(null, null);
            }

            public Link(String str, String str2) {
                this.live = str;
                this.liveWithProduct = str2;
            }
        }

        public final String getArriveTimePoint() {
            return this.arriveTimePoint;
        }

        public final Avatar getAvatar() {
            return this.avatar;
        }

        public final Cover getCover() {
            return this.cover;
        }

        public final String getDescText() {
            return this.descText;
        }

        public final String getFeedLiveRecReasonContent() {
            return this.feedLiveRecReasonContent;
        }

        public final String getFeedLiveRecReasonType() {
            return this.feedLiveRecReasonType;
        }

        public final Integer getFollowStatus() {
            return this.followStatus;
        }

        public final String getLiveDescription() {
            return this.liveDescription;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final Integer getNumber() {
            return this.number;
        }

        public final PlatformTextActivity getPlatformTextActivity() {
            return this.platformTextActivity;
        }

        public final Integer getProductCount() {
            return this.productCount;
        }

        public final List<String> getRelationTags() {
            return this.relationTags;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final String getSecUid() {
            return this.secUid;
        }

        public final Integer getShowProductImage() {
            return this.showProductImage;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final String getStreamData() {
            return this.streamData;
        }

        public final List<Tag> getTags() {
            return this.tags;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getTotalNumber() {
            return this.totalNumber;
        }

        public final String getUid() {
            return this.uid;
        }

        public final String isGuessInstant() {
            return this.isGuessInstant;
        }

        public Live() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public Live(String str, String str2, String str3, Integer num, Integer num2, Cover cover, String str4, Avatar avatar, String str5, Integer num3, Integer num4, Integer num5, String str6, List<String> list, String str7, PlatformTextActivity platformTextActivity, List<Tag> list2, String str8, String str9, Integer num6, String str10, String str11, String str12) {
            this.uid = str;
            this.secUid = str2;
            this.roomId = str3;
            this.status = num;
            this.number = num2;
            this.cover = cover;
            this.title = str4;
            this.avatar = avatar;
            this.nickName = str5;
            this.productCount = num3;
            this.totalNumber = num4;
            this.followStatus = num5;
            this.streamData = str6;
            this.relationTags = list;
            this.liveDescription = str7;
            this.platformTextActivity = platformTextActivity;
            this.tags = list2;
            this.isGuessInstant = str8;
            this.arriveTimePoint = str9;
            this.showProductImage = num6;
            this.feedLiveRecReasonType = str10;
            this.feedLiveRecReasonContent = str11;
            this.descText = str12;
        }
    }

    public static final class FavoriteItemStyle {

        @SerializedName("item_corner_radius")
        public Double itemCornerRadius;

        @SerializedName("item_theme_color")
        public String itemThemeColor;

        public final FavoriteItemStyle copy(Double d, String str) {
            return new FavoriteItemStyle(d, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteItemStyle)) {
                return false;
            }
            FavoriteItemStyle favoriteItemStyle = (FavoriteItemStyle) obj;
            return Intrinsics.areEqual((Object) this.itemCornerRadius, (Object) favoriteItemStyle.itemCornerRadius) && Intrinsics.areEqual(this.itemThemeColor, favoriteItemStyle.itemThemeColor);
        }

        public int hashCode() {
            Double d = this.itemCornerRadius;
            int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
            String str = this.itemThemeColor;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteItemStyle(itemCornerRadius=");
            sb.append(this.itemCornerRadius);
            sb.append(", itemThemeColor=");
            sb.append(this.itemThemeColor);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Double getItemCornerRadius() {
            return this.itemCornerRadius;
        }

        public final String getItemThemeColor() {
            return this.itemThemeColor;
        }

        public FavoriteItemStyle() {
            this(null, null);
        }

        public final void setItemCornerRadius(Double d) {
            this.itemCornerRadius = d;
        }

        public final void setItemThemeColor(String str) {
            this.itemThemeColor = str;
        }

        public FavoriteItemStyle(Double d, String str) {
            this.itemCornerRadius = d;
            this.itemThemeColor = str;
        }
    }

    public static final class FavoriteLiveCardABValue {

        @SerializedName("feed_card_scale")
        public final Float feedCardScale;

        @SerializedName("feed_ui_style")
        public final Integer feedUIStyle;

        public final FavoriteLiveCardABValue copy(Integer num, Float f) {
            return new FavoriteLiveCardABValue(num, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteLiveCardABValue)) {
                return false;
            }
            FavoriteLiveCardABValue favoriteLiveCardABValue = (FavoriteLiveCardABValue) obj;
            return Intrinsics.areEqual(this.feedUIStyle, favoriteLiveCardABValue.feedUIStyle) && Intrinsics.areEqual((Object) this.feedCardScale, (Object) favoriteLiveCardABValue.feedCardScale);
        }

        public int hashCode() {
            Integer num = this.feedUIStyle;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Float f = this.feedCardScale;
            return iHashCode + (f != null ? f.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteLiveCardABValue(feedUIStyle=");
            sb.append(this.feedUIStyle);
            sb.append(", feedCardScale=");
            sb.append(this.feedCardScale);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Float getFeedCardScale() {
            return this.feedCardScale;
        }

        public final Integer getFeedUIStyle() {
            return this.feedUIStyle;
        }

        public FavoriteLiveCardABValue() {
            this(null, null);
        }

        public FavoriteLiveCardABValue(Integer num, Float f) {
            this.feedUIStyle = num;
            this.feedCardScale = f;
        }
    }

    public static final class FavoriteLiveCardABValues {

        @SerializedName("coin_label_style")
        public final Integer coinLabelStyle;

        @SerializedName("high_value")
        public final Boolean highValue;

        @SerializedName("live_card_change_cover")
        public final Boolean liveCardChangeCover;

        @SerializedName("live_card_enlarge_play_area")
        public final Boolean liveCardEnlargePlayArea;

        @SerializedName("new_padding")
        public final Boolean newPadding;

        @SerializedName("live_card_show_people_new_icon")
        public final Boolean showPeopleNewIcon;

        @SerializedName("toutiao_ab_param")
        public final TTFavoriteLiveCardABParam ttABParam;

        @SerializedName("is_ui_compact")
        public final Boolean uiCompact;

        @SerializedName("use_same_height")
        public final String useSameHeight;

        public final FavoriteLiveCardABValues copy(Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4, Boolean bool5, Integer num, TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam, Boolean bool6) {
            return new FavoriteLiveCardABValues(bool, bool2, bool3, str, bool4, bool5, num, tTFavoriteLiveCardABParam, bool6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteLiveCardABValues)) {
                return false;
            }
            FavoriteLiveCardABValues favoriteLiveCardABValues = (FavoriteLiveCardABValues) obj;
            return Intrinsics.areEqual(this.newPadding, favoriteLiveCardABValues.newPadding) && Intrinsics.areEqual(this.highValue, favoriteLiveCardABValues.highValue) && Intrinsics.areEqual(this.uiCompact, favoriteLiveCardABValues.uiCompact) && Intrinsics.areEqual(this.useSameHeight, favoriteLiveCardABValues.useSameHeight) && Intrinsics.areEqual(this.liveCardChangeCover, favoriteLiveCardABValues.liveCardChangeCover) && Intrinsics.areEqual(this.liveCardEnlargePlayArea, favoriteLiveCardABValues.liveCardEnlargePlayArea) && Intrinsics.areEqual(this.coinLabelStyle, favoriteLiveCardABValues.coinLabelStyle) && Intrinsics.areEqual(this.ttABParam, favoriteLiveCardABValues.ttABParam) && Intrinsics.areEqual(this.showPeopleNewIcon, favoriteLiveCardABValues.showPeopleNewIcon);
        }

        public int hashCode() {
            Boolean bool = this.newPadding;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.highValue;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.uiCompact;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str = this.useSameHeight;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool4 = this.liveCardChangeCover;
            int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.liveCardEnlargePlayArea;
            int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Integer num = this.coinLabelStyle;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam = this.ttABParam;
            int iHashCode8 = (iHashCode7 + (tTFavoriteLiveCardABParam == null ? 0 : tTFavoriteLiveCardABParam.hashCode())) * 31;
            Boolean bool6 = this.showPeopleNewIcon;
            return iHashCode8 + (bool6 != null ? bool6.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteLiveCardABValues(newPadding=");
            sb.append(this.newPadding);
            sb.append(", highValue=");
            sb.append(this.highValue);
            sb.append(", uiCompact=");
            sb.append(this.uiCompact);
            sb.append(", useSameHeight=");
            sb.append(this.useSameHeight);
            sb.append(", liveCardChangeCover=");
            sb.append(this.liveCardChangeCover);
            sb.append(", liveCardEnlargePlayArea=");
            sb.append(this.liveCardEnlargePlayArea);
            sb.append(", coinLabelStyle=");
            sb.append(this.coinLabelStyle);
            sb.append(", ttABParam=");
            sb.append(this.ttABParam);
            sb.append(", showPeopleNewIcon=");
            sb.append(this.showPeopleNewIcon);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getCoinLabelStyle() {
            return this.coinLabelStyle;
        }

        public final Boolean getHighValue() {
            return this.highValue;
        }

        public final Boolean getLiveCardChangeCover() {
            return this.liveCardChangeCover;
        }

        public final Boolean getLiveCardEnlargePlayArea() {
            return this.liveCardEnlargePlayArea;
        }

        public final Boolean getNewPadding() {
            return this.newPadding;
        }

        public final Boolean getShowPeopleNewIcon() {
            return this.showPeopleNewIcon;
        }

        public final TTFavoriteLiveCardABParam getTtABParam() {
            return this.ttABParam;
        }

        public final Boolean getUiCompact() {
            return this.uiCompact;
        }

        public final String getUseSameHeight() {
            return this.useSameHeight;
        }

        public FavoriteLiveCardABValues() {
            this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, null, null, Boolean.FALSE);
        }

        public final Map<String, Object> toMap() {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("new_padding", this.newPadding), TuplesKt.to("high_value", this.highValue), TuplesKt.to("is_ui_compact", this.uiCompact), TuplesKt.to("use_same_height", this.useSameHeight));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }

        public FavoriteLiveCardABValues(Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4, Boolean bool5, Integer num, TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam, Boolean bool6) {
            this.newPadding = bool;
            this.highValue = bool2;
            this.uiCompact = bool3;
            this.useSameHeight = str;
            this.liveCardChangeCover = bool4;
            this.liveCardEnlargePlayArea = bool5;
            this.coinLabelStyle = num;
            this.ttABParam = tTFavoriteLiveCardABParam;
            this.showPeopleNewIcon = bool6;
        }
    }

    public static final class TTFavoriteLiveCardABParam {

        @SerializedName("live_card_opt_group")
        public final String optGroup;

        @SerializedName("task_tab_show_exp_group")
        public final String taskExpGroup;

        public final TTFavoriteLiveCardABParam copy(String str, String str2) {
            return new TTFavoriteLiveCardABParam(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TTFavoriteLiveCardABParam)) {
                return false;
            }
            TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam = (TTFavoriteLiveCardABParam) obj;
            return Intrinsics.areEqual(this.optGroup, tTFavoriteLiveCardABParam.optGroup) && Intrinsics.areEqual(this.taskExpGroup, tTFavoriteLiveCardABParam.taskExpGroup);
        }

        public int hashCode() {
            String str = this.optGroup;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.taskExpGroup;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTFavoriteLiveCardABParam(optGroup=");
            sb.append(this.optGroup);
            sb.append(", taskExpGroup=");
            sb.append(this.taskExpGroup);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getOptGroup() {
            return this.optGroup;
        }

        public final String getTaskExpGroup() {
            return this.taskExpGroup;
        }

        public TTFavoriteLiveCardABParam() {
            this(null, null);
        }

        public TTFavoriteLiveCardABParam(String str, String str2) {
            this.optGroup = str;
            this.taskExpGroup = str2;
        }
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final String getBtmCD() {
        return this.btmCD;
    }

    public final CommonData.CardCommon getCardCommon() {
        return this.cardCommon;
    }

    public final Boolean getCardMute() {
        return this.cardMute;
    }

    public final CommonData.CoinData getCoinData() {
        return this.coinData;
    }

    public final String getDescIcon() {
        return this.descIcon;
    }

    public final Boolean getDisableVane() {
        return this.disableVane;
    }

    public final CommonData.ElementStyle getElementStyle() {
        return this.elementStyle;
    }

    public final CommonData.Extra getExtra() {
        return this.extra;
    }

    public final FavoriteLiveCardABValue getFavoriteLiveCardABValue() {
        return this.favoriteLiveCardABValue;
    }

    public final FavoriteLiveCardABValues getFavoriteLiveCardABValues() {
        return this.favoriteLiveCardABValues;
    }

    public final CommonData.Impression getImpression() {
        return this.impression;
    }

    public final FavoriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final Live getLive() {
        return this.live;
    }

    public final CommonData.MarketingData getMarketIngData() {
        return this.marketIngData;
    }

    public final Boolean getNeedAnimation() {
        return this.needAnimation;
    }

    public final Boolean getNeedShowAdTagUI() {
        return this.needShowAdTagUI;
    }

    public final String getPlayIcon() {
        return this.playIcon;
    }

    public final CommonData.Product getProduct() {
        return this.product;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Boolean getShowJustNowUI() {
        return this.showJustNowUI;
    }

    public final CommonData.Store getStore() {
        return this.store;
    }

    public final Integer getType() {
        return this.type;
    }

    public final CommonData.User getUser() {
        return this.user;
    }

    public final CommonData.WindVaneEventData getWindVaneData() {
        return this.windVaneData;
    }

    public final Object getWindVaneParams() {
        return this.windVaneParams;
    }

    public final Boolean isAd() {
        return this.isAd;
    }

    public final String isInstantRecCard() {
        return this.isInstantRecCard;
    }

    public final String rcPriorityFromProduct() {
        String recommendInfo;
        String recommendInfo2;
        CommonData.Product product = this.product;
        if (product != null && (recommendInfo2 = product.getRecommendInfo()) != null && recommendInfo2.length() > 0) {
            return recommendInfo2;
        }
        CommonData.Extra extra = this.extra;
        if (extra != null && (recommendInfo = extra.getRecommendInfo()) != null) {
            return recommendInfo;
        }
        return null;
    }

    public LiveCardData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final Object carryRCInfoWindVaneParams() {
        String recommendInfo;
        String str = this.windVaneHaveRcInfo;
        if (str != null) {
            return str;
        }
        CommonData.Extra extra = this.extra;
        if (extra != null && (recommendInfo = extra.getRecommendInfo()) != null) {
            String strLJJIJ = ToolsKt.LJJIJ(String.valueOf(this.windVaneParams), recommendInfo);
            this.windVaneHaveRcInfo = strLJJIJ;
            return strLJJIJ;
        }
        return String.valueOf(this.windVaneParams);
    }

    public final void setNeedAnimation(Boolean bool) {
        this.needAnimation = bool;
    }

    public LiveCardData(Integer num, Live live, CommonData.Product product, CommonData.User user, CommonData.Store store, CommonData.Impression impression, CommonData.CardCommon cardCommon, CommonData.Extra extra, String str, CommonData.MarketingData marketingData, CommonData.CoinData coinData, Boolean bool, FavoriteLiveCardABValue favoriteLiveCardABValue, FavoriteLiveCardABValues favoriteLiveCardABValues, Boolean bool2, FavoriteItemStyle favoriteItemStyle, String str2, Boolean bool3, CommonData.WindVaneEventData windVaneEventData, Object obj, String str3, Boolean bool4, Boolean bool5, CommonData.ElementStyle elementStyle, String str4, String str5, String str6, Boolean bool6) {
        this.type = num;
        this.live = live;
        this.product = product;
        this.user = user;
        this.store = store;
        this.impression = impression;
        this.cardCommon = cardCommon;
        this.extra = extra;
        this.schema = str;
        this.marketIngData = marketingData;
        this.coinData = coinData;
        this.isAd = bool;
        this.favoriteLiveCardABValue = favoriteLiveCardABValue;
        this.favoriteLiveCardABValues = favoriteLiveCardABValues;
        this.needShowAdTagUI = bool2;
        this.itemStyle = favoriteItemStyle;
        this.playIcon = str2;
        this.showJustNowUI = bool3;
        this.windVaneData = windVaneEventData;
        this.windVaneParams = obj;
        this.isInstantRecCard = str3;
        this.disableVane = bool4;
        this.needAnimation = bool5;
        this.elementStyle = elementStyle;
        this.btmCD = str4;
        this.descIcon = str5;
        this.accessibilityLabel = str6;
        this.cardMute = bool6;
    }
}
