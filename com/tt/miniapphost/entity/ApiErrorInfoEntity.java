package com.tt.miniapphost.entity;

/* loaded from: classes30.dex */
public class ApiErrorInfoEntity {
    public StringBuilder mMsgBuilder = new StringBuilder();
    public Throwable mThrowable;

    public Throwable getThrowable() {
        return this.mThrowable;
    }

    public String getErrorMsg() {
        return this.mMsgBuilder.toString();
    }

    public void setThrowable(Throwable th) {
        this.mThrowable = th;
    }

    public ApiErrorInfoEntity append(Object obj) {
        this.mMsgBuilder.append(obj);
        return this;
    }
}
