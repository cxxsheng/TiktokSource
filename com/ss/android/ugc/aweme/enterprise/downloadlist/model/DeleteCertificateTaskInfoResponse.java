package com.ss.android.ugc.aweme.enterprise.downloadlist.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DeleteCertificateTaskInfoResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.statusCode)};
    }

    public final DeleteCertificateTaskInfoResponse copy(int i) {
        return new DeleteCertificateTaskInfoResponse(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DeleteCertificateTaskInfoResponse) {
            return CheckNpe.checkEqual(((DeleteCertificateTaskInfoResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DeleteCertificateTaskInfoResponse:%s", LIZ());
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public DeleteCertificateTaskInfoResponse() {
        this(0);
    }

    public DeleteCertificateTaskInfoResponse(int i) {
        this.statusCode = i;
    }
}
