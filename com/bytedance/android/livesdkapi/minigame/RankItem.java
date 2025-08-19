package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RankItem implements Serializable {

    @SerializedName("score")
    public String fanTicketCount;

    @SerializedName("rank")
    public int rank;

    @SerializedName("user")
    public User user;

    public final RankItem copy(User user, String str, int i) {
        return new RankItem(user, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankItem)) {
            return false;
        }
        RankItem rankItem = (RankItem) obj;
        return Intrinsics.areEqual(this.user, rankItem.user) && Intrinsics.areEqual(this.fanTicketCount, rankItem.fanTicketCount) && this.rank == rankItem.rank;
    }

    public int hashCode() {
        User user = this.user;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        String str = this.fanTicketCount;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.rank;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankItem(user=");
        sb.append(this.user);
        sb.append(", fanTicketCount=");
        sb.append(this.fanTicketCount);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFanTicketCount() {
        return this.fanTicketCount;
    }

    public final int getRank() {
        return this.rank;
    }

    public final User getUser() {
        return this.user;
    }

    public RankItem() {
        this(null, null, 0);
    }

    public final void setFanTicketCount(String str) {
        this.fanTicketCount = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public RankItem(User user, String str, int i) {
        this.user = user;
        this.fanTicketCount = str;
        this.rank = i;
    }
}
