package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class hw {
    public final byte a;

    /* renamed from: a, reason: collision with other field name */
    public final String f930a;

    /* renamed from: a, reason: collision with other field name */
    public final short f931a;

    public hw() {
        this("", (byte) 0, (short) 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<TField name:'");
        sb.append(this.f930a);
        sb.append("' type:");
        sb.append((int) this.a);
        sb.append(" field-id:");
        sb.append((int) this.f931a);
        sb.append(">");
        return StringBuilderCache.release(sb);
    }

    public hw(String str, byte b, short s) {
        this.f930a = str;
        this.a = b;
        this.f931a = s;
    }
}
