package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TransferParams implements Serializable {

    @SerializedName("freq_limit_id")
    public final String freqLimitID;

    @SerializedName("freq_server_store")
    public final FreqStorage serverStore;

    @SerializedName("strategy")
    public final List<FreqStrategy> strategy;

    public final TransferParams copy(FreqStorage freqStorage, String str, List<FreqStrategy> list) {
        return new TransferParams(freqStorage, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferParams)) {
            return false;
        }
        TransferParams transferParams = (TransferParams) obj;
        return Intrinsics.areEqual(this.serverStore, transferParams.serverStore) && Intrinsics.areEqual(this.freqLimitID, transferParams.freqLimitID) && Intrinsics.areEqual(this.strategy, transferParams.strategy);
    }

    public int hashCode() {
        FreqStorage freqStorage = this.serverStore;
        int iHashCode = (freqStorage == null ? 0 : freqStorage.hashCode()) * 31;
        String str = this.freqLimitID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<FreqStrategy> list = this.strategy;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferParams(serverStore=");
        sb.append(this.serverStore);
        sb.append(", freqLimitID=");
        sb.append(this.freqLimitID);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFreqLimitID() {
        return this.freqLimitID;
    }

    public final FreqStorage getServerStore() {
        return this.serverStore;
    }

    public final List<FreqStrategy> getStrategy() {
        return this.strategy;
    }

    public TransferParams() {
        this(null, null, null);
    }

    public TransferParams(FreqStorage freqStorage, String str, List<FreqStrategy> list) {
        this.serverStore = freqStorage;
        this.freqLimitID = str;
        this.strategy = list;
    }
}
