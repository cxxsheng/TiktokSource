package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes21.dex */
public final class AnchorExtra {
    public int anchorCheckCount;
    public Set<Object> floatingViewEvents;
    public Set<Object> historyFloatingViewEvents;
    public long lastAnchorCheckTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.anchorCheckCount), Long.valueOf(this.lastAnchorCheckTime), this.floatingViewEvents, this.historyFloatingViewEvents};
    }

    public final AnchorExtra copy(int i, long j, Set<Object> set, Set<Object> set2) {
        return new AnchorExtra(i, j, set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorExtra) {
            return CheckNpe.checkEqual(((AnchorExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorExtra:%s,%s,%s,%s", getObjects());
    }

    public final int getAnchorCheckCount() {
        return this.anchorCheckCount;
    }

    public final Set<Object> getFloatingViewEvents() {
        return this.floatingViewEvents;
    }

    public final Set<Object> getHistoryFloatingViewEvents() {
        return this.historyFloatingViewEvents;
    }

    public final long getLastAnchorCheckTime() {
        return this.lastAnchorCheckTime;
    }

    public AnchorExtra() {
        this(0, 0L, new LinkedHashSet(), new LinkedHashSet());
    }

    public final void setAnchorCheckCount(int i) {
        this.anchorCheckCount = i;
    }

    public final void setFloatingViewEvents(Set<Object> set) {
        this.floatingViewEvents = set;
    }

    public final void setHistoryFloatingViewEvents(Set<Object> set) {
        this.historyFloatingViewEvents = set;
    }

    public final void setLastAnchorCheckTime(long j) {
        this.lastAnchorCheckTime = j;
    }

    public AnchorExtra(int i, long j, Set<Object> set, Set<Object> set2) {
        this.anchorCheckCount = i;
        this.lastAnchorCheckTime = j;
        this.floatingViewEvents = set;
        this.historyFloatingViewEvents = set2;
    }
}
