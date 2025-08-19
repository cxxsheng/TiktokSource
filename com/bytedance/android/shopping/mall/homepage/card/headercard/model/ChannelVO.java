package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import X.C0N4K;
import X.C0N5K;
import X.C0N5L;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class ChannelVO {

    @SerializedName("bcm")
    public final Bcm bcm;

    @SerializedName("bgUrl")
    public final String bgUrl;

    @SerializedName("bg_url_1")
    public final String bgUrl1;

    @SerializedName("bg_url_2")
    public final String bgUrl2;

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("data")
    public final Data data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Object extra;

    @SerializedName("fgUrl")
    public final Object fgUrl;

    @SerializedName("icon")
    public final Object icon;

    @SerializedName("layout")
    public final Layout layout;

    @SerializedName("left_time")
    public final Long leftTime;

    @SerializedName("link")
    public final String link;

    @SerializedName("log_extra")
    public final LogExtra logExtra;

    @SerializedName("module_id")
    public final String moduleId;

    @SerializedName("name")
    public final String name;

    @SerializedName("originChannelCardFIndex")
    public final Integer originChannelCardFIndex;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("tag_url")
    public final String tagUrl;

    @SerializedName("tag_url_2")
    public final String tagUrl2;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public static final class Data {

        @SerializedName("animation")
        public final Animation animation;

        @SerializedName("entrance")
        public final Entrance entrance;

        @SerializedName("items")
        public final List<ECCommonCard> items;

        @SerializedName("marketing_items")
        public final List<ECCommonCard> marketingItems;

        @SerializedName("sub_items")
        public final List<ECCommonCard> subItems;

        public final Data copy(Entrance entrance, List<ECCommonCard> list, Animation animation, List<ECCommonCard> list2, List<ECCommonCard> list3) {
            return new Data(entrance, list, animation, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.entrance, data.entrance) && Intrinsics.areEqual(this.items, data.items) && Intrinsics.areEqual(this.animation, data.animation) && Intrinsics.areEqual(this.marketingItems, data.marketingItems) && Intrinsics.areEqual(this.subItems, data.subItems);
        }

        public int hashCode() {
            Entrance entrance = this.entrance;
            int iHashCode = (entrance == null ? 0 : entrance.hashCode()) * 31;
            List<ECCommonCard> list = this.items;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Animation animation = this.animation;
            int iHashCode3 = (iHashCode2 + (animation == null ? 0 : animation.hashCode())) * 31;
            List<ECCommonCard> list2 = this.marketingItems;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<ECCommonCard> list3 = this.subItems;
            return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(entrance=");
            sb.append(this.entrance);
            sb.append(", items=");
            sb.append(this.items);
            sb.append(", animation=");
            sb.append(this.animation);
            sb.append(", marketingItems=");
            sb.append(this.marketingItems);
            sb.append(", subItems=");
            sb.append(this.subItems);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class Entrance {

            @SerializedName("entrance_content_format")
            public final List<EntrancePit> entranceContentFormat;

            @SerializedName("entrance_display_type")
            public final Integer entranceDisplayType;

            public final Entrance copy(Integer num, List<EntrancePit> list) {
                return new Entrance(num, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Entrance)) {
                    return false;
                }
                Entrance entrance = (Entrance) obj;
                return Intrinsics.areEqual(this.entranceDisplayType, entrance.entranceDisplayType) && Intrinsics.areEqual(this.entranceContentFormat, entrance.entranceContentFormat);
            }

            public int hashCode() {
                Integer num = this.entranceDisplayType;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                List<EntrancePit> list = this.entranceContentFormat;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Entrance(entranceDisplayType=");
                sb.append(this.entranceDisplayType);
                sb.append(", entranceContentFormat=");
                sb.append(this.entranceContentFormat);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final List<EntrancePit> getEntranceContentFormat() {
                return this.entranceContentFormat;
            }

            public final Integer getEntranceDisplayType() {
                return this.entranceDisplayType;
            }

            public Entrance() {
                this(null, null);
            }

            public Entrance(Integer num, List<EntrancePit> list) {
                this.entranceDisplayType = num;
                this.entranceContentFormat = list;
            }
        }

        public static final class EntrancePit {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName("sub_content")
            public final String subContent;

            @SerializedName("sub_tag_type")
            public final Integer subTagType;

            @SerializedName("tag_type")
            public final Integer tagType;

            @SerializedName("target_idx")
            public final Integer targetIdx;

            public final EntrancePit copy(Integer num, Integer num2, String str, Integer num3, String str2) {
                return new EntrancePit(num, num2, str, num3, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EntrancePit)) {
                    return false;
                }
                EntrancePit entrancePit = (EntrancePit) obj;
                return Intrinsics.areEqual(this.targetIdx, entrancePit.targetIdx) && Intrinsics.areEqual(this.tagType, entrancePit.tagType) && Intrinsics.areEqual(this.content, entrancePit.content) && Intrinsics.areEqual(this.subTagType, entrancePit.subTagType) && Intrinsics.areEqual(this.subContent, entrancePit.subContent);
            }

            public int hashCode() {
                Integer num = this.targetIdx;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.tagType;
                int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str = this.content;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                Integer num3 = this.subTagType;
                int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str2 = this.subContent;
                return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EntrancePit(targetIdx=");
                sb.append(this.targetIdx);
                sb.append(", tagType=");
                sb.append(this.tagType);
                sb.append(", content=");
                sb.append(this.content);
                sb.append(", subTagType=");
                sb.append(this.subTagType);
                sb.append(", subContent=");
                sb.append(this.subContent);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getContent() {
                return this.content;
            }

            public final String getSubContent() {
                return this.subContent;
            }

            public final Integer getSubTagType() {
                return this.subTagType;
            }

            public final Integer getTagType() {
                return this.tagType;
            }

            public final Integer getTargetIdx() {
                return this.targetIdx;
            }

            public EntrancePit() {
                this(null, null, null, null, null);
            }

            public EntrancePit(Integer num, Integer num2, String str, Integer num3, String str2) {
                this.targetIdx = num;
                this.tagType = num2;
                this.content = str;
                this.subTagType = num3;
                this.subContent = str2;
            }
        }

        public final Animation getAnimation() {
            return this.animation;
        }

        public final Entrance getEntrance() {
            return this.entrance;
        }

        public final List<ECCommonCard> getItems() {
            return this.items;
        }

        public final List<ECCommonCard> getMarketingItems() {
            return this.marketingItems;
        }

        public final List<ECCommonCard> getSubItems() {
            return this.subItems;
        }

        public Data() {
            this(null, null, null, null, null);
        }

        public Data(Entrance entrance, List<ECCommonCard> list, Animation animation, List<ECCommonCard> list2, List<ECCommonCard> list3) {
            this.entrance = entrance;
            this.items = list;
            this.animation = animation;
            this.marketingItems = list2;
            this.subItems = list3;
        }
    }

    public final ChannelVO copy(Layout layout, Object obj, LogExtra logExtra, String str, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, String str8, String str9, String str10, Object obj3, String str11, String str12, Integer num, Data data, Bcm bcm, Long l) {
        return new ChannelVO(layout, obj, logExtra, str, str2, str3, str4, str5, obj2, str6, str7, str8, str9, str10, obj3, str11, str12, num, data, bcm, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelVO)) {
            return false;
        }
        ChannelVO channelVO = (ChannelVO) obj;
        return Intrinsics.areEqual(this.layout, channelVO.layout) && Intrinsics.areEqual(this.extra, channelVO.extra) && Intrinsics.areEqual(this.logExtra, channelVO.logExtra) && Intrinsics.areEqual(this.componentId, channelVO.componentId) && Intrinsics.areEqual(this.moduleId, channelVO.moduleId) && Intrinsics.areEqual(this.name, channelVO.name) && Intrinsics.areEqual(this.title, channelVO.title) && Intrinsics.areEqual(this.subtitle, channelVO.subtitle) && Intrinsics.areEqual(this.icon, channelVO.icon) && Intrinsics.areEqual(this.link, channelVO.link) && Intrinsics.areEqual(this.resourceId, channelVO.resourceId) && Intrinsics.areEqual(this.bgUrl, channelVO.bgUrl) && Intrinsics.areEqual(this.bgUrl1, channelVO.bgUrl1) && Intrinsics.areEqual(this.bgUrl2, channelVO.bgUrl2) && Intrinsics.areEqual(this.fgUrl, channelVO.fgUrl) && Intrinsics.areEqual(this.tagUrl, channelVO.tagUrl) && Intrinsics.areEqual(this.tagUrl2, channelVO.tagUrl2) && Intrinsics.areEqual(this.originChannelCardFIndex, channelVO.originChannelCardFIndex) && Intrinsics.areEqual(this.data, channelVO.data) && Intrinsics.areEqual(this.bcm, channelVO.bcm) && Intrinsics.areEqual(this.leftTime, channelVO.leftTime);
    }

    public int hashCode() {
        Layout layout = this.layout;
        int iHashCode = (layout == null ? 0 : layout.hashCode()) * 31;
        Object obj = this.extra;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        LogExtra logExtra = this.logExtra;
        int iHashCode3 = (iHashCode2 + (logExtra == null ? 0 : logExtra.hashCode())) * 31;
        String str = this.componentId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.moduleId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj2 = this.icon;
        int iHashCode9 = (iHashCode8 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str6 = this.link;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.resourceId;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bgUrl;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bgUrl1;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.bgUrl2;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Object obj3 = this.fgUrl;
        int iHashCode15 = (iHashCode14 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str11 = this.tagUrl;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.tagUrl2;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.originChannelCardFIndex;
        int iHashCode18 = (iHashCode17 + (num == null ? 0 : num.hashCode())) * 31;
        Data data = this.data;
        int iHashCode19 = (iHashCode18 + (data == null ? 0 : data.hashCode())) * 31;
        Bcm bcm = this.bcm;
        int iHashCode20 = (iHashCode19 + (bcm == null ? 0 : bcm.hashCode())) * 31;
        Long l = this.leftTime;
        return iHashCode20 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "ChannelVO(layout=" + this.layout + ", extra=" + this.extra + ", logExtra=" + this.logExtra + ", componentId=" + this.componentId + ", moduleId=" + this.moduleId + ", name=" + this.name + ", title=" + this.title + ", subtitle=" + this.subtitle + ", icon=" + this.icon + ", link=" + this.link + ", resourceId=" + this.resourceId + ", bgUrl=" + this.bgUrl + ", bgUrl1=" + this.bgUrl1 + ", bgUrl2=" + this.bgUrl2 + ", fgUrl=" + this.fgUrl + ", tagUrl=" + this.tagUrl + ", tagUrl2=" + this.tagUrl2 + ", originChannelCardFIndex=" + this.originChannelCardFIndex + ", data=" + this.data + ", bcm=" + this.bcm + ", leftTime=" + this.leftTime + ')';
    }

    public static final class Animation {

        @SerializedName("animation_end_time")
        public final Long animationEndTime;

        @SerializedName("animation_start_time")
        public final Long animationStartTime;

        @SerializedName("animation_type")
        public final Integer animationType;

        @SerializedName("carousel_period")
        public final Long carouselPeriod;

        @SerializedName("carousel_times")
        public final Long carouselTimes;

        @SerializedName("day_range")
        public final Long dayRange;

        @SerializedName("end_custom_lottie_frame")
        public final Integer endCustomLottieFrame;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public final Map<String, String> extra;

        @SerializedName("lottie_url")
        public final String lottieUrl;

        @SerializedName("lottie_url_1")
        public final String lottieUrl1;

        @SerializedName("start_custom_lottie_frame")
        public final Integer startCustomLottieFrame;

        @SerializedName("tag_product_interval")
        public final Long tagProductInterval;

        @SerializedName("tag_url")
        public final String tagUrl;

        public final Animation copy(Integer num, Long l, Long l2, Long l3, Long l4, Long l5, String str, Long l6, String str2, String str3, Integer num2, Integer num3, Map<String, String> map) {
            return new Animation(num, l, l2, l3, l4, l5, str, l6, str2, str3, num2, num3, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Animation)) {
                return false;
            }
            Animation animation = (Animation) obj;
            return Intrinsics.areEqual(this.animationType, animation.animationType) && Intrinsics.areEqual(this.animationStartTime, animation.animationStartTime) && Intrinsics.areEqual(this.animationEndTime, animation.animationEndTime) && Intrinsics.areEqual(this.dayRange, animation.dayRange) && Intrinsics.areEqual(this.carouselPeriod, animation.carouselPeriod) && Intrinsics.areEqual(this.tagProductInterval, animation.tagProductInterval) && Intrinsics.areEqual(this.tagUrl, animation.tagUrl) && Intrinsics.areEqual(this.carouselTimes, animation.carouselTimes) && Intrinsics.areEqual(this.lottieUrl, animation.lottieUrl) && Intrinsics.areEqual(this.lottieUrl1, animation.lottieUrl1) && Intrinsics.areEqual(this.startCustomLottieFrame, animation.startCustomLottieFrame) && Intrinsics.areEqual(this.endCustomLottieFrame, animation.endCustomLottieFrame) && Intrinsics.areEqual(this.extra, animation.extra);
        }

        public int hashCode() {
            Integer num = this.animationType;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Long l = this.animationStartTime;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.animationEndTime;
            int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.dayRange;
            int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
            Long l4 = this.carouselPeriod;
            int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
            Long l5 = this.tagProductInterval;
            int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
            String str = this.tagUrl;
            int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
            Long l6 = this.carouselTimes;
            int iHashCode8 = (iHashCode7 + (l6 == null ? 0 : l6.hashCode())) * 31;
            String str2 = this.lottieUrl;
            int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.lottieUrl1;
            int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.startCustomLottieFrame;
            int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.endCustomLottieFrame;
            int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Map<String, String> map = this.extra;
            return iHashCode12 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Animation(animationType=" + this.animationType + ", animationStartTime=" + this.animationStartTime + ", animationEndTime=" + this.animationEndTime + ", dayRange=" + this.dayRange + ", carouselPeriod=" + this.carouselPeriod + ", tagProductInterval=" + this.tagProductInterval + ", tagUrl=" + this.tagUrl + ", carouselTimes=" + this.carouselTimes + ", lottieUrl=" + this.lottieUrl + ", lottieUrl1=" + this.lottieUrl1 + ", startCustomLottieFrame=" + this.startCustomLottieFrame + ", endCustomLottieFrame=" + this.endCustomLottieFrame + ", extra=" + this.extra + ')';
        }

        public final Long getAnimationEndTime() {
            return this.animationEndTime;
        }

        public final Long getAnimationStartTime() {
            return this.animationStartTime;
        }

        public final Integer getAnimationType() {
            return this.animationType;
        }

        public final Long getCarouselPeriod() {
            return this.carouselPeriod;
        }

        public final Long getCarouselTimes() {
            return this.carouselTimes;
        }

        public final Long getDayRange() {
            return this.dayRange;
        }

        public final Integer getEndCustomLottieFrame() {
            return this.endCustomLottieFrame;
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final String getLottieUrl() {
            return this.lottieUrl;
        }

        public final String getLottieUrl1() {
            return this.lottieUrl1;
        }

        public final Integer getStartCustomLottieFrame() {
            return this.startCustomLottieFrame;
        }

        public final Long getTagProductInterval() {
            return this.tagProductInterval;
        }

        public final String getTagUrl() {
            return this.tagUrl;
        }

        public Animation() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public Animation(Integer num, Long l, Long l2, Long l3, Long l4, Long l5, String str, Long l6, String str2, String str3, Integer num2, Integer num3, Map<String, String> map) {
            this.animationType = num;
            this.animationStartTime = l;
            this.animationEndTime = l2;
            this.dayRange = l3;
            this.carouselPeriod = l4;
            this.tagProductInterval = l5;
            this.tagUrl = str;
            this.carouselTimes = l6;
            this.lottieUrl = str2;
            this.lottieUrl1 = str3;
            this.startCustomLottieFrame = num2;
            this.endCustomLottieFrame = num3;
            this.extra = map;
        }
    }

    public static final class Layout {

        @SerializedName("hSpan")
        public final Integer hSpan;

        @SerializedName("vSpan")
        public final Integer vSpan;

        public final Layout copy(Integer num, Integer num2) {
            return new Layout(num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Layout)) {
                return false;
            }
            Layout layout = (Layout) obj;
            return Intrinsics.areEqual(this.vSpan, layout.vSpan) && Intrinsics.areEqual(this.hSpan, layout.hSpan);
        }

        public int hashCode() {
            Integer num = this.vSpan;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.hSpan;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Layout(vSpan=");
            sb.append(this.vSpan);
            sb.append(", hSpan=");
            sb.append(this.hSpan);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getHSpan() {
            return this.hSpan;
        }

        public final Integer getVSpan() {
            return this.vSpan;
        }

        public Layout() {
            this(null, null);
        }

        public Layout(Integer num, Integer num2) {
            this.vSpan = num;
            this.hSpan = num2;
        }
    }

    public static final class LogExtra {

        @SerializedName("request_id")
        public final String requestId;

        public final LogExtra copy(String str) {
            return new LogExtra(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LogExtra) && Intrinsics.areEqual(this.requestId, ((LogExtra) obj).requestId);
        }

        public int hashCode() {
            String str = this.requestId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LogExtra(requestId=");
            sb.append(this.requestId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public LogExtra() {
            this(null);
        }

        public LogExtra(String str) {
            this.requestId = str;
        }
    }

    public final Bcm getBcm() {
        return this.bcm;
    }

    public final String getBgUrl() {
        return this.bgUrl;
    }

    public final String getBgUrl1() {
        return this.bgUrl1;
    }

    public final String getBgUrl2() {
        return this.bgUrl2;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final Data getData() {
        return this.data;
    }

    public final Object getExtra() {
        return this.extra;
    }

    public final Object getFgUrl() {
        return this.fgUrl;
    }

    public final Object getIcon() {
        return this.icon;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final Long getLeftTime() {
        return this.leftTime;
    }

    public final String getLink() {
        return this.link;
    }

    public final LogExtra getLogExtra() {
        return this.logExtra;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getOriginChannelCardFIndex() {
        return this.originChannelCardFIndex;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTagUrl() {
        return this.tagUrl;
    }

    public final String getTagUrl2() {
        return this.tagUrl2;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getDisplayType() {
        Data.Entrance entrance;
        Integer entranceDisplayType;
        Data data = this.data;
        if (data != null && (entrance = data.getEntrance()) != null && (entranceDisplayType = entrance.getEntranceDisplayType()) != null) {
            return entranceDisplayType.intValue();
        }
        return EntranceDisplayType.None.getValue();
    }

    public final Boolean isChannelStatic() {
        Integer intOrNull;
        String str = this.componentId;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            int iIntValue = intOrNull.intValue();
            boolean z = false;
            if (200 <= iIntValue && iIntValue < 300) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public ChannelVO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String getTitleImgUrl() {
        Integer hSpan;
        Layout layout = this.layout;
        if (layout != null && (hSpan = layout.getHSpan()) != null) {
            if (hSpan.intValue() == 4) {
                return this.bgUrl2;
            }
            if (hSpan.intValue() == 2) {
                return this.tagUrl;
            }
        }
        return this.tagUrl2;
    }

    public final List<ECLiveStruct> getChannelLives() {
        List<ECCommonCard> items;
        ECLiveStruct live;
        String items2;
        ArrayList arrayList = new ArrayList();
        Data data = this.data;
        if (data != null && (items = data.getItems()) != null) {
            for (ECCommonCard eCCommonCard : items) {
                if (eCCommonCard != null && (live = eCCommonCard.getLive()) != null) {
                    String roomId = live.getRoomId();
                    String streamData = live.getStreamData();
                    String uid = live.getUid();
                    String title = live.getTitle();
                    Integer status = live.getStatus();
                    WysiwygParam wysiwygParam = eCCommonCard.getWysiwygParam();
                    if (wysiwygParam != null) {
                        items2 = wysiwygParam.getItems();
                    } else {
                        items2 = null;
                    }
                    arrayList.add(new ECLiveStruct(roomId, streamData, uid, title, status, items2));
                }
            }
        }
        return arrayList;
    }

    public final C0N5K getCouponAnimation() {
        Coupon4Activity coupon;
        int iIntValue;
        String lottieUrl;
        long jLongValue;
        int iIntValue2;
        String str;
        Integer intOrNull;
        List<ECCommonCard> marketingItems;
        ECCommonCard eCCommonCard;
        Data data = this.data;
        if (data != null && (marketingItems = data.getMarketingItems()) != null && (eCCommonCard = (ECCommonCard) CollectionsKt___CollectionsKt.firstOrNull((List) marketingItems)) != null) {
            coupon = eCCommonCard.getCoupon();
        } else {
            coupon = null;
        }
        Data data2 = this.data;
        if (data2 != null) {
            Animation animation = data2.getAnimation();
            int iIntValue3 = 0;
            if (animation != null) {
                Integer animationType = animation.getAnimationType();
                int value = AnimationType.LOTTIE_WITH_INFO.getValue();
                if (animationType != null && animationType.intValue() == value && coupon != null) {
                    Map<String, String> extra = coupon.getExtra();
                    if (extra != null && (str = extra.get("coupon_number")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String str2 = "";
                    if (iIntValue <= 1 ? (lottieUrl = animation.getLottieUrl()) == null : (lottieUrl = animation.getLottieUrl1()) == null) {
                        lottieUrl = "";
                    }
                    Integer amount = coupon.getAmount();
                    if (amount != null) {
                        iIntValue3 = amount.intValue();
                    }
                    int i = iIntValue3 / 100;
                    String strLIZ = C0N4K.LIZ(this.fgUrl);
                    if (strLIZ != null) {
                        str2 = strLIZ;
                    }
                    Long carouselPeriod = animation.getCarouselPeriod();
                    if (carouselPeriod != null) {
                        carouselPeriod.longValue();
                    }
                    Long carouselTimes = animation.getCarouselTimes();
                    if (carouselTimes != null) {
                        jLongValue = carouselTimes.longValue();
                    } else {
                        jLongValue = 1;
                    }
                    Integer startCustomLottieFrame = animation.getStartCustomLottieFrame();
                    int iIntValue4 = -1;
                    if (startCustomLottieFrame != null) {
                        iIntValue2 = startCustomLottieFrame.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Integer endCustomLottieFrame = animation.getEndCustomLottieFrame();
                    if (endCustomLottieFrame != null) {
                        iIntValue4 = endCustomLottieFrame.intValue();
                    }
                    return new C0N5K(i, iIntValue, coupon, lottieUrl, str2, new C0N5L(jLongValue, iIntValue2, iIntValue4));
                }
            }
        }
        return null;
    }

    public final String getItemPriceOrTag(int i) {
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data.EntrancePit entrancePit;
        Data data = this.data;
        if (data != null && (entrance = data.getEntrance()) != null && (entranceContentFormat = entrance.getEntranceContentFormat()) != null && (entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i)) != null) {
            return entrancePit.getContent();
        }
        return null;
    }

    public final String getItemPrice(int i) {
        Data data;
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data.EntrancePit entrancePit;
        if (!showItemPrice(i) || (data = this.data) == null || (entrance = data.getEntrance()) == null || (entranceContentFormat = entrance.getEntranceContentFormat()) == null || (entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i)) == null) {
            return null;
        }
        return entrancePit.getContent();
    }

    public final String getItemTag(int i) {
        Data data;
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data.EntrancePit entrancePit;
        if (!showItemTag(i) || (data = this.data) == null || (entrance = data.getEntrance()) == null || (entranceContentFormat = entrance.getEntranceContentFormat()) == null || (entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i)) == null) {
            return null;
        }
        return entrancePit.getContent();
    }

    public final boolean showItemPrice(int i) {
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data.EntrancePit entrancePit;
        Data data = this.data;
        if (data == null || (entrance = data.getEntrance()) == null || (entranceContentFormat = entrance.getEntranceContentFormat()) == null || (entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i)) == null) {
            return false;
        }
        Integer tagType = entrancePit.getTagType();
        int value = EntranceTagType.Price.getValue();
        if (tagType == null || tagType.intValue() != value) {
            return false;
        }
        return true;
    }

    public final boolean showItemTag(int i) {
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data.EntrancePit entrancePit;
        Data data = this.data;
        if (data == null || (entrance = data.getEntrance()) == null || (entranceContentFormat = entrance.getEntranceContentFormat()) == null || (entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i)) == null) {
            return false;
        }
        Integer tagType = entrancePit.getTagType();
        int value = EntranceTagType.PlainText.getValue();
        if (tagType == null || tagType.intValue() != value) {
            return false;
        }
        return true;
    }

    public final String getItemImageUrl(int i) {
        ECCommonCard eCCommonCard;
        Integer type;
        List<ECCommonCard> items;
        if (i < 0) {
            return null;
        }
        if (getDisplayType() == EntranceDisplayType.StaticEntrance.getValue()) {
            if (i != 0) {
                if (i != 1) {
                    return null;
                }
                return this.bgUrl2;
            }
            Object obj = this.icon;
            if (obj == null) {
                return null;
            }
            return C0N4K.LIZ(obj);
        }
        Data data = this.data;
        if (data != null && (items = data.getItems()) != null) {
            eCCommonCard = (ECCommonCard) CollectionsKt___CollectionsKt.getOrNull(items, i);
            if (eCCommonCard != null) {
                type = eCCommonCard.getType();
            }
            int value = ECCommonCardType.PRODUCT.getValue();
            if (type == null && type.intValue() == value) {
                ECProductStruct product = eCCommonCard.getProduct();
                if (product == null) {
                    return null;
                }
                return product.getCoverUrl();
            }
            int value2 = ECCommonCardType.LIVE.getValue();
            if (type == null && type.intValue() == value2) {
                ECUserStruct user = eCCommonCard.getUser();
                if (user == null) {
                    return null;
                }
                return user.getAvatarUrl();
            }
            return C0N4K.LIZ(this.icon);
        }
        eCCommonCard = null;
        type = null;
        int value3 = ECCommonCardType.PRODUCT.getValue();
        if (type == null) {
        }
        int value22 = ECCommonCardType.LIVE.getValue();
        if (type == null) {
        }
        return C0N4K.LIZ(this.icon);
    }

    public final String getNoticeName(int i) {
        Data.EntrancePit entrancePit;
        Data.Entrance entrance;
        List<Data.EntrancePit> entranceContentFormat;
        Data data = this.data;
        Integer tagType = null;
        if (data != null && (entrance = data.getEntrance()) != null && (entranceContentFormat = entrance.getEntranceContentFormat()) != null) {
            entrancePit = (Data.EntrancePit) CollectionsKt___CollectionsKt.getOrNull(entranceContentFormat, i);
        } else {
            entrancePit = null;
        }
        if (!Intrinsics.areEqual(this.componentId, ChannelCID.LIVE_SQUARE.getValue())) {
            if (entrancePit != null) {
                tagType = entrancePit.getTagType();
            }
            int value = EntranceTagType.PlainText.getValue();
            if (tagType != null && tagType.intValue() == value) {
                String content = entrancePit.getContent();
                if (content != null) {
                    return content;
                }
            } else {
                int value2 = EntranceTagType.Price.getValue();
                if (tagType != null && tagType.intValue() == value2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 165);
                    sb.append(entrancePit.getContent());
                    return StringBuilderCache.release(sb);
                }
            }
        }
        return "";
    }

    public ChannelVO(Layout layout, Object obj, LogExtra logExtra, String str, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, String str8, String str9, String str10, Object obj3, String str11, String str12, Integer num, Data data, Bcm bcm, Long l) {
        this.layout = layout;
        this.extra = obj;
        this.logExtra = logExtra;
        this.componentId = str;
        this.moduleId = str2;
        this.name = str3;
        this.title = str4;
        this.subtitle = str5;
        this.icon = obj2;
        this.link = str6;
        this.resourceId = str7;
        this.bgUrl = str8;
        this.bgUrl1 = str9;
        this.bgUrl2 = str10;
        this.fgUrl = obj3;
        this.tagUrl = str11;
        this.tagUrl2 = str12;
        this.originChannelCardFIndex = num;
        this.data = data;
        this.bcm = bcm;
        this.leftTime = l;
    }
}
