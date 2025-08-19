package com.ss.android.ugc.aweme.im.service.share.model;

import X.C1082410eAG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveFeedShareTask implements Serializable {
    public static final C1082410eAG Companion = new C1082410eAG();

    @SerializedName("biz_type")
    public final String bizType;

    @SerializedName("white_list")
    public final List<Long> friendWhiteList;

    @SerializedName("task_id")
    public final Long taskId;

    @SerializedName("task_key")
    public final String taskKey;

    public final IncentiveFeedShareTask copy(List<Long> list, String str, Long l, String str2) {
        return new IncentiveFeedShareTask(list, str, l, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncentiveFeedShareTask)) {
            return false;
        }
        IncentiveFeedShareTask incentiveFeedShareTask = (IncentiveFeedShareTask) obj;
        return Intrinsics.areEqual(this.friendWhiteList, incentiveFeedShareTask.friendWhiteList) && Intrinsics.areEqual(this.bizType, incentiveFeedShareTask.bizType) && Intrinsics.areEqual(this.taskId, incentiveFeedShareTask.taskId) && Intrinsics.areEqual(this.taskKey, incentiveFeedShareTask.taskKey);
    }

    public int hashCode() {
        List<Long> list = this.friendWhiteList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.bizType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.taskId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.taskKey;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveFeedShareTask(friendWhiteList=");
        sb.append(this.friendWhiteList);
        sb.append(", bizType=");
        sb.append(this.bizType);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", taskKey=");
        sb.append(this.taskKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final List<Long> getFriendWhiteList() {
        return this.friendWhiteList;
    }

    public final Long getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public IncentiveFeedShareTask(List<Long> list, String str, Long l, String str2) {
        this.friendWhiteList = list;
        this.bizType = str;
        this.taskId = l;
        this.taskKey = str2;
    }
}
