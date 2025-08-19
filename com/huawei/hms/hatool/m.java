package com.huawei.hms.hatool;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class m {
    public k a;
    public k b;
    public k c;
    public k d;

    public m(String str) {
    }

    public k a() {
        return this.c;
    }

    public k a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HiAnalyticsInstData.getConfig(type): wrong type: ");
        sb.append(str);
        y.f("hmsSdk", StringBuilderCache.release(sb));
        return null;
    }

    public void a(k kVar) {
        this.a = kVar;
    }

    public k b() {
        return this.a;
    }

    public void b(k kVar) {
        this.b = kVar;
    }

    public k c() {
        return this.b;
    }

    public k d() {
        return this.d;
    }
}
