package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RecommendConfig implements Serializable {
    public final boolean isCoin;
    public final String subText;
    public final String taskId;
    public final String taskKey;
    public final String taskName;

    public final RecommendConfig copy(boolean z, String str, String taskId, String taskKey, String taskName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        return new RecommendConfig(z, str, taskId, taskKey, taskName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendConfig)) {
            return false;
        }
        RecommendConfig recommendConfig = (RecommendConfig) obj;
        return this.isCoin == recommendConfig.isCoin && Intrinsics.areEqual(this.subText, recommendConfig.subText) && Intrinsics.areEqual(this.taskId, recommendConfig.taskId) && Intrinsics.areEqual(this.taskKey, recommendConfig.taskKey) && Intrinsics.areEqual(this.taskName, recommendConfig.taskName);
    }

    public int hashCode() {
        int i = (this.isCoin ? 1231 : 1237) * 31;
        String str = this.subText;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.taskId.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.taskName.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendConfig(isCoin=");
        sb.append(this.isCoin);
        sb.append(", subText=");
        sb.append(this.subText);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", taskKey=");
        sb.append(this.taskKey);
        sb.append(", taskName=");
        sb.append(this.taskName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final boolean isCoin() {
        return this.isCoin;
    }

    public RecommendConfig(boolean z, String str, String taskId, String taskKey, String taskName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.isCoin = z;
        this.subText = str;
        this.taskId = taskId;
        this.taskKey = taskKey;
        this.taskName = taskName;
    }
}
