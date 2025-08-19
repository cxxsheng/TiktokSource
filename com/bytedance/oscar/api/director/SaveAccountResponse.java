package com.bytedance.oscar.api.director;

/* loaded from: classes21.dex */
public final class SaveAccountResponse {
    public String error = "";
    public boolean success;

    public final String getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
