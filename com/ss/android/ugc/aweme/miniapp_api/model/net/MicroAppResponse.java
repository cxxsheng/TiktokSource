package com.ss.android.ugc.aweme.miniapp_api.model.net;

import java.util.ArrayList;

/* loaded from: classes35.dex */
public class MicroAppResponse {
    public int code = -1;
    public String data;
    public ArrayList<MicroAppHttpHeader> mResponseHeaders;
    public String message;
    public byte[] rawData;
    public Throwable throwable;

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public byte[] getRawData() {
        byte[] bArr = this.rawData;
        if (bArr != null) {
            return bArr;
        }
        String str = this.data;
        if (str != null) {
            return str.getBytes();
        }
        return null;
    }

    public ArrayList<MicroAppHttpHeader> headers() {
        if (this.mResponseHeaders == null) {
            this.mResponseHeaders = new ArrayList<>();
        }
        return this.mResponseHeaders;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setThrowable(Throwable th) {
        this.throwable = th;
    }
}
