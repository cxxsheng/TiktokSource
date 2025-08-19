package com.bytedance.mt.protector.net_protector;

import X.C461800Hx1;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class ErrorInfo {
    public static final C461800Hx1 Companion = new Object() { // from class: X.0Hx1
    };
    public final int errorCode;
    public final String errorMsg;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.errorCode), this.errorMsg};
    }

    public final ErrorInfo copy(int i, String str) {
        return new ErrorInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ErrorInfo) {
            return CheckNpe.checkEqual(((ErrorInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ErrorInfo:%s,%s", getObjects());
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public ErrorInfo() {
        this(1, "success");
    }

    public ErrorInfo(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }
}
