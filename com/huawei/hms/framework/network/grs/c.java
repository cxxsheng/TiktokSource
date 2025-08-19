package com.huawei.hms.framework.network.grs;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.g.i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class c {
    public static final ExecutorService j = ExecutorsUtils.newSingleThreadExecutor("GRS_GrsClient-Init");
    public static AtomicInteger k = new AtomicInteger(0);
    public GrsBaseInfo a;
    public Context b;
    public h c;
    public com.huawei.hms.framework.network.grs.e.a d;
    public com.huawei.hms.framework.network.grs.e.c e;
    public com.huawei.hms.framework.network.grs.e.c f;
    public com.huawei.hms.framework.network.grs.a g;
    public FutureTask<Boolean> h;

    public class a implements Callable<Boolean> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ GrsBaseInfo b;

        public a(Context context, GrsBaseInfo grsBaseInfo) {
            this.a = context;
            this.b = grsBaseInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws NumberFormatException {
            c.this.c = new h();
            c cVar = c.this;
            Context context = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GrsApp.getInstance().getBrand("_"));
            sb.append("share_pre_grs_conf_");
            cVar.e = new com.huawei.hms.framework.network.grs.e.c(context, StringBuilderCache.release(sb));
            c cVar2 = c.this;
            Context context2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GrsApp.getInstance().getBrand("_"));
            sb2.append("share_pre_grs_services_");
            cVar2.f = new com.huawei.hms.framework.network.grs.e.c(context2, StringBuilderCache.release(sb2));
            c cVar3 = c.this;
            cVar3.d = new com.huawei.hms.framework.network.grs.e.a(cVar3.e, c.this.f, c.this.c);
            c cVar4 = c.this;
            cVar4.g = new com.huawei.hms.framework.network.grs.a(cVar4.a, c.this.d, c.this.c, c.this.f);
            if (c.k.incrementAndGet() <= 2 || com.huawei.hms.framework.network.grs.f.b.a(this.a.getPackageName(), c.this.a) == null) {
                new com.huawei.hms.framework.network.grs.f.b(this.a, this.b, true).a(this.b);
            }
            String strC = new com.huawei.hms.framework.network.grs.g.k.c(this.b, this.a).c();
            String strD = c.d();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("scan serviceSet is:");
            sb3.append(strC);
            Logger.v(strD, StringBuilderCache.release(sb3));
            String strA = c.this.f.a("services", "");
            String strA2 = i.a(strA, strC);
            if (!TextUtils.isEmpty(strA2)) {
                c.this.f.b("services", strA2);
                String strD2 = c.d();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("postList is:");
                sb4.append(StringUtils.anonymizeMessage(strA2));
                Logger.i(strD2, StringBuilderCache.release(sb4));
                String strD3 = c.d();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("currentServices:");
                sb5.append(StringUtils.anonymizeMessage(strA));
                Logger.i(strD3, StringBuilderCache.release(sb5));
                if (!strA2.equals(strA)) {
                    c.this.c.a(c.this.a.getGrsParasKey(true, true, this.a));
                    c.this.c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.b, this.a), (String) null, c.this.f);
                }
            }
            c cVar5 = c.this;
            cVar5.a(cVar5.e.a());
            c.this.d.b(this.b, this.a);
            return Boolean.TRUE;
        }
    }

    public c(Context context, GrsBaseInfo grsBaseInfo) {
        this.h = null;
        this.b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        a(grsBaseInfo);
        GrsBaseInfo grsBaseInfo2 = this.a;
        FutureTask<Boolean> futureTask = new FutureTask<>(new a(this.b, grsBaseInfo2));
        this.h = futureTask;
        j.execute(futureTask);
        Logger.i("c", "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s", com.huawei.hms.framework.network.grs.h.a.a(), grsBaseInfo2.getAppName(), grsBaseInfo.getRegCountry(), grsBaseInfo.getSerCountry(), grsBaseInfo.getIssueCountry());
    }

    public c(GrsBaseInfo grsBaseInfo) {
        this.h = null;
        a(grsBaseInfo);
    }

    private void a(GrsBaseInfo grsBaseInfo) {
        try {
            this.a = grsBaseInfo.m700clone();
        } catch (CloneNotSupportedException e) {
            Logger.w("c", "GrsClient catch CloneNotSupportedException", e);
            this.a = grsBaseInfo.copy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, ?> map) throws NumberFormatException {
        if (map == null || map.isEmpty()) {
            Logger.v("c", "sp's content is empty.");
            return;
        }
        for (String str : map.keySet()) {
            if (str.endsWith("time")) {
                String strA = this.e.a(str, "");
                long j2 = 0;
                if (!TextUtils.isEmpty(strA) && strA.matches("\\d+")) {
                    try {
                        j2 = Long.parseLong(strA);
                    } catch (NumberFormatException e) {
                        Logger.w("c", "convert expire time from String to Long catch NumberFormatException.", e);
                    }
                }
                if (!a(j2)) {
                    Logger.i("c", "init interface auto clear some invalid sp's data.");
                    String strSubstring = str.substring(0, str.length() - 4);
                    new StringBuilder();
                    String strC = O.C(strSubstring, "ETag");
                    this.e.a(strSubstring);
                    this.e.a(str);
                    this.e.a(strC);
                }
            }
        }
    }

    private boolean a(long j2) {
        return System.currentTimeMillis() - j2 <= 604800000;
    }

    public static /* synthetic */ String d() {
        return "c";
    }

    private boolean e() {
        String str;
        FutureTask<Boolean> futureTask = this.h;
        boolean zBooleanValue = false;
        if (futureTask == null) {
            return false;
        }
        try {
            zBooleanValue = futureTask.get(8L, TimeUnit.SECONDS).booleanValue();
            return zBooleanValue;
        } catch (InterruptedException e) {
            e = e;
            str = "init compute task interrupted.";
            Logger.w("c", str, e);
            return zBooleanValue;
        } catch (CancellationException unused) {
            Logger.i("c", "init compute task canceled.");
            return zBooleanValue;
        } catch (ExecutionException e2) {
            e = e2;
            str = "init compute task failed.";
            Logger.w("c", str, e);
            return zBooleanValue;
        } catch (TimeoutException unused2) {
            Logger.w("c", "init compute task timed out");
            return zBooleanValue;
        } catch (Exception e3) {
            e = e3;
            str = "init compute task occur unknown Exception";
            Logger.w("c", str, e);
            return zBooleanValue;
        }
    }

    public String a(String str, String str2) {
        if (this.a == null || str == null || str2 == null) {
            Logger.w("c", "invalid para!");
            return null;
        }
        if (e()) {
            return this.g.a(str, str2, this.b);
        }
        return null;
    }

    public Map<String, String> a(String str) {
        if (this.a != null && str != null) {
            return e() ? this.g.a(str, this.b) : new HashMap();
        }
        Logger.w("c", "invalid para!");
        return new HashMap();
    }

    public void a() {
        if (e()) {
            String grsParasKey = this.a.getGrsParasKey(true, true, this.b);
            this.e.a(grsParasKey);
            com.huawei.hms.framework.network.grs.e.c cVar = this.e;
            new StringBuilder();
            cVar.a(O.C(grsParasKey, "time"));
            com.huawei.hms.framework.network.grs.e.c cVar2 = this.e;
            new StringBuilder();
            cVar2.a(O.C(grsParasKey, "ETag"));
            this.c.a(grsParasKey);
        }
    }

    public void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        if (iQueryUrlsCallBack == null) {
            Logger.w("c", "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.a == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.g.a(str, iQueryUrlsCallBack, this.b);
        } else {
            Logger.i("c", "grs init task has not completed.");
            iQueryUrlsCallBack.onCallBackFail(-7);
        }
    }

    public void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        if (iQueryUrlCallBack == null) {
            Logger.w("c", "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.a == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.g.a(str, str2, iQueryUrlCallBack, this.b);
        } else {
            Logger.i("c", "grs init task has not completed.");
            iQueryUrlCallBack.onCallBackFail(-7);
        }
    }

    public boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass() && (obj instanceof c)) {
            return this.a.compare(((c) obj).a);
        }
        return false;
    }

    public boolean b() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!e() || (grsBaseInfo = this.a) == null || (context = this.b) == null) {
            return false;
        }
        this.d.a(grsBaseInfo, context);
        return true;
    }
}
