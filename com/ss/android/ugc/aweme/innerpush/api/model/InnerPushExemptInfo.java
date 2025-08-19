package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InnerPushExemptInfo implements Serializable {

    @SerializedName("can_show_pages")
    public final String[] canShowPages;

    @SerializedName("exempt_pages")
    public final String[] exemptPages;

    public final InnerPushExemptInfo copy(String[] strArr, String[] strArr2) {
        return new InnerPushExemptInfo(strArr, strArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushExemptInfo)) {
            return false;
        }
        InnerPushExemptInfo innerPushExemptInfo = (InnerPushExemptInfo) obj;
        return Intrinsics.areEqual(this.exemptPages, innerPushExemptInfo.exemptPages) && Intrinsics.areEqual(this.canShowPages, innerPushExemptInfo.canShowPages);
    }

    public int hashCode() {
        String[] strArr = this.exemptPages;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String[] strArr2 = this.canShowPages;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPushExemptInfo(exemptPages=");
        sb.append(Arrays.toString(this.exemptPages));
        sb.append(", canShowPages=");
        sb.append(Arrays.toString(this.canShowPages));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] getCanShowPages() {
        return this.canShowPages;
    }

    public final String[] getExemptPages() {
        return this.exemptPages;
    }

    public InnerPushExemptInfo() {
        this(null, null);
    }

    public InnerPushExemptInfo(String[] strArr, String[] strArr2) {
        this.exemptPages = strArr;
        this.canShowPages = strArr2;
    }
}
