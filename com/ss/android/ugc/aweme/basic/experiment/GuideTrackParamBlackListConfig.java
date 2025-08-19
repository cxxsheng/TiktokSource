package com.ss.android.ugc.aweme.basic.experiment;

import X.C0UOL;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class GuideTrackParamBlackListConfig {

    @SerializedName("diamond_params_keys")
    public final List<String> diamondParamsKeys;

    @SerializedName("diamond_params_values")
    public final List<String> diamondParamsValues;

    @SerializedName("feed_params_keys")
    public final List<String> feedParamsKeys;

    @SerializedName("feed_params_values")
    public final List<String> feedParamsValues;

    public final GuideTrackParamBlackListConfig copy(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        return new GuideTrackParamBlackListConfig(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideTrackParamBlackListConfig)) {
            return false;
        }
        GuideTrackParamBlackListConfig guideTrackParamBlackListConfig = (GuideTrackParamBlackListConfig) obj;
        return Intrinsics.areEqual(this.feedParamsKeys, guideTrackParamBlackListConfig.feedParamsKeys) && Intrinsics.areEqual(this.feedParamsValues, guideTrackParamBlackListConfig.feedParamsValues) && Intrinsics.areEqual(this.diamondParamsKeys, guideTrackParamBlackListConfig.diamondParamsKeys) && Intrinsics.areEqual(this.diamondParamsValues, guideTrackParamBlackListConfig.diamondParamsValues);
    }

    public int hashCode() {
        List<String> list = this.feedParamsKeys;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.feedParamsValues;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.diamondParamsKeys;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.diamondParamsValues;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final List<String> getDiamondParamsKeys() {
        return this.diamondParamsKeys;
    }

    public final List<String> getDiamondParamsValues() {
        return this.diamondParamsValues;
    }

    public final List<String> getFeedParamsKeys() {
        return this.feedParamsKeys;
    }

    public final List<String> getFeedParamsValues() {
        return this.feedParamsValues;
    }

    public GuideTrackParamBlackListConfig() {
        this(null, null, null, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FilterType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FilterType[] $VALUES;
        public static final FilterType DIAMOND;
        public static final FilterType FEED;

        public static EnumEntries<FilterType> getEntries() {
            return $ENTRIES;
        }

        public static FilterType[] values() {
            return (FilterType[]) $VALUES.clone();
        }

        static {
            FilterType filterType = new FilterType("FEED", 0);
            FEED = filterType;
            FilterType filterType2 = new FilterType("DIAMOND", 1);
            DIAMOND = filterType2;
            FilterType[] filterTypeArr = {filterType, filterType2};
            $VALUES = filterTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(filterTypeArr);
        }

        public static FilterType valueOf(String str) {
            return (FilterType) Enum.valueOf(FilterType.class, str);
        }

        public FilterType(String str, int i) {
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTrackParamBlackListConfig(feedParamsKeys=");
        sb.append(this.feedParamsKeys);
        sb.append(", feedParamsValues=");
        sb.append(this.feedParamsValues);
        sb.append(", diamondParamsKeys=");
        sb.append(this.diamondParamsKeys);
        sb.append(", diamondParamsValues=");
        sb.append(this.diamondParamsValues);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    private final Pair<List<String>, List<String>> getFilterKV(FilterType filterType) {
        int i = C0UOL.LIZ[filterType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Pair<>(this.diamondParamsKeys, this.diamondParamsValues);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new Pair<>(this.feedParamsKeys, this.feedParamsValues);
    }

    public final void filter(JSONObject orgin, FilterType filterType) {
        Intrinsics.checkNotNullParameter(orgin, "orgin");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Pair<List<String>, List<String>> filterKV = getFilterKV(filterType);
        List<String> first = filterKV.getFirst();
        List<String> second = filterKV.getSecond();
        if (first != null && second != null) {
            Iterator<String> itKeys = orgin.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = orgin.optString(next);
                if (first.contains(next) || first.contains(strOptString)) {
                    orgin.remove(next);
                }
            }
        }
    }

    public GuideTrackParamBlackListConfig(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.feedParamsKeys = list;
        this.feedParamsValues = list2;
        this.diamondParamsKeys = list3;
        this.diamondParamsValues = list4;
    }
}
