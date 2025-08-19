package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class QueryLotteryResult implements Serializable {

    @SerializedName("amount")
    public final long amount;

    @SerializedName("message")
    public String message;

    @SerializedName("result")
    public String result;

    public final QueryLotteryResult copy(String str, String str2, long j) {
        return new QueryLotteryResult(str, str2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryLotteryResult)) {
            return false;
        }
        QueryLotteryResult queryLotteryResult = (QueryLotteryResult) obj;
        return Intrinsics.areEqual(this.result, queryLotteryResult.result) && Intrinsics.areEqual(this.message, queryLotteryResult.message) && this.amount == queryLotteryResult.amount;
    }

    public int hashCode() {
        String str = this.result;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.amount;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryLotteryResult(result=");
        sb.append(this.result);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getResult() {
        return this.result;
    }

    public QueryLotteryResult() {
        this(null, null, 0L);
    }

    public final boolean isValid() {
        if (!isSucceed() && !isFailed()) {
            return false;
        }
        return true;
    }

    public final boolean isFailed() {
        String str;
        if (!Intrinsics.areEqual(this.result, "FAIL") || (str = this.message) == null || !(!StringsKt__StringsKt.isBlank(str))) {
            return false;
        }
        return true;
    }

    public final boolean isSucceed() {
        if (Intrinsics.areEqual(this.result, "SUCCESS") && this.amount > 0) {
            return true;
        }
        return false;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setResult(String str) {
        this.result = str;
    }

    public QueryLotteryResult(String str, String str2, long j) {
        this.result = str;
        this.message = str2;
        this.amount = j;
    }
}
