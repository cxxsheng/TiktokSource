package com.bytedance.helios.statichook.api;

/* loaded from: classes21.dex */
public class Result {
    public boolean intercept;
    public Object returnValue;

    public Object getReturnValue() {
        return this.returnValue;
    }

    public boolean isIntercept() {
        return this.intercept;
    }

    public void setIntercept(boolean z) {
        this.intercept = z;
    }

    public void setReturnValue(Object obj) {
        this.returnValue = obj;
    }

    public Result(boolean z, Object obj) {
        this.intercept = z;
        this.returnValue = obj;
    }
}
