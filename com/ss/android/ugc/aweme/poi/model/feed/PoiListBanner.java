package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiListBanner implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("entry")
    public final PoiCommonEntryStruct entry;

    @SerializedName("guide_url")
    public final String guideUrl;

    @SerializedName("name")
    public final String name;

    public final PoiListBanner copy(String str, String str2, String str3, PoiCommonEntryStruct poiCommonEntryStruct) {
        return new PoiListBanner(str, str2, str3, poiCommonEntryStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiListBanner)) {
            return false;
        }
        PoiListBanner poiListBanner = (PoiListBanner) obj;
        return Intrinsics.areEqual(this.name, poiListBanner.name) && Intrinsics.areEqual(this.desc, poiListBanner.desc) && Intrinsics.areEqual(this.guideUrl, poiListBanner.guideUrl) && Intrinsics.areEqual(this.entry, poiListBanner.entry);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guideUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiCommonEntryStruct poiCommonEntryStruct = this.entry;
        return iHashCode3 + (poiCommonEntryStruct != null ? poiCommonEntryStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiListBanner(name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", guideUrl=");
        sb.append(this.guideUrl);
        sb.append(", entry=");
        sb.append(this.entry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final PoiCommonEntryStruct getEntry() {
        return this.entry;
    }

    public final String getGuideUrl() {
        return this.guideUrl;
    }

    public final String getName() {
        return this.name;
    }

    public PoiListBanner() {
        this(null, null, null, null);
    }

    public PoiListBanner(String str, String str2, String str3, PoiCommonEntryStruct poiCommonEntryStruct) {
        this.name = str;
        this.desc = str2;
        this.guideUrl = str3;
        this.entry = poiCommonEntryStruct;
    }
}
