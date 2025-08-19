package com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BindFromChildResponse extends BaseResponse implements Serializable {

    @SerializedName("qr_status")
    public final int qr_status;

    public final BindFromChildResponse copy(int i) {
        return new BindFromChildResponse(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BindFromChildResponse) {
            return CheckNpe.checkEqual(((BindFromChildResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.qr_status)};
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("BindFromChildResponse:%s", getObjects());
    }

    public final int getQr_status() {
        return this.qr_status;
    }

    public BindFromChildResponse() {
        this(0);
    }

    public BindFromChildResponse(int i) {
        this.qr_status = i;
    }
}
