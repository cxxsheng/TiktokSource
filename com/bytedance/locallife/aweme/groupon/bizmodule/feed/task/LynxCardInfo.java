package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LynxCardInfo {

    @SerializedName("card_area")
    public String cardArea;

    @SerializedName("card_type")
    public List<String> cardType;

    public final LynxCardInfo copy(String str, List<String> list) {
        return new LynxCardInfo(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxCardInfo)) {
            return false;
        }
        LynxCardInfo lynxCardInfo = (LynxCardInfo) obj;
        return Intrinsics.areEqual(this.cardArea, lynxCardInfo.cardArea) && Intrinsics.areEqual(this.cardType, lynxCardInfo.cardType);
    }

    public int hashCode() {
        String str = this.cardArea;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.cardType;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCardInfo(cardArea=");
        sb.append(this.cardArea);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardArea() {
        return this.cardArea;
    }

    public final List<String> getCardType() {
        return this.cardType;
    }

    public LynxCardInfo() {
        this(null, null);
    }

    public final void setCardArea(String str) {
        this.cardArea = str;
    }

    public final void setCardType(List<String> list) {
        this.cardType = list;
    }

    public LynxCardInfo(String str, List<String> list) {
        this.cardArea = str;
        this.cardType = list;
    }
}
