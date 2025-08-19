package com.ss.android.ugc.aweme.local_test.services.entertainment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdInsertDebugApiInfo {
    public boolean isExpand;
    public final String path;
    public final Map<String, String> resp;
    public final long time;

    private Object[] getObjects() {
        return new Object[]{this.path, this.resp, Long.valueOf(this.time), Boolean.valueOf(this.isExpand)};
    }

    public final AdInsertDebugApiInfo copy(String path, Map<String, String> resp, long j, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return new AdInsertDebugApiInfo(path, resp, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdInsertDebugApiInfo) {
            return CheckNpe.checkEqual(((AdInsertDebugApiInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdInsertDebugApiInfo:%s,%s,%s,%s", getObjects());
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getResp() {
        return this.resp;
    }

    public final long getTime() {
        return this.time;
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final void setExpand(boolean z) {
        this.isExpand = z;
    }

    public AdInsertDebugApiInfo(String path, Map<String, String> resp, long j, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.path = path;
        this.resp = resp;
        this.time = j;
        this.isExpand = z;
    }
}
