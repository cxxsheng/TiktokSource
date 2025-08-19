package com.bytedance.android.xr.business.sync.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SyncDataWrapper {
    public final String syncData;
    public final int syncType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.syncType), this.syncData};
    }

    public final SyncDataWrapper copy(int i, String syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        return new SyncDataWrapper(i, syncData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncDataWrapper) {
            return CheckNpe.checkEqual(((SyncDataWrapper) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncDataWrapper:%s,%s", getObjects());
    }

    public final String getSyncData() {
        return this.syncData;
    }

    public final int getSyncType() {
        return this.syncType;
    }

    public SyncDataWrapper(int i, String syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        this.syncType = i;
        this.syncData = syncData;
    }
}
