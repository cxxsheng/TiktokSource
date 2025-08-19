package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProduceFreq implements Serializable {

    @SerializedName("action")
    public final String action;

    @SerializedName("id")
    public final String id;

    @SerializedName("max_store_num")
    public final int maxStoreNum;

    @SerializedName("strategy")
    public final List<FreqStrategy> strategy;

    public final ProduceFreq copy(String str, String action, List<FreqStrategy> list, int i) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new ProduceFreq(str, action, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProduceFreq)) {
            return false;
        }
        ProduceFreq produceFreq = (ProduceFreq) obj;
        return Intrinsics.areEqual(this.id, produceFreq.id) && Intrinsics.areEqual(this.action, produceFreq.action) && Intrinsics.areEqual(this.strategy, produceFreq.strategy) && this.maxStoreNum == produceFreq.maxStoreNum;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.action.hashCode()) * 31;
        List<FreqStrategy> list = this.strategy;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.maxStoreNum;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProduceFreq(id=");
        sb.append(this.id);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(", maxStoreNum=");
        sb.append(this.maxStoreNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getId() {
        return this.id;
    }

    public final int getMaxStoreNum() {
        return this.maxStoreNum;
    }

    public final List<FreqStrategy> getStrategy() {
        return this.strategy;
    }

    public ProduceFreq(String str, String action, List<FreqStrategy> list, int i) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.id = str;
        this.action = action;
        this.strategy = list;
        this.maxStoreNum = i;
    }
}
