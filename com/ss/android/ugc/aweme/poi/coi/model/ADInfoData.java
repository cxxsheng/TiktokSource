package com.ss.android.ugc.aweme.poi.coi.model;

import X.C166B;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ADInfoData implements Serializable {
    public static final C166B Companion = new Object() { // from class: X.166B
    };

    @SerializedName("ad_extra")
    public final String adExtra;

    @SerializedName("ad_source_type")
    public final int adSourceType;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("log_extra")
    public final String logExtra;

    public final ADInfoData copy(String str, String str2, String str3, int i) {
        return new ADInfoData(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ADInfoData)) {
            return false;
        }
        ADInfoData aDInfoData = (ADInfoData) obj;
        return Intrinsics.areEqual(this.adExtra, aDInfoData.adExtra) && Intrinsics.areEqual(this.logExtra, aDInfoData.logExtra) && Intrinsics.areEqual(this.creativeId, aDInfoData.creativeId) && this.adSourceType == aDInfoData.adSourceType;
    }

    public int hashCode() {
        String str = this.adExtra;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.logExtra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.creativeId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.adSourceType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADInfoData(adExtra=");
        sb.append(this.adExtra);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", adSourceType=");
        sb.append(this.adSourceType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdExtra() {
        return this.adExtra;
    }

    public final int getAdSourceType() {
        return this.adSourceType;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public ADInfoData() {
        this(null, null, null, 0);
    }

    public ADInfoData(String str, String str2, String str3, int i) {
        this.adExtra = str;
        this.logExtra = str2;
        this.creativeId = str3;
        this.adSourceType = i;
    }
}
