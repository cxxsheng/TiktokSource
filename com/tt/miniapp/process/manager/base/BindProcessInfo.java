package com.tt.miniapp.process.manager.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class BindProcessInfo {
    public final long bindTs;
    public final int processId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.bindTs), Integer.valueOf(this.processId)};
    }

    public final long component1() {
        return this.bindTs;
    }

    public final int component2() {
        return this.processId;
    }

    public final BindProcessInfo copy(long j, int i) {
        return new BindProcessInfo(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BindProcessInfo) {
            return CheckNpe.checkEqual(((BindProcessInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BindProcessInfo:%s,%s", getObjects());
    }

    public BindProcessInfo(long j, int i) {
        this.bindTs = j;
        this.processId = i;
    }
}
