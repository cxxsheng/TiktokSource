package com.ss.android.ugc.aweme.commercialize.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SearchAdEggPreloadData implements Serializable {

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("effective_end_time")
    public final Long effectiveEndTime;

    @SerializedName("effective_start_time")
    public final Long effectiveStartTime;

    @SerializedName("egg_id")
    public final String eggId;
    public boolean isDownloadFinish;

    @SerializedName("material_type")
    public final Integer materialType;

    @SerializedName("material_uri")
    public final String materialUri;

    @SerializedName("material_url")
    public final String materialUrl;

    public final SearchAdEggPreloadData copy(String str, String str2, String str3, Long l, Long l2, String str4, Integer num, boolean z) {
        return new SearchAdEggPreloadData(str, str2, str3, l, l2, str4, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchAdEggPreloadData)) {
            return false;
        }
        SearchAdEggPreloadData searchAdEggPreloadData = (SearchAdEggPreloadData) obj;
        return Intrinsics.areEqual(this.materialUri, searchAdEggPreloadData.materialUri) && Intrinsics.areEqual(this.materialUrl, searchAdEggPreloadData.materialUrl) && Intrinsics.areEqual(this.creativeId, searchAdEggPreloadData.creativeId) && Intrinsics.areEqual(this.effectiveEndTime, searchAdEggPreloadData.effectiveEndTime) && Intrinsics.areEqual(this.effectiveStartTime, searchAdEggPreloadData.effectiveStartTime) && Intrinsics.areEqual(this.eggId, searchAdEggPreloadData.eggId) && Intrinsics.areEqual(this.materialType, searchAdEggPreloadData.materialType) && this.isDownloadFinish == searchAdEggPreloadData.isDownloadFinish;
    }

    public int hashCode() {
        String str = this.materialUri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.materialUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.creativeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.effectiveEndTime;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.effectiveStartTime;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.eggId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.materialType;
        return ((iHashCode6 + (num != null ? num.hashCode() : 0)) * 31) + (this.isDownloadFinish ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAdEggPreloadData(materialUri=");
        sb.append(this.materialUri);
        sb.append(", materialUrl=");
        sb.append(this.materialUrl);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", effectiveEndTime=");
        sb.append(this.effectiveEndTime);
        sb.append(", effectiveStartTime=");
        sb.append(this.effectiveStartTime);
        sb.append(", eggId=");
        sb.append(this.eggId);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(", isDownloadFinish=");
        sb.append(this.isDownloadFinish);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final Long getEffectiveEndTime() {
        return this.effectiveEndTime;
    }

    public final Long getEffectiveStartTime() {
        return this.effectiveStartTime;
    }

    public final String getEggId() {
        return this.eggId;
    }

    public final Integer getMaterialType() {
        return this.materialType;
    }

    public final String getMaterialUri() {
        return this.materialUri;
    }

    public final String getMaterialUrl() {
        return this.materialUrl;
    }

    public final boolean isDownloadFinish() {
        return this.isDownloadFinish;
    }

    public SearchAdEggPreloadData() {
        this(null, null, null, null, null, null, null, false);
    }

    public final void setDownloadFinish(boolean z) {
        this.isDownloadFinish = z;
    }

    public SearchAdEggPreloadData(String str, String str2, String str3, Long l, Long l2, String str4, Integer num, boolean z) {
        this.materialUri = str;
        this.materialUrl = str2;
        this.creativeId = str3;
        this.effectiveEndTime = l;
        this.effectiveStartTime = l2;
        this.eggId = str4;
        this.materialType = num;
        this.isDownloadFinish = z;
    }
}
