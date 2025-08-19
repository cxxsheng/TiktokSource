package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiPhotoPreviewLynxData {

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("raw_data")
    public final String rawData;

    public final PoiPhotoPreviewLynxData copy(String str, String str2) {
        return new PoiPhotoPreviewLynxData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiPhotoPreviewLynxData)) {
            return false;
        }
        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData = (PoiPhotoPreviewLynxData) obj;
        return Intrinsics.areEqual(this.lynxUrl, poiPhotoPreviewLynxData.lynxUrl) && Intrinsics.areEqual(this.rawData, poiPhotoPreviewLynxData.rawData);
    }

    public int hashCode() {
        String str = this.lynxUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rawData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPhotoPreviewLynxData(lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public PoiPhotoPreviewLynxData() {
        this(null, null);
    }

    public PoiPhotoPreviewLynxData(String str, String str2) {
        this.lynxUrl = str;
        this.rawData = str2;
    }
}
