package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ExposeCardParams {

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("expose_raw_data")
    public final String exposeRawData;

    @SerializedName("show_name")
    public final String showName;

    public final ExposeCardParams copy(Integer num, String str, String str2) {
        return new ExposeCardParams(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExposeCardParams)) {
            return false;
        }
        ExposeCardParams exposeCardParams = (ExposeCardParams) obj;
        return Intrinsics.areEqual(this.cardType, exposeCardParams.cardType) && Intrinsics.areEqual(this.showName, exposeCardParams.showName) && Intrinsics.areEqual(this.exposeRawData, exposeCardParams.exposeRawData);
    }

    public int hashCode() {
        Integer num = this.cardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.showName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.exposeRawData;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposeCardParams(cardType=");
        sb.append(this.cardType);
        sb.append(", showName=");
        sb.append(this.showName);
        sb.append(", exposeRawData=");
        sb.append(this.exposeRawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final String getExposeRawData() {
        return this.exposeRawData;
    }

    public final String getShowName() {
        return this.showName;
    }

    public ExposeCardParams() {
        this(null, null, null);
    }

    public ExposeCardParams(Integer num, String str, String str2) {
        this.cardType = num;
        this.showName = str;
        this.exposeRawData = str2;
    }
}
