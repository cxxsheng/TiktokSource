package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MatchKeepAliveResponse {
    public int err_no;
    public String err_tips;
    public final long interval;
    public String message;
    public final int user_status;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.err_no), this.message, this.err_tips, Long.valueOf(this.interval), Integer.valueOf(this.user_status)};
    }

    public final MatchKeepAliveResponse copy(int i, String message, String err_tips, long j, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        return new MatchKeepAliveResponse(i, message, err_tips, j, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MatchKeepAliveResponse) {
            return CheckNpe.checkEqual(((MatchKeepAliveResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MatchKeepAliveResponse:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getErr_no() {
        return this.err_no;
    }

    public final String getErr_tips() {
        return this.err_tips;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getUser_status() {
        return this.user_status;
    }

    public final void setErr_no(int i) {
        this.err_no = i;
    }

    public final void setErr_tips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.err_tips = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public MatchKeepAliveResponse(int i, String message, String err_tips, long j, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        this.err_no = i;
        this.message = message;
        this.err_tips = err_tips;
        this.interval = j;
        this.user_status = i2;
    }
}
