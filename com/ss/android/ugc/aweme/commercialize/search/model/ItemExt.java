package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemExt implements Serializable {

    @SerializedName("poi_cover_list")
    public final List<PoiCover> poiCovers;

    @SerializedName("service_icon_list")
    public final List<Icon> serviceIcon;

    public final ItemExt copy(List<PoiCover> list, List<Icon> list2) {
        return new ItemExt(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemExt)) {
            return false;
        }
        ItemExt itemExt = (ItemExt) obj;
        return Intrinsics.areEqual(this.poiCovers, itemExt.poiCovers) && Intrinsics.areEqual(this.serviceIcon, itemExt.serviceIcon);
    }

    public int hashCode() {
        List<PoiCover> list = this.poiCovers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Icon> list2 = this.serviceIcon;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemExt(poiCovers=");
        sb.append(this.poiCovers);
        sb.append(", serviceIcon=");
        sb.append(this.serviceIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PoiCover> getPoiCovers() {
        return this.poiCovers;
    }

    public final List<Icon> getServiceIcon() {
        return this.serviceIcon;
    }

    public ItemExt() {
        this(null, null);
    }

    public ItemExt(List<PoiCover> list, List<Icon> list2) {
        this.poiCovers = list;
        this.serviceIcon = list2;
    }
}
