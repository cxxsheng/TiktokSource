package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BubbleWithFreqKeyBean {

    @SerializedName("date")
    public final long date;

    @SerializedName("freq_key")
    public final String freqKey;

    public final BubbleWithFreqKeyBean copy(String str, long j) {
        return new BubbleWithFreqKeyBean(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleWithFreqKeyBean)) {
            return false;
        }
        BubbleWithFreqKeyBean bubbleWithFreqKeyBean = (BubbleWithFreqKeyBean) obj;
        return Intrinsics.areEqual(this.freqKey, bubbleWithFreqKeyBean.freqKey) && this.date == bubbleWithFreqKeyBean.date;
    }

    public int hashCode() {
        String str = this.freqKey;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.date;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleWithFreqKeyBean(freqKey=");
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

    public BubbleWithFreqKeyBean() {
        this(GeckoXAdapter.INVALID_BUCKET_ID, 0L);
    }

    public BubbleWithFreqKeyBean(String str, long j) {
        this.freqKey = str;
        this.date = j;
    }
}
