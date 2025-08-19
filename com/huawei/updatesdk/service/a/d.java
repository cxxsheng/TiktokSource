package com.huawei.updatesdk.service.a;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class d extends com.huawei.updatesdk.a.b.d.a.d {
    @Override // com.huawei.updatesdk.a.b.d.a.d
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" {\n\tresponseCode: ");
        sb.append(a());
        sb.append("\n\trtnCode_: ");
        sb.append(c());
        sb.append("\n}");
        return StringBuilderCache.release(sb);
    }
}
