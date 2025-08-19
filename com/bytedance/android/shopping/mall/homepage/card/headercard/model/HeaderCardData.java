package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.legou.NewerOneOff;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HeaderCardData {

    @SerializedName("activity_list_ec_perf")
    public final List<String> activityListECPerf;

    @SerializedName("bff_ecom_scene_id")
    public final String bffEcomSceneId;

    @SerializedName("btm_data")
    public final BtmData btmData;

    @SerializedName("channel_cards")
    public final ChannelCards channelCards;

    @SerializedName("cycle_activity")
    public final List<ChannelVO> cycleActivityList;

    @SerializedName("middle_area")
    public final MiddleArea middleArea;

    @SerializedName("newer_one_off")
    public final NewerOneOff newerOneOff;

    @SerializedName("search_cart")
    public final ToolVO searchCart;

    @SerializedName("tool_list_ec_perf")
    public final List<String> tooListECPerf;

    @SerializedName("tool_list")
    public final ToolList toolList;

    public final HeaderCardData copy(ToolList toolList, ToolVO toolVO, ChannelCards channelCards, MiddleArea middleArea, String str, List<String> list, List<String> list2, BtmData btmData, List<ChannelVO> list3, NewerOneOff newerOneOff) {
        return new HeaderCardData(toolList, toolVO, channelCards, middleArea, str, list, list2, btmData, list3, newerOneOff);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderCardData)) {
            return false;
        }
        HeaderCardData headerCardData = (HeaderCardData) obj;
        return Intrinsics.areEqual(this.toolList, headerCardData.toolList) && Intrinsics.areEqual(this.searchCart, headerCardData.searchCart) && Intrinsics.areEqual(this.channelCards, headerCardData.channelCards) && Intrinsics.areEqual(this.middleArea, headerCardData.middleArea) && Intrinsics.areEqual(this.bffEcomSceneId, headerCardData.bffEcomSceneId) && Intrinsics.areEqual(this.activityListECPerf, headerCardData.activityListECPerf) && Intrinsics.areEqual(this.tooListECPerf, headerCardData.tooListECPerf) && Intrinsics.areEqual(this.btmData, headerCardData.btmData) && Intrinsics.areEqual(this.cycleActivityList, headerCardData.cycleActivityList) && Intrinsics.areEqual(this.newerOneOff, headerCardData.newerOneOff);
    }

    public int hashCode() {
        ToolList toolList = this.toolList;
        int iHashCode = (toolList == null ? 0 : toolList.hashCode()) * 31;
        ToolVO toolVO = this.searchCart;
        int iHashCode2 = (iHashCode + (toolVO == null ? 0 : toolVO.hashCode())) * 31;
        ChannelCards channelCards = this.channelCards;
        int iHashCode3 = (iHashCode2 + (channelCards == null ? 0 : channelCards.hashCode())) * 31;
        MiddleArea middleArea = this.middleArea;
        int iHashCode4 = (iHashCode3 + (middleArea == null ? 0 : middleArea.hashCode())) * 31;
        String str = this.bffEcomSceneId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.activityListECPerf;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.tooListECPerf;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        BtmData btmData = this.btmData;
        int iHashCode8 = (iHashCode7 + (btmData == null ? 0 : btmData.hashCode())) * 31;
        List<ChannelVO> list3 = this.cycleActivityList;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        NewerOneOff newerOneOff = this.newerOneOff;
        return iHashCode9 + (newerOneOff != null ? newerOneOff.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderCardData(toolList=");
        sb.append(this.toolList);
        sb.append(", searchCart=");
        sb.append(this.searchCart);
        sb.append(", channelCards=");
        sb.append(this.channelCards);
        sb.append(", middleArea=");
        sb.append(this.middleArea);
        sb.append(", bffEcomSceneId=");
        sb.append(this.bffEcomSceneId);
        sb.append(", activityListECPerf=");
        sb.append(this.activityListECPerf);
        sb.append(", tooListECPerf=");
        sb.append(this.tooListECPerf);
        sb.append(", btmData=");
        sb.append(this.btmData);
        sb.append(", cycleActivityList=");
        sb.append(this.cycleActivityList);
        sb.append(", newerOneOff=");
        sb.append(this.newerOneOff);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class ChannelCards {

        @SerializedName("btm")
        public final BtmData btmData;

        @SerializedName("cards")
        public final List<List<ChannelVO>> data;

        public final ChannelCards copy(List<? extends List<ChannelVO>> list, BtmData btmData) {
            return new ChannelCards(list, btmData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChannelCards)) {
                return false;
            }
            ChannelCards channelCards = (ChannelCards) obj;
            return Intrinsics.areEqual(this.data, channelCards.data) && Intrinsics.areEqual(this.btmData, channelCards.btmData);
        }

        public int hashCode() {
            List<List<ChannelVO>> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            BtmData btmData = this.btmData;
            return iHashCode + (btmData != null ? btmData.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChannelCards(data=");
            sb.append(this.data);
            sb.append(", btmData=");
            sb.append(this.btmData);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final BtmData getBtmData() {
            return this.btmData;
        }

        public final List<List<ChannelVO>> getData() {
            return this.data;
        }

        public ChannelCards() {
            this(null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ChannelCards(List<? extends List<ChannelVO>> list, BtmData btmData) {
            this.data = list;
            this.btmData = btmData;
        }
    }

    public static final class MiddleArea {

        @SerializedName("activity_list")
        public final ChannelCards activityList;

        public final MiddleArea copy(ChannelCards channelCards) {
            return new MiddleArea(channelCards);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MiddleArea) && Intrinsics.areEqual(this.activityList, ((MiddleArea) obj).activityList);
        }

        public int hashCode() {
            ChannelCards channelCards = this.activityList;
            if (channelCards == null) {
                return 0;
            }
            return channelCards.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiddleArea(activityList=");
            sb.append(this.activityList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ChannelCards getActivityList() {
            return this.activityList;
        }

        public MiddleArea() {
            this(null);
        }

        public MiddleArea(ChannelCards channelCards) {
            this.activityList = channelCards;
        }
    }

    public static final class ToolList {

        @SerializedName("data")
        public final List<ToolVO> data;

        public final ToolList copy(List<ToolVO> list) {
            return new ToolList(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ToolList) && Intrinsics.areEqual(this.data, ((ToolList) obj).data);
        }

        public int hashCode() {
            List<ToolVO> list = this.data;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ToolList(data=");
            sb.append(this.data);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<ToolVO> getData() {
            return this.data;
        }

        public ToolList() {
            this(null);
        }

        public ToolList(List<ToolVO> list) {
            this.data = list;
        }
    }

    public final List<String> getActivityListECPerf() {
        return this.activityListECPerf;
    }

    public final String getBffEcomSceneId() {
        return this.bffEcomSceneId;
    }

    public final BtmData getBtmData() {
        return this.btmData;
    }

    public final ChannelCards getChannelCards() {
        return this.channelCards;
    }

    public final List<ChannelVO> getCycleActivityList() {
        return this.cycleActivityList;
    }

    public final MiddleArea getMiddleArea() {
        return this.middleArea;
    }

    public final NewerOneOff getNewerOneOff() {
        return this.newerOneOff;
    }

    public final ToolVO getSearchCart() {
        return this.searchCart;
    }

    public final List<String> getTooListECPerf() {
        return this.tooListECPerf;
    }

    public final ToolList getToolList() {
        return this.toolList;
    }

    public HeaderCardData() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public HeaderCardData(ToolList toolList, ToolVO toolVO, ChannelCards channelCards, MiddleArea middleArea, String str, List<String> list, List<String> list2, BtmData btmData, List<ChannelVO> list3, NewerOneOff newerOneOff) {
        this.toolList = toolList;
        this.searchCart = toolVO;
        this.channelCards = channelCards;
        this.middleArea = middleArea;
        this.bffEcomSceneId = str;
        this.activityListECPerf = list;
        this.tooListECPerf = list2;
        this.btmData = btmData;
        this.cycleActivityList = list3;
        this.newerOneOff = newerOneOff;
    }
}
