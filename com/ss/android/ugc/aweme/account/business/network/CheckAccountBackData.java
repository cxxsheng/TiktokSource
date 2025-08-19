package com.ss.android.ugc.aweme.account.business.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CheckAccountBackData implements Serializable {

    @SerializedName("Can")
    public boolean can;

    @SerializedName("IsInReview")
    public boolean isInReview;

    @SerializedName("Reasons")
    public Map<Integer, ? extends List<String>> reasons;

    public final CheckAccountBackData copy(boolean z, Map<Integer, ? extends List<String>> map, boolean z2) {
        return new CheckAccountBackData(z, map, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckAccountBackData)) {
            return false;
        }
        CheckAccountBackData checkAccountBackData = (CheckAccountBackData) obj;
        return this.can == checkAccountBackData.can && Intrinsics.areEqual(this.reasons, checkAccountBackData.reasons) && this.isInReview == checkAccountBackData.isInReview;
    }

    public int hashCode() {
        int i = (this.can ? 1231 : 1237) * 31;
        Map<Integer, ? extends List<String>> map = this.reasons;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + (this.isInReview ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckAccountBackData(can=");
        sb.append(this.can);
        sb.append(", reasons=");
        sb.append(this.reasons);
        sb.append(", isInReview=");
        sb.append(this.isInReview);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCan() {
        return this.can;
    }

    public final Map<Integer, List<String>> getReasons() {
        return this.reasons;
    }

    public final boolean isInReview() {
        return this.isInReview;
    }

    public CheckAccountBackData() {
        this(false, null, false);
    }

    public final void setCan(boolean z) {
        this.can = z;
    }

    public final void setInReview(boolean z) {
        this.isInReview = z;
    }

    public final void setReasons(Map<Integer, ? extends List<String>> map) {
        this.reasons = map;
    }

    public CheckAccountBackData(boolean z, Map<Integer, ? extends List<String>> map, boolean z2) {
        this.can = z;
        this.reasons = map;
        this.isInReview = z2;
    }
}
