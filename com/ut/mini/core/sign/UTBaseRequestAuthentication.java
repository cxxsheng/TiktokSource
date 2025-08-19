package com.ut.mini.core.sign;

import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.j;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class UTBaseRequestAuthentication implements IUTRequestAuthentication {
    public boolean E;

    /* renamed from: X, reason: collision with root package name */
    public String f14201X;
    public String g;

    public UTBaseRequestAuthentication(String str, String str2) {
        this.g = str;
        this.f14201X = str2;
    }

    public UTBaseRequestAuthentication(String str, String str2, boolean z) {
        this.g = str;
        this.f14201X = str2;
        this.E = z;
    }

    public String getAppSecret() {
        return this.f14201X;
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.g;
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) {
        if (this.g == null || this.f14201X == null) {
            i.a("UTBaseRequestAuthentication", "There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(this.f14201X);
        return j.a(j.c(StringBuilderCache.release(sb).getBytes()));
    }

    public boolean isEncode() {
        return this.E;
    }
}
