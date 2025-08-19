package com.huawei.updatesdk.service.a;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class c extends com.huawei.updatesdk.a.b.d.a.c {
    public int isUpdateSdk_ = 1;
    public String locale_;
    public int serviceType_;
    public String ts_;

    private void d(String str) {
        this.ts_ = str;
    }

    @Override // com.huawei.updatesdk.a.b.d.a.c
    public void c() {
        d(String.valueOf(System.currentTimeMillis()));
    }

    public void n(String str) {
        this.locale_ = str;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" {\n\tmethod_: ");
        sb.append(a());
        sb.append("\n}");
        return StringBuilderCache.release(sb);
    }
}
