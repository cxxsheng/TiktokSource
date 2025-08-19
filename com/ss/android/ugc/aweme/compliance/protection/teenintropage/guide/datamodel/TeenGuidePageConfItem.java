package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.datamodel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenGuidePageConfItem {

    @SerializedName("intro_title")
    public final String introTitle;

    @SerializedName("recommend_list")
    public final List<TeenGuidePageRecommendItem> recommendList;

    @SerializedName("age_scope_info")
    public final TeenGuidePageAgeScopeInfoItem teenAgeScopeInfo;

    public final TeenGuidePageConfItem copy(TeenGuidePageAgeScopeInfoItem teenGuidePageAgeScopeInfoItem, String str, List<TeenGuidePageRecommendItem> list) {
        return new TeenGuidePageConfItem(teenGuidePageAgeScopeInfoItem, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenGuidePageConfItem)) {
            return false;
        }
        TeenGuidePageConfItem teenGuidePageConfItem = (TeenGuidePageConfItem) obj;
        return Intrinsics.areEqual(this.teenAgeScopeInfo, teenGuidePageConfItem.teenAgeScopeInfo) && Intrinsics.areEqual(this.introTitle, teenGuidePageConfItem.introTitle) && Intrinsics.areEqual(this.recommendList, teenGuidePageConfItem.recommendList);
    }

    public int hashCode() {
        TeenGuidePageAgeScopeInfoItem teenGuidePageAgeScopeInfoItem = this.teenAgeScopeInfo;
        int iHashCode = (teenGuidePageAgeScopeInfoItem == null ? 0 : teenGuidePageAgeScopeInfoItem.hashCode()) * 31;
        String str = this.introTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TeenGuidePageRecommendItem> list = this.recommendList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenGuidePageConfItem(teenAgeScopeInfo=");
        sb.append(this.teenAgeScopeInfo);
        sb.append(", introTitle=");
        sb.append(this.introTitle);
        sb.append(", recommendList=");
        sb.append(this.recommendList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIntroTitle() {
        return this.introTitle;
    }

    public final List<TeenGuidePageRecommendItem> getRecommendList() {
        return this.recommendList;
    }

    public final TeenGuidePageAgeScopeInfoItem getTeenAgeScopeInfo() {
        return this.teenAgeScopeInfo;
    }

    public TeenGuidePageConfItem() {
        this(null, "", null);
    }

    public TeenGuidePageConfItem(TeenGuidePageAgeScopeInfoItem teenGuidePageAgeScopeInfoItem, String str, List<TeenGuidePageRecommendItem> list) {
        this.teenAgeScopeInfo = teenGuidePageAgeScopeInfoItem;
        this.introTitle = str;
        this.recommendList = list;
    }
}
