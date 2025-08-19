package com.bytedance.ies.ugc.aweme.dito.data;

import com.bytedance.ies.ugc.aweme.dito.utils.DitoPageAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(DitoPageAdapter.class)
/* loaded from: classes32.dex */
public final class DitoPage implements Serializable {

    @SerializedName("layout")
    public final Map<String, List<String>> layout;

    @SerializedName("nodes")
    public final Map<String, DitoNode> nodes;

    @SerializedName("pageInfo")
    public final DitoPageInfo pageInfo;

    public final DitoPage copy(DitoPageInfo ditoPageInfo, Map<String, ? extends List<String>> map, Map<String, DitoNode> map2) {
        return new DitoPage(ditoPageInfo, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoPage)) {
            return false;
        }
        DitoPage ditoPage = (DitoPage) obj;
        return Intrinsics.areEqual(this.pageInfo, ditoPage.pageInfo) && Intrinsics.areEqual(this.layout, ditoPage.layout) && Intrinsics.areEqual(this.nodes, ditoPage.nodes);
    }

    public int hashCode() {
        DitoPageInfo ditoPageInfo = this.pageInfo;
        int iHashCode = (ditoPageInfo == null ? 0 : ditoPageInfo.hashCode()) * 31;
        Map<String, List<String>> map = this.layout;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, DitoNode> map2 = this.nodes;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final Map<String, List<String>> getLayout() {
        return this.layout;
    }

    public final Map<String, DitoNode> getNodes() {
        return this.nodes;
    }

    public final DitoPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DitoPage() {
        this(null, null, null);
    }

    public final boolean hasRoot() {
        Map<String, List<String>> map = this.layout;
        if (map == null || !map.containsKey("root")) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPage(pageInfo=");
        sb.append(this.pageInfo);
        sb.append(", layout=");
        sb.append(this.layout);
        sb.append(", nodes=");
        sb.append(this.nodes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DitoPage(DitoPageInfo ditoPageInfo, Map<String, ? extends List<String>> map, Map<String, DitoNode> map2) {
        this.pageInfo = ditoPageInfo;
        this.layout = map;
        this.nodes = map2;
    }
}
