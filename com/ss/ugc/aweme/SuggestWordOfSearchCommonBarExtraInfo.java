package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SuggestWordOfSearchCommonBarExtraInfo implements Serializable {

    @SerializedName("auto_switch_level")
    public final int allowAutoSwitchAfterSearch;

    @SerializedName("gold_priority_show")
    public Integer goldPriorityShow;

    @SerializedName("hide_words")
    public String hideWords;

    @SerializedName("is_brand_query")
    public int isBrandQuery;

    @SerializedName("multi_intention")
    public final int multiIntention;

    @SerializedName("resp_from")
    public final String respFrom;

    @SerializedName("switch_start_ts")
    public final List<Integer> switchStartTs;

    public final SuggestWordOfSearchCommonBarExtraInfo copy(String str, Integer num, int i, String str2, int i2, List<Integer> list, int i3) {
        return new SuggestWordOfSearchCommonBarExtraInfo(str, num, i, str2, i2, list, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestWordOfSearchCommonBarExtraInfo)) {
            return false;
        }
        SuggestWordOfSearchCommonBarExtraInfo suggestWordOfSearchCommonBarExtraInfo = (SuggestWordOfSearchCommonBarExtraInfo) obj;
        return Intrinsics.areEqual(this.hideWords, suggestWordOfSearchCommonBarExtraInfo.hideWords) && Intrinsics.areEqual(this.goldPriorityShow, suggestWordOfSearchCommonBarExtraInfo.goldPriorityShow) && this.isBrandQuery == suggestWordOfSearchCommonBarExtraInfo.isBrandQuery && Intrinsics.areEqual(this.respFrom, suggestWordOfSearchCommonBarExtraInfo.respFrom) && this.multiIntention == suggestWordOfSearchCommonBarExtraInfo.multiIntention && Intrinsics.areEqual(this.switchStartTs, suggestWordOfSearchCommonBarExtraInfo.switchStartTs) && this.allowAutoSwitchAfterSearch == suggestWordOfSearchCommonBarExtraInfo.allowAutoSwitchAfterSearch;
    }

    public int hashCode() {
        String str = this.hideWords;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.goldPriorityShow;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.isBrandQuery) * 31;
        String str2 = this.respFrom;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.multiIntention) * 31;
        List<Integer> list = this.switchStartTs;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.allowAutoSwitchAfterSearch;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestWordOfSearchCommonBarExtraInfo(hideWords=");
        sb.append(this.hideWords);
        sb.append(", goldPriorityShow=");
        sb.append(this.goldPriorityShow);
        sb.append(", isBrandQuery=");
        sb.append(this.isBrandQuery);
        sb.append(", respFrom=");
        sb.append(this.respFrom);
        sb.append(", multiIntention=");
        sb.append(this.multiIntention);
        sb.append(", switchStartTs=");
        sb.append(this.switchStartTs);
        sb.append(", allowAutoSwitchAfterSearch=");
        sb.append(this.allowAutoSwitchAfterSearch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAllowAutoSwitchAfterSearch() {
        return this.allowAutoSwitchAfterSearch;
    }

    public final Integer getGoldPriorityShow() {
        return this.goldPriorityShow;
    }

    public final String getHideWords() {
        return this.hideWords;
    }

    public final int getMultiIntention() {
        return this.multiIntention;
    }

    public final String getRespFrom() {
        return this.respFrom;
    }

    public final List<Integer> getSwitchStartTs() {
        return this.switchStartTs;
    }

    public final int isBrandQuery() {
        return this.isBrandQuery;
    }

    public SuggestWordOfSearchCommonBarExtraInfo() {
        this(null, 0, 0, null, 0, null, 0);
    }

    public final void setBrandQuery(int i) {
        this.isBrandQuery = i;
    }

    public final void setGoldPriorityShow(Integer num) {
        this.goldPriorityShow = num;
    }

    public final void setHideWords(String str) {
        this.hideWords = str;
    }

    public SuggestWordOfSearchCommonBarExtraInfo(String str, Integer num, int i, String str2, int i2, List<Integer> list, int i3) {
        this.hideWords = str;
        this.goldPriorityShow = num;
        this.isBrandQuery = i;
        this.respFrom = str2;
        this.multiIntention = i2;
        this.switchStartTs = list;
        this.allowAutoSwitchAfterSearch = i3;
    }
}
