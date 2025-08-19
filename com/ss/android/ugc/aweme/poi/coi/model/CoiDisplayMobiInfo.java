package com.ss.android.ugc.aweme.poi.coi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CoiDisplayMobiInfo implements Serializable {

    @SerializedName("has_rate")
    public final String hasRate;

    @SerializedName("rate_star")
    public final String rateStar;

    public final CoiDisplayMobiInfo copy(String str, String str2) {
        return new CoiDisplayMobiInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoiDisplayMobiInfo)) {
            return false;
        }
        CoiDisplayMobiInfo coiDisplayMobiInfo = (CoiDisplayMobiInfo) obj;
        return Intrinsics.areEqual(this.hasRate, coiDisplayMobiInfo.hasRate) && Intrinsics.areEqual(this.rateStar, coiDisplayMobiInfo.rateStar);
    }

    public int hashCode() {
        String str = this.hasRate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rateStar;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoiDisplayMobiInfo(hasRate=");
        sb.append(this.hasRate);
        sb.append(", rateStar=");
        sb.append(this.rateStar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHasRate() {
        return this.hasRate;
    }

    public final String getRateStar() {
        return this.rateStar;
    }

    public CoiDisplayMobiInfo() {
        this(null, null);
    }

    public CoiDisplayMobiInfo(String str, String str2) {
        this.hasRate = str;
        this.rateStar = str2;
    }
}
