package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JudgeStrategyParams implements Serializable {

    @SerializedName("freq_time")
    public final long freqTime;

    @SerializedName("id")
    public final String id;

    @SerializedName("single_cache")
    public final SingleFreqCache singleFreqCache;

    @SerializedName("strategy")
    public final List<FreqStrategy> strategy;

    public final JudgeStrategyParams copy(SingleFreqCache singleFreqCache, String str, List<FreqStrategy> list, long j) {
        return new JudgeStrategyParams(singleFreqCache, str, list, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JudgeStrategyParams)) {
            return false;
        }
        JudgeStrategyParams judgeStrategyParams = (JudgeStrategyParams) obj;
        return Intrinsics.areEqual(this.singleFreqCache, judgeStrategyParams.singleFreqCache) && Intrinsics.areEqual(this.id, judgeStrategyParams.id) && Intrinsics.areEqual(this.strategy, judgeStrategyParams.strategy) && this.freqTime == judgeStrategyParams.freqTime;
    }

    public int hashCode() {
        SingleFreqCache singleFreqCache = this.singleFreqCache;
        int iHashCode = (singleFreqCache == null ? 0 : singleFreqCache.hashCode()) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<FreqStrategy> list = this.strategy;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.freqTime;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JudgeStrategyParams(singleFreqCache=");
        sb.append(this.singleFreqCache);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(", freqTime=");
        sb.append(this.freqTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getFreqTime() {
        return this.freqTime;
    }

    public final String getId() {
        return this.id;
    }

    public final SingleFreqCache getSingleFreqCache() {
        return this.singleFreqCache;
    }

    public final List<FreqStrategy> getStrategy() {
        return this.strategy;
    }

    public JudgeStrategyParams(SingleFreqCache singleFreqCache, String str, List<FreqStrategy> list, long j) {
        this.singleFreqCache = singleFreqCache;
        this.id = str;
        this.strategy = list;
        this.freqTime = j;
    }
}
