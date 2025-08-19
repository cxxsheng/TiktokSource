package com.ss.android.ugc.aweme.task.core.model;

import X.C1104920ekZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProvideTaskData {

    @SerializedName("provide_task")
    public final C1104920ekZ provideTask;

    public final ProvideTaskData copy(C1104920ekZ c1104920ekZ) {
        return new ProvideTaskData(c1104920ekZ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProvideTaskData) && Intrinsics.areEqual(this.provideTask, ((ProvideTaskData) obj).provideTask);
    }

    public int hashCode() {
        C1104920ekZ c1104920ekZ = this.provideTask;
        if (c1104920ekZ == null) {
            return 0;
        }
        return c1104920ekZ.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProvideTaskData(provideTask=");
        sb.append(this.provideTask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104920ekZ getProvideTask() {
        return this.provideTask;
    }

    public ProvideTaskData() {
        this(null);
    }

    public ProvideTaskData(C1104920ekZ c1104920ekZ) {
        this.provideTask = c1104920ekZ;
    }
}
