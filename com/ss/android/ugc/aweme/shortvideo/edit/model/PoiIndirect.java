package com.ss.android.ugc.aweme.shortvideo.edit.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PoiIndirect implements Serializable {

    @SerializedName("biz_ext")
    public String bizExt;

    @SerializedName("biz_id")
    public String bizId;

    @SerializedName("biz_type")
    public String bizType;

    @SerializedName("poi_id")
    public String poiId;

    public final PoiIndirect copy(String str, String str2, String str3, String str4) {
        return new PoiIndirect(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiIndirect)) {
            return false;
        }
        PoiIndirect poiIndirect = (PoiIndirect) obj;
        return Intrinsics.areEqual(this.bizId, poiIndirect.bizId) && Intrinsics.areEqual(this.poiId, poiIndirect.poiId) && Intrinsics.areEqual(this.bizType, poiIndirect.bizType) && Intrinsics.areEqual(this.bizExt, poiIndirect.bizExt);
    }

    public int hashCode() {
        String str = this.bizId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bizType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bizExt;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiIndirect(bizId=");
        sb.append(this.bizId);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(", bizType=");
        sb.append(this.bizType);
        sb.append(", bizExt=");
        sb.append(this.bizExt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizExt() {
        return this.bizExt;
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public PoiIndirect() {
        this("", "", "", "");
    }

    public final void setBizExt(String str) {
        this.bizExt = str;
    }

    public final void setBizId(String str) {
        this.bizId = str;
    }

    public final void setBizType(String str) {
        this.bizType = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public PoiIndirect(String str, String str2, String str3, String str4) {
        this.bizId = str;
        this.poiId = str2;
        this.bizType = str3;
        this.bizExt = str4;
    }
}
