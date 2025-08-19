package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class AwemeStatisticsResponse implements Serializable {

    @SerializedName("status_msg")
    public String message;

    @SerializedName("statistics_list")
    public List<AwemeStatisticsBackup> statisticsList;

    @SerializedName("status_code")
    public Integer status = 0;

    public final String getMessage() {
        return this.message;
    }

    public final List<AwemeStatisticsBackup> getStatisticsList() {
        return this.statisticsList;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeStatisticsResponse(status=");
        sb.append(this.status);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", statisticsList=");
        sb.append(this.statisticsList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatisticsList(List<AwemeStatisticsBackup> list) {
        this.statisticsList = list;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }
}
