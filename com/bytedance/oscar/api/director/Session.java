package com.bytedance.oscar.api.director;

/* loaded from: classes21.dex */
public final class Session {
    public String error;
    public Boolean success;

    public final String getError() {
        return this.error;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setSuccess(Boolean bool) {
        this.success = bool;
    }
}
