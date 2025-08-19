package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class ThreadMessageInitConfig {

    @SerializedName("pull_thread_limit")
    public final int LIZ;

    @SerializedName("pull_msg_limit")
    public final int LIZIZ;

    @SerializedName("init_thread_limit")
    public final int LIZJ;

    @SerializedName("init_thread_time_limit")
    public final long LIZLLL;

    @SerializedName("task_schedule_opt")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThreadMessageInitConfig) {
            return CheckNpe.checkEqual(((ThreadMessageInitConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadMessageInitConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public ThreadMessageInitConfig() {
        this(0, 0, UserPublishActiveness.INVALID_VALUE, Long.MAX_VALUE, false);
    }

    public ThreadMessageInitConfig(int i, int i2, int i3, long j, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = j;
        this.LJ = z;
    }
}
