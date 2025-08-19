package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HighlightParams {

    @SerializedName("diamond_card_type")
    public final Integer cardType;

    @SerializedName("seconds")
    public final Integer seconds;

    public final HighlightParams copy(Integer num, Integer num2) {
        return new HighlightParams(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighlightParams)) {
            return false;
        }
        HighlightParams highlightParams = (HighlightParams) obj;
        return Intrinsics.areEqual(this.cardType, highlightParams.cardType) && Intrinsics.areEqual(this.seconds, highlightParams.seconds);
    }

    public int hashCode() {
        Integer num = this.cardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.seconds;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightParams(cardType=");
        sb.append(this.cardType);
        sb.append(", seconds=");
        sb.append(this.seconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final Integer getSeconds() {
        return this.seconds;
    }

    public HighlightParams() {
        this(null, null);
    }

    public HighlightParams(Integer num, Integer num2) {
        this.cardType = num;
        this.seconds = num2;
    }
}
