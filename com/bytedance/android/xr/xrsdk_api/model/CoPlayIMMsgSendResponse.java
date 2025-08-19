package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CoPlayIMMsgSendResponse {
    public final int err_no;
    public final String err_tips;
    public final String message;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.err_no), this.message, this.err_tips};
    }

    public final CoPlayIMMsgSendResponse copy(int i, String message, String err_tips) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        return new CoPlayIMMsgSendResponse(i, message, err_tips);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoPlayIMMsgSendResponse) {
            return CheckNpe.checkEqual(((CoPlayIMMsgSendResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoPlayIMMsgSendResponse:%s,%s,%s", getObjects());
    }

    public final int getErr_no() {
        return this.err_no;
    }

    public final String getErr_tips() {
        return this.err_tips;
    }

    public final String getMessage() {
        return this.message;
    }

    public CoPlayIMMsgSendResponse(int i, String message, String err_tips) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        this.err_no = i;
        this.message = message;
        this.err_tips = err_tips;
    }
}
