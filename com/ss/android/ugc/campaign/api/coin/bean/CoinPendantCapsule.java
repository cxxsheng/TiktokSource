package com.ss.android.ugc.campaign.api.coin.bean;

import X.C1132940fTl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantCapsule {

    @SerializedName("background")
    public final CoinPendantBackground background;

    @SerializedName("task_type")
    public final int taskType;

    @SerializedName("combine_texts")
    public final List<C1132940fTl> textList;

    public final CoinPendantCapsule copy(int i, CoinPendantBackground coinPendantBackground, List<C1132940fTl> list) {
        return new CoinPendantCapsule(i, coinPendantBackground, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantCapsule)) {
            return false;
        }
        CoinPendantCapsule coinPendantCapsule = (CoinPendantCapsule) obj;
        return this.taskType == coinPendantCapsule.taskType && Intrinsics.areEqual(this.background, coinPendantCapsule.background) && Intrinsics.areEqual(this.textList, coinPendantCapsule.textList);
    }

    public int hashCode() {
        int i = this.taskType * 31;
        CoinPendantBackground coinPendantBackground = this.background;
        int iHashCode = (i + (coinPendantBackground == null ? 0 : coinPendantBackground.hashCode())) * 31;
        List<C1132940fTl> list = this.textList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantCapsule(taskType=");
        sb.append(this.taskType);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", textList=");
        sb.append(this.textList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoinPendantBackground getBackground() {
        return this.background;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final List<C1132940fTl> getTextList() {
        return this.textList;
    }

    public CoinPendantCapsule() {
        this(0, null, null);
    }

    public final boolean isValid() {
        boolean z;
        List<C1132940fTl> list = this.textList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public CoinPendantCapsule(int i, CoinPendantBackground coinPendantBackground, List<C1132940fTl> list) {
        this.taskType = i;
        this.background = coinPendantBackground;
        this.textList = list;
    }
}
