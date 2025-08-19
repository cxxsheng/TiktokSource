package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchSequenceConfigData {

    @SerializedName("cross_session")
    public final int crossSession;

    @SerializedName("custom")
    public final String[] customFeatureList;
    public final boolean enable;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String[] extraFeatureList;

    @SerializedName("feature_list")
    public final String[] featureList;

    @SerializedName("filter")
    public final Map<String, String[]> filter;

    @SerializedName("feature_sequence_length")
    public final int maxLength;

    @SerializedName("name")
    public final String name;

    @SerializedName("order")
    public int order;

    public final SearchSequenceConfigData copy(boolean z, String name, int i, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatureList, "customFeatureList");
        Intrinsics.checkNotNullParameter(extraFeatureList, "extraFeatureList");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        return new SearchSequenceConfigData(z, name, i, filter, customFeatureList, extraFeatureList, featureList, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSequenceConfigData)) {
            return false;
        }
        SearchSequenceConfigData searchSequenceConfigData = (SearchSequenceConfigData) obj;
        return this.enable == searchSequenceConfigData.enable && Intrinsics.areEqual(this.name, searchSequenceConfigData.name) && this.maxLength == searchSequenceConfigData.maxLength && Intrinsics.areEqual(this.filter, searchSequenceConfigData.filter) && Intrinsics.areEqual(this.customFeatureList, searchSequenceConfigData.customFeatureList) && Intrinsics.areEqual(this.extraFeatureList, searchSequenceConfigData.extraFeatureList) && Intrinsics.areEqual(this.featureList, searchSequenceConfigData.featureList) && this.crossSession == searchSequenceConfigData.crossSession && this.order == searchSequenceConfigData.order;
    }

    public int hashCode() {
        return ((((((((((((((((this.enable ? 1231 : 1237) * 31) + this.name.hashCode()) * 31) + this.maxLength) * 31) + this.filter.hashCode()) * 31) + Arrays.hashCode(this.customFeatureList)) * 31) + Arrays.hashCode(this.extraFeatureList)) * 31) + Arrays.hashCode(this.featureList)) * 31) + this.crossSession) * 31) + this.order;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSequenceConfigData(enable=");
        sb.append(this.enable);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", maxLength=");
        sb.append(this.maxLength);
        sb.append(", filter=");
        sb.append(this.filter);
        sb.append(", customFeatureList=");
        sb.append(Arrays.toString(this.customFeatureList));
        sb.append(", extraFeatureList=");
        sb.append(Arrays.toString(this.extraFeatureList));
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.featureList));
        sb.append(", crossSession=");
        sb.append(this.crossSession);
        sb.append(", order=");
        sb.append(this.order);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCrossSession() {
        return this.crossSession;
    }

    public final String[] getCustomFeatureList() {
        return this.customFeatureList;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String[] getExtraFeatureList() {
        return this.extraFeatureList;
    }

    public final String[] getFeatureList() {
        return this.featureList;
    }

    public final Map<String, String[]> getFilter() {
        return this.filter;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public SearchSequenceConfigData() {
        this(false, "zc_search_feature_sequence", 12, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"general_search", "search_result", "search_experience"}), TuplesKt.to("enter", new String[0])), new String[]{"search", "channel"}, new String[]{"v_t", "user_act", "tuji_act", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "comment_list", "tuji_st"}, new String[0], 0, 0);
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public SearchSequenceConfigData(boolean z, String name, int i, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatureList, "customFeatureList");
        Intrinsics.checkNotNullParameter(extraFeatureList, "extraFeatureList");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.enable = z;
        this.name = name;
        this.maxLength = i;
        this.filter = filter;
        this.customFeatureList = customFeatureList;
        this.extraFeatureList = extraFeatureList;
        this.featureList = featureList;
        this.crossSession = i2;
        this.order = i3;
    }
}
