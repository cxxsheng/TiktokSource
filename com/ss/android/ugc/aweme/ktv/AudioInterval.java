package com.ss.android.ugc.aweme.ktv;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class AudioInterval implements Serializable {
    public long end;
    public long start;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.start), Long.valueOf(this.end)};
    }

    public final AudioInterval copy(long j, long j2) {
        return new AudioInterval(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AudioInterval) {
            return CheckNpe.checkEqual(((AudioInterval) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AudioInterval:%s,%s", getObjects());
    }

    public final long getEnd() {
        return this.end;
    }

    public final long getStart() {
        return this.start;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public AudioInterval(long j, long j2) {
        this.start = j;
        this.end = j2;
    }
}
