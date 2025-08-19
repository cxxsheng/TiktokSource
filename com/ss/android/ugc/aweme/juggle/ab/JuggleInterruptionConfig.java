package com.ss.android.ugc.aweme.juggle.ab;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class JuggleInterruptionConfig {
    public final long correspondInterval;
    public final long modalInterval;
    public final boolean modalPrintStack;
    public final long touchDeduplicateInterval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.modalInterval), Boolean.valueOf(this.modalPrintStack), Long.valueOf(this.correspondInterval), Long.valueOf(this.touchDeduplicateInterval)};
    }

    public final JuggleInterruptionConfig copy(long j, boolean z, long j2, long j3) {
        return new JuggleInterruptionConfig(j, z, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JuggleInterruptionConfig) {
            return CheckNpe.checkEqual(((JuggleInterruptionConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("JuggleInterruptionConfig:%s,%s,%s,%s", getObjects());
    }

    public final long getCorrespondInterval() {
        return this.correspondInterval;
    }

    public final long getModalInterval() {
        return this.modalInterval;
    }

    public final boolean getModalPrintStack() {
        return this.modalPrintStack;
    }

    public final long getTouchDeduplicateInterval() {
        return this.touchDeduplicateInterval;
    }

    public JuggleInterruptionConfig() {
        this(Long.MAX_VALUE, false, Long.MAX_VALUE, 0L);
    }

    public JuggleInterruptionConfig(long j, boolean z, long j2, long j3) {
        this.modalInterval = j;
        this.modalPrintStack = z;
        this.correspondInterval = j2;
        this.touchDeduplicateInterval = j3;
    }
}
