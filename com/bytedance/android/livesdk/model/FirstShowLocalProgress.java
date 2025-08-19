package com.bytedance.android.livesdk.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class FirstShowLocalProgress {
    public final boolean clickLatest;
    public final long duration;
    public final long ts;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.duration), Boolean.valueOf(this.clickLatest), Long.valueOf(this.ts)};
    }

    public final FirstShowLocalProgress copy(long j, boolean z, long j2) {
        return new FirstShowLocalProgress(j, z, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FirstShowLocalProgress) {
            return CheckNpe.checkEqual(((FirstShowLocalProgress) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FirstShowLocalProgress:%s,%s,%s", getObjects());
    }

    public final boolean getClickLatest() {
        return this.clickLatest;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getTs() {
        return this.ts;
    }

    public FirstShowLocalProgress(long j, boolean z, long j2) {
        this.duration = j;
        this.clickLatest = z;
        this.ts = j2;
    }
}
