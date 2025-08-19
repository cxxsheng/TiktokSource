package com.ss.android.ugc.aweme.basic.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FreqConsumptionRecord {

    @SerializedName("date")
    public final long date;

    @SerializedName("freq_key")
    public final String freqKey;

    public final FreqConsumptionRecord copy(String str, long j) {
        return new FreqConsumptionRecord(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqConsumptionRecord)) {
            return false;
        }
        FreqConsumptionRecord freqConsumptionRecord = (FreqConsumptionRecord) obj;
        return Intrinsics.areEqual(this.freqKey, freqConsumptionRecord.freqKey) && this.date == freqConsumptionRecord.date;
    }

    public int hashCode() {
        String str = this.freqKey;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.date;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqConsumptionRecord(freqKey=");
        sb.append(this.freqKey);
        sb.append(", date=");
        sb.append(this.date);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDate() {
        return this.date;
    }

    public final String getFreqKey() {
        return this.freqKey;
    }

    public FreqConsumptionRecord() {
        this("", 0L);
    }

    public FreqConsumptionRecord(String str, long j) {
        this.freqKey = str;
        this.date = j;
    }
}
