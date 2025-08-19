package com.bytedance.sysoptimizer;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class Bean implements Serializable {
    public String a;
    public int b;
    public float c;
    public double d;
    public boolean e;
    public byte f;
    public char g;
    public short h;
    public long i;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bean{a='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", c=");
        sb.append(this.c);
        sb.append(", d=");
        sb.append(this.d);
        sb.append(", e=");
        sb.append(this.e);
        sb.append(", f=");
        sb.append((int) this.f);
        sb.append(", g=");
        sb.append(this.g);
        sb.append(", h=");
        sb.append((int) this.h);
        sb.append(", i=");
        sb.append(this.i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
