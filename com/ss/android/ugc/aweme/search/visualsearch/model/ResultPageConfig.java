package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ResultPageConfig implements Serializable {
    public final List<DeconstructEntity> guideSearchEntities;
    public final Map<String, String> requestPassThroughParams;
    public final boolean showGuideSearch;
    public final Integer targetEntityIndex;

    public final ResultPageConfig copy(boolean z, List<DeconstructEntity> list, Map<String, String> map, Integer num) {
        return new ResultPageConfig(z, list, map, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultPageConfig)) {
            return false;
        }
        ResultPageConfig resultPageConfig = (ResultPageConfig) obj;
        return this.showGuideSearch == resultPageConfig.showGuideSearch && Intrinsics.areEqual(this.guideSearchEntities, resultPageConfig.guideSearchEntities) && Intrinsics.areEqual(this.requestPassThroughParams, resultPageConfig.requestPassThroughParams) && Intrinsics.areEqual(this.targetEntityIndex, resultPageConfig.targetEntityIndex);
    }

    public int hashCode() {
        int i = (this.showGuideSearch ? 1231 : 1237) * 31;
        List<DeconstructEntity> list = this.guideSearchEntities;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.requestPassThroughParams;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.targetEntityIndex;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResultPageConfig(showGuideSearch=");
        sb.append(this.showGuideSearch);
        sb.append(", guideSearchEntities=");
        sb.append(this.guideSearchEntities);
        sb.append(", requestPassThroughParams=");
        sb.append(this.requestPassThroughParams);
        sb.append(", targetEntityIndex=");
        sb.append(this.targetEntityIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DeconstructEntity> getGuideSearchEntities() {
        return this.guideSearchEntities;
    }

    public final Map<String, String> getRequestPassThroughParams() {
        return this.requestPassThroughParams;
    }

    public final boolean getShowGuideSearch() {
        return this.showGuideSearch;
    }

    public final Integer getTargetEntityIndex() {
        return this.targetEntityIndex;
    }

    public ResultPageConfig() {
        this(false, null, null, null);
    }

    public ResultPageConfig(boolean z, List<DeconstructEntity> list, Map<String, String> map, Integer num) {
        this.showGuideSearch = z;
        this.guideSearchEntities = list;
        this.requestPassThroughParams = map;
        this.targetEntityIndex = num;
    }
}
