package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MatchDonateResult implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("money")
    public final Long money;

    @SerializedName("status")
    public final Integer status;

    public static final class Companion {
    }

    public final MatchDonateResult copy(Integer num, Long l) {
        return new MatchDonateResult(num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchDonateResult)) {
            return false;
        }
        MatchDonateResult matchDonateResult = (MatchDonateResult) obj;
        return Intrinsics.areEqual(this.status, matchDonateResult.status) && Intrinsics.areEqual(this.money, matchDonateResult.money);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.money;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchDonateResult(status=");
        sb.append(this.status);
        sb.append(", money=");
        sb.append(this.money);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMoney() {
        return this.money;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public MatchDonateResult() {
        this(-1, 0L);
    }

    public MatchDonateResult(Integer num, Long l) {
        this.status = num;
        this.money = l;
    }
}
