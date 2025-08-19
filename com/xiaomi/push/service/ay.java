package com.xiaomi.push.service;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class ay implements aa {
    public static volatile ay a;

    /* renamed from: a, reason: collision with other field name */
    public long f1056a;

    /* renamed from: a, reason: collision with other field name */
    public Context f1057a;

    /* renamed from: a, reason: collision with other field name */
    public SharedPreferences f1058a;

    /* renamed from: a, reason: collision with other field name */
    public ConcurrentHashMap<String, a> f1059a = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with other field name */
    public volatile boolean f1060a;

    public static abstract class a implements Runnable {
        public CallbackRunnable _d_p;
        public long a;

        /* renamed from: a, reason: collision with other field name */
        public String f1061a;

        public abstract void a(ay ayVar);

        @Override // java.lang.Runnable
        public void run() {
            if (ay.a != null) {
                Context context = ay.a.f1057a;
                if (!com.xiaomi.push.at.c(context)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferences = ay.a.f1058a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(":ts-");
                sb.append(this.f1061a);
                if (jCurrentTimeMillis - sharedPreferences.getLong(StringBuilderCache.release(sb), 0L) > this.a || com.xiaomi.push.aa.a(context)) {
                    SharedPreferences.Editor editorEdit = ay.a.f1058a.edit();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(":ts-");
                    sb2.append(this.f1061a);
                    com.xiaomi.push.o.a(editorEdit.putLong(StringBuilderCache.release(sb2), System.currentTimeMillis()));
                    a(ay.a);
                }
            }
        }

        public a(String str, long j) {
            this.f1061a = str;
            this.a = j;
        }
    }

    @Override // com.xiaomi.push.service.aa
    /* renamed from: a, reason: collision with other method in class */
    public void mo1791a() {
        if (this.f1060a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f1056a < 3600000) {
            return;
        }
        this.f1056a = jCurrentTimeMillis;
        this.f1060a = true;
        com.xiaomi.push.ad.a(this.f1057a).a(new Runnable() { // from class: com.xiaomi.push.service.ay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator it = ay.this.f1059a.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).run();
                    }
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("Sync job exception :", e.getMessage()));
                }
                ay.this.f1060a = false;
            }
        }, (int) (Math.random() * 10.0d));
    }

    public ay(Context context) {
        this.f1057a = context.getApplicationContext();
        this.f1058a = KevaSpAopHook.getSharedPreferences(context, SyncSampleEntry.TYPE, 0);
    }

    public static ay a(Context context) {
        if (a == null) {
            synchronized (ay.class) {
                if (a == null) {
                    a = new ay(context);
                }
            }
        }
        return a;
    }

    public void a(a aVar) {
        if (this.f1059a.putIfAbsent(aVar.f1061a, aVar) == null) {
            com.xiaomi.push.ad.a(this.f1057a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f1058a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    public void a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = a.f1058a.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        com.xiaomi.push.o.a(editorEdit.putString(StringBuilderCache.release(sb), str3));
    }
}
