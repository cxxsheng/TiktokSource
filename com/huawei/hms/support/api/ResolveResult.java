package com.huawei.hms.support.api;

import com.huawei.hms.support.api.client.Result;

/* loaded from: classes3.dex */
public class ResolveResult<T> extends Result {
    public T entity;

    public T getValue() {
        return this.entity;
    }

    public ResolveResult() {
        this.entity = null;
    }

    public ResolveResult(T t2) {
        this.entity = t2;
    }
}
