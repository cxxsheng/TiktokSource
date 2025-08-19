package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NearbySelectCityHistory {

    @SerializedName("history")
    public String history;

    @SerializedName("uid")
    public String uid;

    public final NearbySelectCityHistory copy(String str, String str2) {
        return new NearbySelectCityHistory(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbySelectCityHistory)) {
            return false;
        }
        NearbySelectCityHistory nearbySelectCityHistory = (NearbySelectCityHistory) obj;
        return Intrinsics.areEqual(this.uid, nearbySelectCityHistory.uid) && Intrinsics.areEqual(this.history, nearbySelectCityHistory.history);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.history;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbySelectCityHistory(uid=");
        sb.append(this.uid);
        sb.append(", history=");
        sb.append(this.history);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHistory() {
        return this.history;
    }

    public final String getUid() {
        return this.uid;
    }

    public NearbySelectCityHistory() {
        this("", null);
    }

    public final void setHistory(String str) {
        this.history = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public NearbySelectCityHistory(String str, String str2) {
        this.uid = str;
        this.history = str2;
    }
}
