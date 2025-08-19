package com.bytedance.android.shopping.anchorv4.dto.meta;

import X.C01N8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PageMeta implements Serializable {

    @SerializedName("common_meta")
    public final CommonMeta commonMeta;

    @SerializedName("server_monitor_meta")
    public final Map<String, String> serverMonitorMeta;

    @SerializedName("sku_meta")
    public final C01N8 skuMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final PageMeta copy(CommonMeta commonMeta, LinkedTreeMap<String, Object> linkedTreeMap, C01N8 c01n8, Map<String, String> map) {
        return new PageMeta(commonMeta, linkedTreeMap, c01n8, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageMeta)) {
            return false;
        }
        PageMeta pageMeta = (PageMeta) obj;
        return Intrinsics.areEqual(this.commonMeta, pageMeta.commonMeta) && Intrinsics.areEqual(this.trackMeta, pageMeta.trackMeta) && Intrinsics.areEqual(this.skuMeta, pageMeta.skuMeta) && Intrinsics.areEqual(this.serverMonitorMeta, pageMeta.serverMonitorMeta);
    }

    public int hashCode() {
        CommonMeta commonMeta = this.commonMeta;
        int iHashCode = (commonMeta == null ? 0 : commonMeta.hashCode()) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode2 = (iHashCode + (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode())) * 31;
        C01N8 c01n8 = this.skuMeta;
        int iHashCode3 = (iHashCode2 + (c01n8 == null ? 0 : c01n8.hashCode())) * 31;
        Map<String, String> map = this.serverMonitorMeta;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageMeta(commonMeta=");
        sb.append(this.commonMeta);
        sb.append(", trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", skuMeta=");
        sb.append(this.skuMeta);
        sb.append(", serverMonitorMeta=");
        sb.append(this.serverMonitorMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommonMeta getCommonMeta() {
        return this.commonMeta;
    }

    public final Map<String, String> getServerMonitorMeta() {
        return this.serverMonitorMeta;
    }

    public final C01N8 getSkuMeta() {
        return this.skuMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public PageMeta() {
        this(null, null, null, null);
    }

    public PageMeta(CommonMeta commonMeta, LinkedTreeMap<String, Object> linkedTreeMap, C01N8 c01n8, Map<String, String> map) {
        this.commonMeta = commonMeta;
        this.trackMeta = linkedTreeMap;
        this.skuMeta = c01n8;
        this.serverMonitorMeta = map;
    }
}
