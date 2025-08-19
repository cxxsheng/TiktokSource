package com.bytedance.bpea.cert.token;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class HybridValidationResult {
    public static final Companion Companion = new Companion();
    public final int errorCode;
    public final String errorMsg;
    public final String result;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{this.result, this.errorMsg, Integer.valueOf(this.errorCode)};
    }

    public final HybridValidationResult copy(String str, String str2, int i) {
        return new HybridValidationResult(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HybridValidationResult) {
            return CheckNpe.checkEqual(((HybridValidationResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HybridValidationResult:%s,%s,%s", getObjects());
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getResult() {
        return this.result;
    }

    public HybridValidationResult() {
        this("fail", "default_error_msg", -1);
    }

    public HybridValidationResult(String str, String str2, int i) {
        this.result = str;
        this.errorMsg = str2;
        this.errorCode = i;
    }
}
