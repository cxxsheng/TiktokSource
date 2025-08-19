package com.bytedance.mt.protector.net_protector;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class NetErrorInfo {
    public final int errorCode;
    public final String errorMsg;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.errorCode), this.errorMsg};
    }

    public final NetErrorInfo copy(int i, String str) {
        return new NetErrorInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetErrorInfo) {
            return CheckNpe.checkEqual(((NetErrorInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NetErrorInfo:%s,%s", getObjects());
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public NetErrorInfo(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }
}
