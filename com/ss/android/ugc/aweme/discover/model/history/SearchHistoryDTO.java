package com.ss.android.ugc.aweme.discover.model.history;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchHistoryDTO implements Serializable {

    @SerializedName("deep_think")
    public int deepThink;

    @SerializedName("is_frequent_hist")
    public boolean isFrequentHist;

    @SerializedName("time_check")
    public String timeCheck = "0";

    @SerializedName("timeStamp")
    public long timestamp;

    @SerializedName("type")
    public String type;

    @SerializedName("word")
    public String word;

    public final int getDeepThink() {
        return this.deepThink;
    }

    public final String getTimeCheck() {
        return this.timeCheck;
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

    public final boolean isFrequentHist() {
        return this.isFrequentHist;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHistoryDTO(word=");
        sb.append(this.word);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", timeCheck=");
        sb.append(this.timeCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDeepThink(int i) {
        this.deepThink = i;
    }

    public final void setFrequentHist(boolean z) {
        this.isFrequentHist = z;
    }

    public final void setTimeCheck(String str) {
        this.timeCheck = str;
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
}
