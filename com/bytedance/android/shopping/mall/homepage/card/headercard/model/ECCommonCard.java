package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCommonCard {
    public final Map<Integer, AnimItem> animItems;

    @SerializedName("coupon")
    public final Coupon4Activity coupon;

    @SerializedName("entrance_pit")
    public final ChannelVO.Data.EntrancePit entrancePit;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("live")
    public final ECLiveStruct live;

    @SerializedName("position")
    public final Integer position;

    @SerializedName("product")
    public final ECProductStruct product;

    @SerializedName("tag_url")
    public final String tagUrl;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("user")
    public final ECUserStruct user;

    @SerializedName("wysiwyg_param")
    public final WysiwygParam wysiwygParam;

    public final ECCommonCard copy(String str, WysiwygParam wysiwygParam, Integer num, ECProductStruct eCProductStruct, ECUserStruct eCUserStruct, ECLiveStruct eCLiveStruct, Coupon4Activity coupon4Activity, Integer num2, Extra extra, ChannelVO.Data.EntrancePit entrancePit, Map<Integer, AnimItem> animItems) {
        Intrinsics.checkNotNullParameter(animItems, "animItems");
        return new ECCommonCard(str, wysiwygParam, num, eCProductStruct, eCUserStruct, eCLiveStruct, coupon4Activity, num2, extra, entrancePit, animItems);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCommonCard)) {
            return false;
        }
        ECCommonCard eCCommonCard = (ECCommonCard) obj;
        return Intrinsics.areEqual(this.tagUrl, eCCommonCard.tagUrl) && Intrinsics.areEqual(this.wysiwygParam, eCCommonCard.wysiwygParam) && Intrinsics.areEqual(this.type, eCCommonCard.type) && Intrinsics.areEqual(this.product, eCCommonCard.product) && Intrinsics.areEqual(this.user, eCCommonCard.user) && Intrinsics.areEqual(this.live, eCCommonCard.live) && Intrinsics.areEqual(this.coupon, eCCommonCard.coupon) && Intrinsics.areEqual(this.position, eCCommonCard.position) && Intrinsics.areEqual(this.extra, eCCommonCard.extra) && Intrinsics.areEqual(this.entrancePit, eCCommonCard.entrancePit) && Intrinsics.areEqual(this.animItems, eCCommonCard.animItems);
    }

    public int hashCode() {
        String str = this.tagUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        WysiwygParam wysiwygParam = this.wysiwygParam;
        int iHashCode2 = (iHashCode + (wysiwygParam == null ? 0 : wysiwygParam.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ECProductStruct eCProductStruct = this.product;
        int iHashCode4 = (iHashCode3 + (eCProductStruct == null ? 0 : eCProductStruct.hashCode())) * 31;
        ECUserStruct eCUserStruct = this.user;
        int iHashCode5 = (iHashCode4 + (eCUserStruct == null ? 0 : eCUserStruct.hashCode())) * 31;
        ECLiveStruct eCLiveStruct = this.live;
        int iHashCode6 = (iHashCode5 + (eCLiveStruct == null ? 0 : eCLiveStruct.hashCode())) * 31;
        Coupon4Activity coupon4Activity = this.coupon;
        int iHashCode7 = (iHashCode6 + (coupon4Activity == null ? 0 : coupon4Activity.hashCode())) * 31;
        Integer num2 = this.position;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode9 = (iHashCode8 + (extra == null ? 0 : extra.hashCode())) * 31;
        ChannelVO.Data.EntrancePit entrancePit = this.entrancePit;
        return ((iHashCode9 + (entrancePit != null ? entrancePit.hashCode() : 0)) * 31) + this.animItems.hashCode();
    }

    public String toString() {
        return "ECCommonCard(tagUrl=" + this.tagUrl + ", wysiwygParam=" + this.wysiwygParam + ", type=" + this.type + ", product=" + this.product + ", user=" + this.user + ", live=" + this.live + ", coupon=" + this.coupon + ", position=" + this.position + ", extra=" + this.extra + ", entrancePit=" + this.entrancePit + ", animItems=" + this.animItems + ')';
    }

    public static final class AnimItem {
        public final Long delayTime;
        public final Integer idx;
        public final String imageUrl;
        public final Long interval;
        public final String pictureType;
        public final Integer subIdx;
        public final String tagContent;
        public final Integer tagType;
        public final Long times;

        public final AnimItem copy(Integer num, String str, String str2, Integer num2, Integer num3, String str3, Long l, Long l2, Long l3) {
            return new AnimItem(num, str, str2, num2, num3, str3, l, l2, l3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimItem)) {
                return false;
            }
            AnimItem animItem = (AnimItem) obj;
            return Intrinsics.areEqual(this.tagType, animItem.tagType) && Intrinsics.areEqual(this.tagContent, animItem.tagContent) && Intrinsics.areEqual(this.imageUrl, animItem.imageUrl) && Intrinsics.areEqual(this.idx, animItem.idx) && Intrinsics.areEqual(this.subIdx, animItem.subIdx) && Intrinsics.areEqual(this.pictureType, animItem.pictureType) && Intrinsics.areEqual(this.delayTime, animItem.delayTime) && Intrinsics.areEqual(this.interval, animItem.interval) && Intrinsics.areEqual(this.times, animItem.times);
        }

        public int hashCode() {
            Integer num = this.tagType;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.tagContent;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imageUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.idx;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.subIdx;
            int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str3 = this.pictureType;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l = this.delayTime;
            int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.interval;
            int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.times;
            return iHashCode8 + (l3 != null ? l3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnimItem(tagType=");
            sb.append(this.tagType);
            sb.append(", tagContent=");
            sb.append(this.tagContent);
            sb.append(", imageUrl=");
            sb.append(this.imageUrl);
            sb.append(", idx=");
            sb.append(this.idx);
            sb.append(", subIdx=");
            sb.append(this.subIdx);
            sb.append(", pictureType=");
            sb.append(this.pictureType);
            sb.append(", delayTime=");
            sb.append(this.delayTime);
            sb.append(", interval=");
            sb.append(this.interval);
            sb.append(", times=");
            sb.append(this.times);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Long getDelayTime() {
            return this.delayTime;
        }

        public final Integer getIdx() {
            return this.idx;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final Long getInterval() {
            return this.interval;
        }

        public final String getPictureType() {
            return this.pictureType;
        }

        public final Integer getSubIdx() {
            return this.subIdx;
        }

        public final String getTagContent() {
            return this.tagContent;
        }

        public final Integer getTagType() {
            return this.tagType;
        }

        public final Long getTimes() {
            return this.times;
        }

        public AnimItem() {
            this(null, null, null, null, null, null, null, null, null);
        }

        public AnimItem(Integer num, String str, String str2, Integer num2, Integer num3, String str3, Long l, Long l2, Long l3) {
            this.tagType = num;
            this.tagContent = str;
            this.imageUrl = str2;
            this.idx = num2;
            this.subIdx = num3;
            this.pictureType = str3;
            this.delayTime = l;
            this.interval = l2;
            this.times = l3;
        }
    }

    public static final class Extra {

        @SerializedName("recommend_info")
        public final String recommendInfo;

        public final Extra copy(String str) {
            return new Extra(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Extra) && Intrinsics.areEqual(this.recommendInfo, ((Extra) obj).recommendInfo);
        }

        public int hashCode() {
            String str = this.recommendInfo;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Extra(recommendInfo=");
            sb.append(this.recommendInfo);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getRecommendInfo() {
            return this.recommendInfo;
        }

        public Extra() {
            this(null);
        }

        public Extra(String str) {
            this.recommendInfo = str;
        }
    }

    public final Map<Integer, AnimItem> getAnimItems() {
        return this.animItems;
    }

    public final Coupon4Activity getCoupon() {
        return this.coupon;
    }

    public final ChannelVO.Data.EntrancePit getEntrancePit() {
        return this.entrancePit;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final ECLiveStruct getLive() {
        return this.live;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final ECProductStruct getProduct() {
        return this.product;
    }

    public final String getTagUrl() {
        return this.tagUrl;
    }

    public final Integer getType() {
        return this.type;
    }

    public final ECUserStruct getUser() {
        return this.user;
    }

    public final WysiwygParam getWysiwygParam() {
        return this.wysiwygParam;
    }

    public final String recommendFromItem() {
        String recommendInfo;
        String recommendInfo2;
        ECProductStruct eCProductStruct = this.product;
        if (eCProductStruct == null || (recommendInfo2 = eCProductStruct.getRecommendInfo()) == null || recommendInfo2.length() == 0) {
            Extra extra = this.extra;
            if (extra == null || (recommendInfo = extra.getRecommendInfo()) == null) {
                return "";
            }
            return recommendInfo;
        }
        return recommendInfo2;
    }

    public ECCommonCard() {
        this(null, null, null, null, null, null, null, null, null, null, new LinkedHashMap());
    }

    public ECCommonCard(String str, WysiwygParam wysiwygParam, Integer num, ECProductStruct eCProductStruct, ECUserStruct eCUserStruct, ECLiveStruct eCLiveStruct, Coupon4Activity coupon4Activity, Integer num2, Extra extra, ChannelVO.Data.EntrancePit entrancePit, Map<Integer, AnimItem> animItems) {
        Intrinsics.checkNotNullParameter(animItems, "animItems");
        this.tagUrl = str;
        this.wysiwygParam = wysiwygParam;
        this.type = num;
        this.product = eCProductStruct;
        this.user = eCUserStruct;
        this.live = eCLiveStruct;
        this.coupon = coupon4Activity;
        this.position = num2;
        this.extra = extra;
        this.entrancePit = entrancePit;
        this.animItems = animItems;
    }
}
