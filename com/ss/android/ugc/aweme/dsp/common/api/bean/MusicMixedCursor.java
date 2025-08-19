package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class MusicMixedCursor {
    public long collectedCursor;
    public long createdCursor;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.createdCursor), Long.valueOf(this.collectedCursor)};
    }

    public final MusicMixedCursor copy(long j, long j2) {
        return new MusicMixedCursor(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicMixedCursor) {
            return CheckNpe.checkEqual(((MusicMixedCursor) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicMixedCursor:%s,%s", getObjects());
    }

    public final long getCollectedCursor() {
        return this.collectedCursor;
    }

    public final long getCreatedCursor() {
        return this.createdCursor;
    }

    public MusicMixedCursor() {
        this(0L, 0L);
    }

    public final void setCollectedCursor(long j) {
        this.collectedCursor = j;
    }

    public final void setCreatedCursor(long j) {
        this.createdCursor = j;
    }

    public MusicMixedCursor(long j, long j2) {
        this.createdCursor = j;
        this.collectedCursor = j2;
    }
}
