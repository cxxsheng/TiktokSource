package com.ta.a;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class a {
    public static final a a = new a();

    /* renamed from: a, reason: collision with other field name */
    public long f81a;
    public Context mContext;

    public static a a() {
        return a;
    }

    public Context getContext() {
        return this.mContext;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1039a() {
        return System.currentTimeMillis() + this.f81a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1040a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(m1039a());
        return StringBuilderCache.release(sb);
    }

    public void a(long j) {
        this.f81a = j - System.currentTimeMillis();
    }

    public synchronized void a(Context context) {
        if (this.mContext == null) {
            if (context == null) {
                return;
            }
            if (context.getApplicationContext() != null) {
                this.mContext = context.getApplicationContext();
            } else {
                this.mContext = context;
            }
        }
    }
}
