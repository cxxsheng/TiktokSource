package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class Range implements Serializable {

    @SerializedName("end")
    public long end;

    @SerializedName("start")
    public long start;

    public Range() {
        this.start = -1L;
        this.end = -1L;
    }

    public Range copy() {
        return new Range(this.start, this.end);
    }

    public void reverse() {
        long j = this.start;
        this.start = this.end;
        this.end = j;
    }

    public boolean isValid() {
        long j = this.start;
        if (j > 0 && j <= this.end) {
            return true;
        }
        return false;
    }

    public long length() {
        if (isValid()) {
            return (this.end - this.start) + 1;
        }
        return 0L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.start);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.end);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public void merge(Range range) {
        if (!range.isValid()) {
            return;
        }
        long j = range.start;
        long j2 = this.start;
        if (j2 <= 0) {
            j2 = Long.MAX_VALUE;
        }
        this.start = Math.min(j, j2);
        long j3 = range.end;
        long j4 = this.end;
        if (j4 <= 0) {
            j4 = Long.MIN_VALUE;
        }
        this.end = Math.max(j3, j4);
    }

    public Range(long j, long j2) {
        this.start = j;
        this.end = j2;
    }
}
