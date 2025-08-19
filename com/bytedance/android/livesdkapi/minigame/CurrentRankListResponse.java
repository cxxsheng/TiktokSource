package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CurrentRankListResponse implements Serializable {

    @SerializedName("currency")
    public String currency;

    @SerializedName("music_wave")
    public String musicWave;

    @SerializedName("ranks")
    public List<RankItem> ranks;

    @SerializedName("rules_url")
    public String rulesUrl;

    @SerializedName("total")
    public long total;

    public final CurrentRankListResponse copy(List<RankItem> list, String str, long j, String str2, String str3) {
        return new CurrentRankListResponse(list, str, j, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CurrentRankListResponse)) {
            return false;
        }
        CurrentRankListResponse currentRankListResponse = (CurrentRankListResponse) obj;
        return Intrinsics.areEqual(this.ranks, currentRankListResponse.ranks) && Intrinsics.areEqual(this.musicWave, currentRankListResponse.musicWave) && this.total == currentRankListResponse.total && Intrinsics.areEqual(this.currency, currentRankListResponse.currency) && Intrinsics.areEqual(this.rulesUrl, currentRankListResponse.rulesUrl);
    }

    public int hashCode() {
        List<RankItem> list = this.ranks;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.musicWave;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.total;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.currency;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rulesUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentRankListResponse(ranks=");
        sb.append(this.ranks);
        sb.append(", musicWave=");
        sb.append(this.musicWave);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", currency=");
        sb.append(this.currency);
        sb.append(", rulesUrl=");
        sb.append(this.rulesUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getMusicWave() {
        return this.musicWave;
    }

    public final List<RankItem> getRanks() {
        return this.ranks;
    }

    public final String getRulesUrl() {
        return this.rulesUrl;
    }

    public final long getTotal() {
        return this.total;
    }

    public CurrentRankListResponse() {
        this(null, null, 0L, null, null);
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setMusicWave(String str) {
        this.musicWave = str;
    }

    public final void setRanks(List<RankItem> list) {
        this.ranks = list;
    }

    public final void setRulesUrl(String str) {
        this.rulesUrl = str;
    }

    public final void setTotal(long j) {
        this.total = j;
    }

    public CurrentRankListResponse(List<RankItem> list, String str, long j, String str2, String str3) {
        this.ranks = list;
        this.musicWave = str;
        this.total = j;
        this.currency = str2;
        this.rulesUrl = str3;
    }
}
