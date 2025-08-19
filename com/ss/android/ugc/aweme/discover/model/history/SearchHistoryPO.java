package com.ss.android.ugc.aweme.discover.model.history;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchHistoryPO implements Serializable {
    public transient String a;

    @SerializedName("deep_think")
    public int deepThink;

    @SerializedName("is_deleted")
    public boolean isDeleted;

    @SerializedName("is_frequent_hist")
    public boolean isFrequentHist;

    @SerializedName("is_sync_successful")
    public boolean isSyncSuccessful;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("type")
    public String type;

    @SerializedName("word")
    public String word;

    public final int getDeepThink() {
        return this.deepThink;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWord() {
        return this.word;
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public final boolean isFrequentHist() {
        return this.isFrequentHist;
    }

    public final boolean isSyncSuccessful() {
        return this.isSyncSuccessful;
    }

    public final synchronized String getDate() {
        if (this.a == null) {
            long j = this.timestamp;
            if (j != 0) {
                this.a = DateUtils.LJIIIIZZ(j);
            }
        }
        return this.a;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHistoryPO(word=");
        sb.append(this.word);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", isDeleted=");
        sb.append(this.isDeleted);
        sb.append(", isSyncSuccessful=");
        sb.append(this.isSyncSuccessful);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDeepThink(int i) {
        this.deepThink = i;
    }

    public final void setDeleted(boolean z) {
        this.isDeleted = z;
    }

    public final void setFrequentHist(boolean z) {
        this.isFrequentHist = z;
    }

    public final void setSyncSuccessful(boolean z) {
        this.isSyncSuccessful = z;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final boolean deleteEquals(SearchHistoryPO other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(this.word, other.word);
    }

    public final boolean storeEquals(SearchHistoryPO other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this.word, other.word) && Intrinsics.areEqual(getDate(), other.getDate())) {
            return true;
        }
        return false;
    }
}
