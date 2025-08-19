package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BaseChatInfo {

    @SerializedName("msg_id")
    public final String ansMsgId;

    @SerializedName("answer_type")
    public final String answerType;

    @SerializedName("data_from")
    public final Integer dataFrom;

    @SerializedName("strategy_type")
    public final String strategyType;

    public final BaseChatInfo copy(String str, String str2, Integer num, String str3) {
        return new BaseChatInfo(str, str2, num, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseChatInfo)) {
            return false;
        }
        BaseChatInfo baseChatInfo = (BaseChatInfo) obj;
        return Intrinsics.areEqual(this.ansMsgId, baseChatInfo.ansMsgId) && Intrinsics.areEqual(this.answerType, baseChatInfo.answerType) && Intrinsics.areEqual(this.dataFrom, baseChatInfo.dataFrom) && Intrinsics.areEqual(this.strategyType, baseChatInfo.strategyType);
    }

    public int hashCode() {
        String str = this.ansMsgId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.answerType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.dataFrom;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.strategyType;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseChatInfo(ansMsgId=");
        sb.append(this.ansMsgId);
        sb.append(", answerType=");
        sb.append(this.answerType);
        sb.append(", dataFrom=");
        sb.append(this.dataFrom);
        sb.append(", strategyType=");
        sb.append(this.strategyType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnsMsgId() {
        return this.ansMsgId;
    }

    public final String getAnswerType() {
        return this.answerType;
    }

    public final Integer getDataFrom() {
        return this.dataFrom;
    }

    public final String getStrategyType() {
        return this.strategyType;
    }

    public BaseChatInfo() {
        this(null, null, null, null);
    }

    public BaseChatInfo(String str, String str2, Integer num, String str3) {
        this.ansMsgId = str;
        this.answerType = str2;
        this.dataFrom = num;
        this.strategyType = str3;
    }
}
