package com.huawei.updatesdk.a.b.d.a;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class d extends b {
    public int httpRespondeCode;
    public String reason;
    public int rtnCode_;
    public int responseCode = 1;
    public a errCause = a.NORMAL;

    public enum a {
        NORMAL,
        NO_NETWORK,
        JSON_ERROR,
        PARAM_ERROR,
        IO_EXCEPTION,
        CONNECT_EXCEPTION,
        UNKNOWN_EXCEPTION,
        NO_PROGUARD
    }

    public int a() {
        return this.responseCode;
    }

    public void a(int i) {
        this.responseCode = i;
    }

    public void a(a aVar) {
        this.errCause = aVar;
    }

    public void a(String str) {
        this.reason = str;
    }

    public int b() {
        return this.httpRespondeCode;
    }

    public void b(int i) {
        this.httpRespondeCode = i;
    }

    public int c() {
        return this.rtnCode_;
    }

    public a d() {
        return this.errCause;
    }

    public String e() {
        return this.reason;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" { \n\tresponseCode: ");
        sb.append(a());
        sb.append("\n\trtnCode_: ");
        sb.append(c());
        sb.append("\n\terrCause: ");
        sb.append(d());
        sb.append("\n}");
        return StringBuilderCache.release(sb);
    }
}
