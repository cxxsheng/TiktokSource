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
public final class GraphicsFeedSequenceConfigData {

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

    public final GraphicsFeedSequenceConfigData copy(boolean z, String name, int i, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(customFeatureList, "customFeatureList");
        Intrinsics.checkNotNullParameter(extraFeatureList, "extraFeatureList");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        return new GraphicsFeedSequenceConfigData(z, name, i, filter, customFeatureList, extraFeatureList, featureList, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsFeedSequenceConfigData)) {
            return false;
        }
        GraphicsFeedSequenceConfigData graphicsFeedSequenceConfigData = (GraphicsFeedSequenceConfigData) obj;
        return this.enable == graphicsFeedSequenceConfigData.enable && Intrinsics.areEqual(this.name, graphicsFeedSequenceConfigData.name) && this.maxLength == graphicsFeedSequenceConfigData.maxLength && Intrinsics.areEqual(this.filter, graphicsFeedSequenceConfigData.filter) && Intrinsics.areEqual(this.customFeatureList, graphicsFeedSequenceConfigData.customFeatureList) && Intrinsics.areEqual(this.extraFeatureList, graphicsFeedSequenceConfigData.extraFeatureList) && Intrinsics.areEqual(this.featureList, graphicsFeedSequenceConfigData.featureList) && this.crossSession == graphicsFeedSequenceConfigData.crossSession && this.order == graphicsFeedSequenceConfigData.order;
    }

    public int hashCode() {
        return ((((((((((((((((this.enable ? 1231 : 1237) * 31) + this.name.hashCode()) * 31) + this.maxLength) * 31) + this.filter.hashCode()) * 31) + Arrays.hashCode(this.customFeatureList)) * 31) + Arrays.hashCode(this.extraFeatureList)) * 31) + Arrays.hashCode(this.featureList)) * 31) + this.crossSession) * 31) + this.order;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GraphicsFeedSequenceConfigData(enable=");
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

    public GraphicsFeedSequenceConfigData() {
        this(false, "tuji_feed_feature_sequence", 15, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"}), TuplesKt.to("aweme_type", new String[]{"68", "122", "137"})), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next", "comment_act_for_item"}, new String[]{"v_t", "user_act", "tuji_act", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "comment_list", "tuji_st"}, new String[0], 0, 0);
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public GraphicsFeedSequenceConfigData(boolean z, String name, int i, Map<String, String[]> filter, String[] customFeatureList, String[] extraFeatureList, String[] featureList, int i2, int i3) {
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
