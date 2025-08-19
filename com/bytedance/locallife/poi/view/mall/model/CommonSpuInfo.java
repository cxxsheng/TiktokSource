package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommonSpuInfo implements Serializable {

    @SerializedName("icon_url")
    public final String spuIconUrl;

    @SerializedName("common_spu_info")
    public final SpuInfoCell spuInfo;

    public final CommonSpuInfo copy(SpuInfoCell spuInfoCell, String str) {
        return new CommonSpuInfo(spuInfoCell, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonSpuInfo)) {
            return false;
        }
        CommonSpuInfo commonSpuInfo = (CommonSpuInfo) obj;
        return Intrinsics.areEqual(this.spuInfo, commonSpuInfo.spuInfo) && Intrinsics.areEqual(this.spuIconUrl, commonSpuInfo.spuIconUrl);
    }

    public int hashCode() {
        SpuInfoCell spuInfoCell = this.spuInfo;
        int iHashCode = (spuInfoCell == null ? 0 : spuInfoCell.hashCode()) * 31;
        String str = this.spuIconUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonSpuInfo(spuInfo=");
        sb.append(this.spuInfo);
        sb.append(", spuIconUrl=");
        sb.append(this.spuIconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSpuIconUrl() {
        return this.spuIconUrl;
    }

    public final SpuInfoCell getSpuInfo() {
        return this.spuInfo;
    }

    public CommonSpuInfo() {
        this(null, null);
    }

    public CommonSpuInfo(SpuInfoCell spuInfoCell, String str) {
        this.spuInfo = spuInfoCell;
        this.spuIconUrl = str;
    }
}
