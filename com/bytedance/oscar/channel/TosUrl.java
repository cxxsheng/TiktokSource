package com.bytedance.oscar.channel;

/* loaded from: classes.dex */
public final class TosUrl {
    public int code;
    public String data = "";
    public boolean success;

    public final int getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
