package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchBcmEnterFromSecondData {

    @SerializedName("black_enter_from")
    public final List<String> blackEnterFrom;

    @SerializedName("black_list")
    public final List<String> blackList;

    @SerializedName("second_from_pattern")
    public final List<String> secondFromPattern;

    @SerializedName("step_num")
    public final int stepNum;

    @SerializedName("white_list")
    public final List<SearchBcmEnterFromSecondConfig> whiteList;

    public final SearchBcmEnterFromSecondData copy(int i, List<SearchBcmEnterFromSecondConfig> list, List<String> list2, List<String> list3, List<String> list4) {
        return new SearchBcmEnterFromSecondData(i, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBcmEnterFromSecondData)) {
            return false;
        }
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) obj;
        return this.stepNum == searchBcmEnterFromSecondData.stepNum && Intrinsics.areEqual(this.whiteList, searchBcmEnterFromSecondData.whiteList) && Intrinsics.areEqual(this.blackList, searchBcmEnterFromSecondData.blackList) && Intrinsics.areEqual(this.blackEnterFrom, searchBcmEnterFromSecondData.blackEnterFrom) && Intrinsics.areEqual(this.secondFromPattern, searchBcmEnterFromSecondData.secondFromPattern);
    }

    public int hashCode() {
        int i = this.stepNum * 31;
        List<SearchBcmEnterFromSecondConfig> list = this.whiteList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.blackList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.blackEnterFrom;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.secondFromPattern;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBcmEnterFromSecondData(stepNum=");
        sb.append(this.stepNum);
        sb.append(", whiteList=");
        sb.append(this.whiteList);
        sb.append(", blackList=");
        sb.append(this.blackList);
        sb.append(", blackEnterFrom=");
        sb.append(this.blackEnterFrom);
        sb.append(", secondFromPattern=");
        sb.append(this.secondFromPattern);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBlackEnterFrom() {
        return this.blackEnterFrom;
    }

    public final List<String> getBlackList() {
        return this.blackList;
    }

    public final List<String> getSecondFromPattern() {
        return this.secondFromPattern;
    }

    public final int getStepNum() {
        return this.stepNum;
    }

    public final List<SearchBcmEnterFromSecondConfig> getWhiteList() {
        return this.whiteList;
    }

    public SearchBcmEnterFromSecondData() {
        this(0, null, null, null, null);
    }

    public SearchBcmEnterFromSecondData(int i, List<SearchBcmEnterFromSecondConfig> list, List<String> list2, List<String> list3, List<String> list4) {
        this.stepNum = i;
        this.whiteList = list;
        this.blackList = list2;
        this.blackEnterFrom = list3;
        this.secondFromPattern = list4;
    }
}
