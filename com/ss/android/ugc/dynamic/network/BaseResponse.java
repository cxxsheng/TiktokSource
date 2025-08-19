package com.ss.android.ugc.dynamic.network;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class BaseResponse<T> {

    @SerializedName("status_code")
    public int code;

    @SerializedName("data")
    public T data;

    @SerializedName("status_msg")
    public String message;

    @SerializedName("show_msg")
    public String showMessage;

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getShowMessage() {
        return this.showMessage;
    }

    public BaseResponse() {
        this(0, "", "", null);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(T t2) {
        this.data = t2;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setShowMessage(String str) {
        this.showMessage = str;
    }

    public BaseResponse(int i, String str, String str2, T t2) {
        this.code = i;
        this.message = str;
        this.showMessage = str2;
        this.data = t2;
    }
}
