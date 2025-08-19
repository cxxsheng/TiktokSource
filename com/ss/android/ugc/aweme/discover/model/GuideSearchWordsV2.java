package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GuideSearchWordsV2 implements Serializable {

    @SerializedName("activity_atmosphere")
    public final GsActivityAtmosphere activityAtmosphere;

    @SerializedName("card_style")
    public final Integer cardStyle;

    @SerializedName("tabs")
    public final List<GsTab> tabs;

    @SerializedName("type")
    public final Integer type;

    public final GuideSearchWordsV2 copy(Integer num, List<GsTab> list, Integer num2, GsActivityAtmosphere gsActivityAtmosphere) {
        return new GuideSearchWordsV2(num, list, num2, gsActivityAtmosphere);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideSearchWordsV2)) {
            return false;
        }
        GuideSearchWordsV2 guideSearchWordsV2 = (GuideSearchWordsV2) obj;
        return Intrinsics.areEqual(this.type, guideSearchWordsV2.type) && Intrinsics.areEqual(this.tabs, guideSearchWordsV2.tabs) && Intrinsics.areEqual(this.cardStyle, guideSearchWordsV2.cardStyle) && Intrinsics.areEqual(this.activityAtmosphere, guideSearchWordsV2.activityAtmosphere);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<GsTab> list = this.tabs;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.cardStyle;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        GsActivityAtmosphere gsActivityAtmosphere = this.activityAtmosphere;
        return iHashCode3 + (gsActivityAtmosphere != null ? gsActivityAtmosphere.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideSearchWordsV2(type=");
        sb.append(this.type);
        sb.append(", tabs=");
        sb.append(this.tabs);
        sb.append(", cardStyle=");
        sb.append(this.cardStyle);
        sb.append(", activityAtmosphere=");
        sb.append(this.activityAtmosphere);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GsActivityAtmosphere getActivityAtmosphere() {
        return this.activityAtmosphere;
    }

    public final Integer getCardStyle() {
        return this.cardStyle;
    }

    public final List<GsTab> getTabs() {
        return this.tabs;
    }

    public final Integer getType() {
        return this.type;
    }

    public GuideSearchWordsV2() {
        this(null, null, null, null);
    }

    public GuideSearchWordsV2(Integer num, List<GsTab> list, Integer num2, GsActivityAtmosphere gsActivityAtmosphere) {
        this.type = num;
        this.tabs = list;
        this.cardStyle = num2;
        this.activityAtmosphere = gsActivityAtmosphere;
    }
}
