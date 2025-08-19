package com.ss.android.ugc.aweme.hamlet.impl.net.unity;

/* loaded from: classes.dex */
public class HamletUnityResponse<T> {
    public int code;
    public T data;
    public String message;

    public HamletUnityResponse(int i, String str, T t2) {
        this.code = i;
        this.message = str;
        this.data = t2;
    }
}
