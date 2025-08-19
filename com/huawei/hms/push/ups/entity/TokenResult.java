package com.huawei.hms.push.ups.entity;

/* loaded from: classes3.dex */
public class TokenResult extends CodeResult {
    public String c;

    public String getToken() {
        return this.c;
    }

    public TokenResult() {
    }

    public TokenResult(int i) {
        super(i);
    }

    public void setToken(String str) {
        this.c = str;
    }

    public TokenResult(String str) {
        this.c = str;
    }

    public TokenResult(int i, String str) {
        super(i, str);
    }
}
