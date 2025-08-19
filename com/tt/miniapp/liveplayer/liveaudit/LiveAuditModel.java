package com.tt.miniapp.liveplayer.liveaudit;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiveAuditModel {
    public final String auditId;
    public final int componentId;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.componentId), this.auditId, this.url};
    }

    public final LiveAuditModel copy(int i, String auditId, String url) {
        Intrinsics.checkNotNullParameter(auditId, "auditId");
        Intrinsics.checkNotNullParameter(url, "url");
        return new LiveAuditModel(i, auditId, url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveAuditModel) {
            return CheckNpe.checkEqual(((LiveAuditModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveAuditModel:%s,%s,%s", getObjects());
    }

    public final String getAuditId() {
        return this.auditId;
    }

    public final int getComponentId() {
        return this.componentId;
    }

    public final String getUrl() {
        return this.url;
    }

    public LiveAuditModel(int i, String auditId, String url) {
        Intrinsics.checkNotNullParameter(auditId, "auditId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.componentId = i;
        this.auditId = auditId;
        this.url = url;
    }
}
