package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FreqParam implements Serializable {

    @SerializedName("lookback_period")
    public final Long lookBackPeriod;

    @SerializedName("max")
    public final Integer max;

    @SerializedName("min")
    public final Integer min;

    public final FreqParam copy(Integer num, Integer num2, Long l) {
        return new FreqParam(num, num2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqParam)) {
            return false;
        }
        FreqParam freqParam = (FreqParam) obj;
        return Intrinsics.areEqual(this.min, freqParam.min) && Intrinsics.areEqual(this.max, freqParam.max) && Intrinsics.areEqual(this.lookBackPeriod, freqParam.lookBackPeriod);
    }

    public int hashCode() {
        Integer num = this.min;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.max;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.lookBackPeriod;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqParam(min=");
        sb.append(this.min);
        sb.append(", max=");
        sb.append(this.max);
        sb.append(", lookBackPeriod=");
        sb.append(this.lookBackPeriod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getLookBackPeriod() {
        return this.lookBackPeriod;
    }

    public final Integer getMax() {
        return this.max;
    }

    public final Integer getMin() {
        return this.min;
    }

    public FreqParam() {
        this(null, null, null);
    }

    public FreqParam(Integer num, Integer num2, Long l) {
        this.min = num;
        this.max = num2;
        this.lookBackPeriod = l;
    }
}
