package com.umeng.ut.a;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class a {
    public static final a a = new a();
    public Context b;
    public long c;

    public static a a() {
        return a;
    }

    public Context b() {
        return this.b;
    }

    public long c() {
        return System.currentTimeMillis() + this.c;
    }

    public String d() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(c());
        return StringBuilderCache.release(sb);
    }

    public void a(long j) {
        this.c = j - System.currentTimeMillis();
    }

    public synchronized void a(Context context) {
        if (this.b == null) {
            if (context == null) {
                return;
            }
            if (context.getApplicationContext() != null) {
                this.b = context.getApplicationContext();
            } else {
                this.b = context;
            }
        }
    }
}
