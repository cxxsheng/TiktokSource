package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExposeCardConf {

    @SerializedName("expose_card_type")
    public final Integer exposeCardType;

    @SerializedName("expose_card_num")
    public final Integer exposeCardTypeNum;

    public final ExposeCardConf copy(Integer num, Integer num2) {
        return new ExposeCardConf(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExposeCardConf)) {
            return false;
        }
        ExposeCardConf exposeCardConf = (ExposeCardConf) obj;
        return Intrinsics.areEqual(this.exposeCardType, exposeCardConf.exposeCardType) && Intrinsics.areEqual(this.exposeCardTypeNum, exposeCardConf.exposeCardTypeNum);
    }

    public int hashCode() {
        Integer num = this.exposeCardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.exposeCardTypeNum;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposeCardConf(exposeCardType=");
        sb.append(this.exposeCardType);
        sb.append(", exposeCardTypeNum=");
        sb.append(this.exposeCardTypeNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getExposeCardType() {
        return this.exposeCardType;
    }

    public final Integer getExposeCardTypeNum() {
        return this.exposeCardTypeNum;
    }

    public ExposeCardConf() {
        this(null, null);
    }

    public ExposeCardConf(Integer num, Integer num2) {
        this.exposeCardType = num;
        this.exposeCardTypeNum = num2;
    }
}
