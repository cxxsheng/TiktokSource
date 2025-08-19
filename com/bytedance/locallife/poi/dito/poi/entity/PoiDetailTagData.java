package com.bytedance.locallife.poi.dito.poi.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiDetailTagData implements Serializable {

    @SerializedName("option_key")
    public final String optionKey;

    @SerializedName("tags")
    public final List<PoiTag> poiTagDataList;

    @SerializedName("selected_tab_id")
    public final String selectedTabId;

    public final PoiDetailTagData copy(String str, List<PoiTag> list, String str2) {
        return new PoiDetailTagData(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDetailTagData)) {
            return false;
        }
        PoiDetailTagData poiDetailTagData = (PoiDetailTagData) obj;
        return Intrinsics.areEqual(this.optionKey, poiDetailTagData.optionKey) && Intrinsics.areEqual(this.poiTagDataList, poiDetailTagData.poiTagDataList) && Intrinsics.areEqual(this.selectedTabId, poiDetailTagData.selectedTabId);
    }

    public int hashCode() {
        String str = this.optionKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PoiTag> list = this.poiTagDataList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.selectedTabId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailTagData(optionKey=");
        sb.append(this.optionKey);
        sb.append(", poiTagDataList=");
        sb.append(this.poiTagDataList);
        sb.append(", selectedTabId=");
        sb.append(this.selectedTabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOptionKey() {
        return this.optionKey;
    }

    public final List<PoiTag> getPoiTagDataList() {
        return this.poiTagDataList;
    }

    public final String getSelectedTabId() {
        return this.selectedTabId;
    }

    public PoiDetailTagData() {
        this(null, null, null);
    }

    public PoiDetailTagData(String str, List<PoiTag> list, String str2) {
        this.optionKey = str;
        this.poiTagDataList = list;
        this.selectedTabId = str2;
    }
}
