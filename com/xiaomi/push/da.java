package com.xiaomi.push;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.ae;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class da {
    public static volatile da a;

    /* renamed from: a, reason: collision with other field name */
    public Context f337a;

    /* renamed from: a, reason: collision with other field name */
    public final ConcurrentLinkedQueue<b> f338a;

    public class a extends b {
        @Override // com.xiaomi.push.da.b, com.xiaomi.push.ae.b
        public void b() {
            da.this.b();
        }

        public a() {
            super();
        }
    }

    public class b extends ae.b {
        public long a = System.currentTimeMillis();

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.ae.b
        public void b() {
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m1338b() {
            if (System.currentTimeMillis() - this.a > 172800000) {
                return true;
            }
            return false;
        }

        public b() {
        }
    }

    public class c extends b {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public File f347a;

        /* renamed from: a, reason: collision with other field name */
        public String f348a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f349a;
        public String b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f350b;

        @Override // com.xiaomi.push.da.b
        public boolean a() {
            if (!at.d(da.this.f337a)) {
                if (this.f350b && at.m1225a(da.this.f337a)) {
                    return true;
                }
                return false;
            }
            return true;
        }

        @Override // com.xiaomi.push.da.b, com.xiaomi.push.ae.b
        public void b() {
            try {
                if (c()) {
                    HashMap map = new HashMap();
                    map.put("uid", com.xiaomi.push.service.ax.m1784a());
                    map.put("token", this.b);
                    map.put("net", at.m1221a(da.this.f337a));
                    at.a(this.f348a, map, this.f347a, "file");
                }
                this.f349a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.ae.b
        /* renamed from: c, reason: collision with other method in class */
        public void mo1339c() {
            if (!this.f349a) {
                int i = this.a + 1;
                this.a = i;
                if (i < 3) {
                    da.this.f338a.add(this);
                }
            }
            if (this.f349a || this.a >= 3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.f347a);
            }
            da.this.a((1 << this.a) * 1000);
        }

        private boolean c() throws JSONException {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(da.this.f337a, "log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = JSONObjectProtectorUtils.getLong(jSONObject, "time");
                i = JSONObjectProtectorUtils.getInt(jSONObject, "times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis < 86400000) {
                if (i > 10) {
                    return false;
                }
                i2 = i;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).commit();
                return true;
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c(O.C("JSONException on put ", e.getMessage()));
                return true;
            }
        }

        public c(String str, String str2, File file, boolean z) {
            super();
            this.f348a = str;
            this.b = str2;
            this.f347a = file;
            this.f350b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.f337a));
            sb.append("/.logcache");
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    private void c() {
        while (!this.f338a.isEmpty()) {
            b bVarPeek = this.f338a.peek();
            if (bVarPeek != null) {
                if (bVarPeek.m1338b() || this.f338a.size() > 6) {
                    com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                    this.f338a.remove(bVarPeek);
                } else {
                    return;
                }
            }
        }
    }

    public void a() {
        c();
        a(0L);
    }

    public da(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f338a = concurrentLinkedQueue;
        this.f337a = context;
        concurrentLinkedQueue.add(new a());
        b(0L);
    }

    private void b(long j) {
        if (!this.f338a.isEmpty()) {
            fx.a(new ae.b() { // from class: com.xiaomi.push.da.2
                public ae.b a;

                @Override // com.xiaomi.push.ae.b
                /* renamed from: c */
                public void mo1339c() {
                    ae.b bVar = this.a;
                    if (bVar != null) {
                        bVar.mo1339c();
                    }
                }

                @Override // com.xiaomi.push.ae.b
                public void b() {
                    b bVar = (b) da.this.f338a.peek();
                    if (bVar != null && bVar.a()) {
                        if (da.this.f338a.remove(bVar)) {
                            this.a = bVar;
                        }
                        ae.b bVar2 = this.a;
                        if (bVar2 != null) {
                            bVar2.b();
                        }
                    }
                }
            }, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b bVarPeek = this.f338a.peek();
        if (bVarPeek != null && bVarPeek.a()) {
            b(j);
        }
    }

    public static da a(Context context) {
        if (a == null) {
            synchronized (da.class) {
                if (a == null) {
                    a = new da(context);
                }
            }
        }
        a.f337a = context;
        return a;
    }

    public void a(final String str, final String str2, final Date date, final Date date2, final int i, final boolean z) {
        this.f338a.add(new b() { // from class: com.xiaomi.push.da.1

            /* renamed from: a, reason: collision with other field name */
            public File f340a;

            @Override // com.xiaomi.push.ae.b
            /* renamed from: c */
            public void mo1339c() {
                File file = this.f340a;
                if (file != null && file.exists()) {
                    da.this.f338a.add(da.this.new c(str, str2, this.f340a, z));
                }
                da.this.a(0L);
            }

            @Override // com.xiaomi.push.da.b, com.xiaomi.push.ae.b
            public void b() {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(da.this.f337a));
                    sb.append("/.logcache");
                    File file = new File(StringBuilderCache.release(sb));
                    if (!u.m1843a(file)) {
                        return;
                    }
                    file.mkdirs();
                    if (file.isDirectory()) {
                        cz czVar = new cz();
                        czVar.a(i);
                        this.f340a = czVar.a(da.this.f337a, date, date2, file);
                    }
                } catch (NullPointerException unused) {
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }
        });
        b(0L);
    }
}
