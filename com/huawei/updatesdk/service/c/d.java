package com.huawei.updatesdk.service.c;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.c.c;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class d extends ConcurrentHashMap<String, b> {
    public int a;

    public enum a {
        INSTALL_TYPE
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b put(String str, b bVar) {
        if (bVar == null) {
            return null;
        }
        if (-1 != bVar.b()) {
            int i = this.a + 1;
            this.a = i;
            bVar.a(i);
        }
        if (bVar.e() == c.b.INSTALL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre_hispace_install_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        super.remove(str);
        return (b) super.put(str, bVar);
    }

    public b a(String str, a aVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre_hispace_install_");
        sb.append(str);
        return (b) super.get(StringBuilderCache.release(sb));
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return super.hashCode();
    }
}
