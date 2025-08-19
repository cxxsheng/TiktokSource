package com.bytedance.locallife.poi.dito.poi.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiTag implements Serializable {

    @SerializedName("count")
    public final int count;

    @SerializedName("display_text")
    public final String displayText;

    @SerializedName("option_type")
    public final int optionType;

    @SerializedName("poi_backend_type")
    public final String poiBackendType;

    @SerializedName("selected_image")
    public final String selectedImage;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("unselected_image")
    public final String unSelectedImage;

    public final PoiTag copy(String str, int i, int i2, String str2, String str3, String str4, String str5) {
        return new PoiTag(str, i, i2, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTag)) {
            return false;
        }
        PoiTag poiTag = (PoiTag) obj;
        return Intrinsics.areEqual(this.displayText, poiTag.displayText) && this.count == poiTag.count && this.optionType == poiTag.optionType && Intrinsics.areEqual(this.poiBackendType, poiTag.poiBackendType) && Intrinsics.areEqual(this.unSelectedImage, poiTag.unSelectedImage) && Intrinsics.areEqual(this.selectedImage, poiTag.selectedImage) && Intrinsics.areEqual(this.tabId, poiTag.tabId);
    }

    public int hashCode() {
        String str = this.displayText;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.count) * 31) + this.optionType) * 31;
        String str2 = this.poiBackendType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unSelectedImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectedImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tabId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTag(displayText=");
        sb.append(this.displayText);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", optionType=");
        sb.append(this.optionType);
        sb.append(", poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(", unSelectedImage=");
        sb.append(this.unSelectedImage);
        sb.append(", selectedImage=");
        sb.append(this.selectedImage);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final int getOptionType() {
        return this.optionType;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getSelectedImage() {
        return this.selectedImage;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getUnSelectedImage() {
        return this.unSelectedImage;
    }

    public PoiTag() {
        this(null, -1, PoiTagOptionType.All.getValue(), null, null, null, null);
    }

    public PoiTag(String str, int i, int i2, String str2, String str3, String str4, String str5) {
        this.displayText = str;
        this.count = i;
        this.optionType = i2;
        this.poiBackendType = str2;
        this.unSelectedImage = str3;
        this.selectedImage = str4;
        this.tabId = str5;
    }
}
