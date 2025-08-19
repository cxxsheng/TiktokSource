package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JudgeStrategyResult implements Serializable {
    public final String key;
    public final SingleFreqCache value;

    public final JudgeStrategyResult copy(String str, SingleFreqCache singleFreqCache) {
        return new JudgeStrategyResult(str, singleFreqCache);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JudgeStrategyResult)) {
            return false;
        }
        JudgeStrategyResult judgeStrategyResult = (JudgeStrategyResult) obj;
        return Intrinsics.areEqual(this.key, judgeStrategyResult.key) && Intrinsics.areEqual(this.value, judgeStrategyResult.value);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SingleFreqCache singleFreqCache = this.value;
        return iHashCode + (singleFreqCache != null ? singleFreqCache.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JudgeStrategyResult(key=");
        sb.append(this.key);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final SingleFreqCache getValue() {
        return this.value;
    }

    public JudgeStrategyResult(String str, SingleFreqCache singleFreqCache) {
        this.key = str;
        this.value = singleFreqCache;
    }
}
