package com.sina.weibo.sdk.network.base;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class RequestResult<T> {
    public Exception e;
    public ArrayList<Object> interceptResult;
    public T response;

    public Exception getE() {
        return this.e;
    }

    public ArrayList<Object> getInterceptResult() {
        return this.interceptResult;
    }

    public T getResponse() {
        return this.response;
    }

    public void setE(Exception exc) {
        this.e = exc;
    }

    public void setInterceptResult(ArrayList<Object> arrayList) {
        this.interceptResult = arrayList;
    }

    public void setResponse(T t2) {
        this.response = t2;
    }
}
