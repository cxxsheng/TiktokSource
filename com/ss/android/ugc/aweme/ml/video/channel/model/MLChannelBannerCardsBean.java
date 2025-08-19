package com.ss.android.ugc.aweme.ml.video.channel.model;

import X.C1B4M;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MLChannelBannerCardsBean {

    @SerializedName("list")
    public final List<C1B4M> cardBeanList;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final MLChannelBannerCardsBean copy(List<C1B4M> list, Integer num, String str) {
        return new MLChannelBannerCardsBean(list, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MLChannelBannerCardsBean)) {
            return false;
        }
        MLChannelBannerCardsBean mLChannelBannerCardsBean = (MLChannelBannerCardsBean) obj;
        return Intrinsics.areEqual(this.cardBeanList, mLChannelBannerCardsBean.cardBeanList) && Intrinsics.areEqual(this.statusCode, mLChannelBannerCardsBean.statusCode) && Intrinsics.areEqual(this.statusMsg, mLChannelBannerCardsBean.statusMsg);
    }

    public int hashCode() {
        List<C1B4M> list = this.cardBeanList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.statusMsg;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLChannelBannerCardsBean(cardBeanList=");
        sb.append(this.cardBeanList);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1B4M> getCardBeanList() {
        return this.cardBeanList;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public MLChannelBannerCardsBean(List<C1B4M> list, Integer num, String str) {
        this.cardBeanList = list;
        this.statusCode = num;
        this.statusMsg = str;
    }
}
