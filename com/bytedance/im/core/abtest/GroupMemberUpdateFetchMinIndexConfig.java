package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class GroupMemberUpdateFetchMinIndexConfig implements Serializable {

    @SerializedName("range_1000_more")
    public long range_1000_more = 500;

    @SerializedName("range_200_500")
    public long range_200_500;

    @SerializedName("range_500_1000")
    public long range_500_1000;

    @SerializedName("range_less_200")
    public long range_less_200;

    public final long getRange_1000_more() {
        return this.range_1000_more;
    }

    public final long getRange_200_500() {
        return this.range_200_500;
    }

    public final long getRange_500_1000() {
        return this.range_500_1000;
    }

    public final long getRange_less_200() {
        return this.range_less_200;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("range_less_200:");
        sb.append(this.range_less_200);
        sb.append(", range_200_500:");
        sb.append(this.range_200_500);
        sb.append(", range_500_1000:");
        sb.append(this.range_500_1000);
        sb.append(", range_1000_more:");
        sb.append(this.range_1000_more);
        return StringBuilderCache.release(sb);
    }

    public final void setRange_1000_more(long j) {
        this.range_1000_more = j;
    }

    public final void setRange_200_500(long j) {
        this.range_200_500 = j;
    }

    public final void setRange_500_1000(long j) {
        this.range_500_1000 = j;
    }

    public final void setRange_less_200(long j) {
        this.range_less_200 = j;
    }
}
