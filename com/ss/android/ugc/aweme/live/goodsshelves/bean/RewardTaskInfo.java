package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RewardTaskInfo implements Serializable {

    @SerializedName("reward_task_text")
    public final String reward_task_text;

    public final RewardTaskInfo copy(String str) {
        return new RewardTaskInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RewardTaskInfo) && Intrinsics.areEqual(this.reward_task_text, ((RewardTaskInfo) obj).reward_task_text);
    }

    public int hashCode() {
        String str = this.reward_task_text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardTaskInfo(reward_task_text=");
        sb.append(this.reward_task_text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getReward_task_text() {
        return this.reward_task_text;
    }

    public RewardTaskInfo() {
        this(null);
    }

    public RewardTaskInfo(String str) {
        this.reward_task_text = str;
    }
}
