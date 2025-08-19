package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HomepageExtra {

    @SerializedName("gray_enable")
    public final Boolean grayEnable;

    @SerializedName("preload_gecko_config_list")
    public final List<PreloadGeckoConfig> preloadGeckoConfigList;

    public final HomepageExtra copy(Boolean bool, List<PreloadGeckoConfig> list) {
        return new HomepageExtra(bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomepageExtra)) {
            return false;
        }
        HomepageExtra homepageExtra = (HomepageExtra) obj;
        return Intrinsics.areEqual(this.grayEnable, homepageExtra.grayEnable) && Intrinsics.areEqual(this.preloadGeckoConfigList, homepageExtra.preloadGeckoConfigList);
    }

    public int hashCode() {
        Boolean bool = this.grayEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<PreloadGeckoConfig> list = this.preloadGeckoConfigList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageExtra(grayEnable=");
        sb.append(this.grayEnable);
        sb.append(", preloadGeckoConfigList=");
        sb.append(this.preloadGeckoConfigList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getGrayEnable() {
        return this.grayEnable;
    }

    public final List<PreloadGeckoConfig> getPreloadGeckoConfigList() {
        return this.preloadGeckoConfigList;
    }

    public HomepageExtra() {
        this(Boolean.FALSE, null);
    }

    public HomepageExtra(Boolean bool, List<PreloadGeckoConfig> list) {
        this.grayEnable = bool;
        this.preloadGeckoConfigList = list;
    }
}
