package com.dragon.reader.lib.datalevel.model;

/* loaded from: classes43.dex */
public abstract class Result {
    public final boolean isSuccess;

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final boolean isFailure() {
        return !this.isSuccess;
    }

    public Result(boolean z) {
        this.isSuccess = z;
    }
}
