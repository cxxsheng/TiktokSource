package com.huawei.hms.framework.network.grs.g;

import O.O;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.h.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class c {
    public final GrsBaseInfo a;
    public final Context b;
    public final com.huawei.hms.framework.network.grs.e.a c;
    public d d;
    public final com.huawei.hms.framework.network.grs.g.k.c j;
    public com.huawei.hms.framework.network.grs.g.k.d k;
    public final Map<String, Future<d>> e = new ConcurrentHashMap(16);
    public final List<d> f = new CopyOnWriteArrayList();
    public final JSONArray g = new JSONArray();
    public final List<String> h = new CopyOnWriteArrayList();
    public final List<String> i = new CopyOnWriteArrayList();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f8182m = 1;

    public class a implements Callable<d> {
        public final /* synthetic */ ExecutorService a;
        public final /* synthetic */ String b;
        public final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;

        public a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
            this.a = executorService;
            this.b = str;
            this.c = cVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d call() {
            return c.this.b(this.a, this.b, this.c);
        }
    }

    public c(com.huawei.hms.framework.network.grs.g.k.c cVar, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.j = cVar;
        this.a = cVar.b();
        this.b = cVar.a();
        this.c = aVar;
        c();
        d();
    }

    private d a(ExecutorService executorService, List<String> list, String str, com.huawei.hms.framework.network.grs.e.c cVar) throws ExecutionException, InterruptedException, TimeoutException {
        d dVar;
        d dVar2 = null;
        for (int i = 0; i < list.size(); i++) {
            String str2 = list.get(i);
            if (!TextUtils.isEmpty(str2)) {
                Future<d> futureSubmit = executorService.submit(new com.huawei.hms.framework.network.grs.g.a(str2, i, this, this.b, str, this.a, cVar).g());
                this.e.put(str2, futureSubmit);
                try {
                    dVar = futureSubmit.get(this.f8182m, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e = e;
                } catch (CancellationException unused) {
                } catch (ExecutionException e2) {
                    e = e2;
                } catch (TimeoutException unused2) {
                }
                if (dVar != null) {
                    try {
                    } catch (InterruptedException e3) {
                        e = e3;
                        dVar2 = dVar;
                        Logger.w("c", "the current thread was interrupted while waiting", e);
                        Logger.v("c", "needBreak is true so need break current circulation");
                        return b(dVar2);
                    } catch (CancellationException unused3) {
                        dVar2 = dVar;
                        Logger.i("c", "{requestServer} the computation was cancelled");
                        Logger.v("c", "needBreak is true so need break current circulation");
                        return b(dVar2);
                    } catch (ExecutionException e4) {
                        e = e4;
                        dVar2 = dVar;
                        Logger.w("c", "the computation threw an ExecutionException", e);
                    } catch (TimeoutException unused4) {
                        dVar2 = dVar;
                        Logger.w("c", "the wait timed out");
                    }
                    if (dVar.o() || dVar.m()) {
                        Logger.i("c", "grs request return body is not null and is OK.");
                        dVar2 = dVar;
                        Logger.v("c", "needBreak is true so need break current circulation");
                        break;
                    }
                }
                dVar2 = dVar;
            }
        }
        return b(dVar2);
    }

    private void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        String grsReqParamJoint = this.a.getGrsReqParamJoint(false, false, e(), this.b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            sb.append("?");
            sb.append(grsReqParamJoint);
        }
        this.i.add(sb.toString());
    }

    private d b(d dVar) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        for (Map.Entry<String, Future<d>> entry : this.e.entrySet()) {
            if (dVar != null && (dVar.o() || dVar.m())) {
                break;
            }
            try {
                dVar = entry.getValue().get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e = e;
                str = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.w("c", str, e);
            } catch (CancellationException unused) {
                Logger.i("c", "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e2) {
                e = e2;
                str = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.w("c", str, e);
            } catch (TimeoutException unused2) {
                Logger.w("c", "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!entry.getValue().isCancelled()) {
                    entry.getValue().cancel(true);
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d b(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) throws ExecutionException, InterruptedException, TimeoutException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d dVarA = a(executorService, this.i, str, cVar);
        int iB = dVarA == null ? 0 : dVarA.b();
        Logger.v("c", "use 2.0 interface return http's code is：{%s}", Integer.valueOf(iB));
        if (iB == 404 || iB == 401) {
            if (TextUtils.isEmpty(e()) && TextUtils.isEmpty(this.a.getAppName())) {
                Logger.i("c", "request grs server use 1.0 API must set appName,please check.");
                return null;
            }
            this.e.clear();
            Logger.i("c", "this env has not deploy new interface,so use old interface.");
            dVarA = a(executorService, this.h, str, cVar);
        }
        e.a(new ArrayList(this.f), SystemClock.elapsedRealtime() - jElapsedRealtime, this.g, this.b);
        this.f.clear();
        return dVarA;
    }

    private void b(String str, String str2) {
        if (TextUtils.isEmpty(this.a.getAppName()) && TextUtils.isEmpty(e())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(e()) ? this.a.getAppName() : e();
        sb.append(String.format(locale, str, objArr));
        String grsReqParamJoint = this.a.getGrsReqParamJoint(false, false, "1.0", this.b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            sb.append("?");
            sb.append(grsReqParamJoint);
        }
        this.h.add(sb.toString());
    }

    private void c() {
        com.huawei.hms.framework.network.grs.g.k.d dVarA = com.huawei.hms.framework.network.grs.g.j.a.a(this.b);
        if (dVarA == null) {
            Logger.w("c", "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        a(dVarA);
        List<String> listA = dVarA.a();
        if (listA == null || listA.size() <= 0) {
            Logger.v("c", "maybe grs_base_url config with [],please check.");
            return;
        }
        if (listA.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String strC = dVarA.c();
        String strB = dVarA.b();
        if (listA.size() > 0) {
            for (String str : listA) {
                if (str.startsWith("https://")) {
                    b(strC, str);
                    a(strB, str);
                } else {
                    Logger.w("c", "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.v("c", "request to GRS server url is{%s} and {%s}", this.h, this.i);
    }

    private void d() {
        String grsParasKey = this.a.getGrsParasKey(true, true, this.b);
        com.huawei.hms.framework.network.grs.e.c cVarA = this.c.a();
        new StringBuilder();
        this.l = cVarA.a(O.C(grsParasKey, "ETag"), "");
    }

    private String e() {
        com.huawei.hms.framework.network.grs.local.model.a aVarA;
        com.huawei.hms.framework.network.grs.f.b bVarA = com.huawei.hms.framework.network.grs.f.b.a(this.b.getPackageName(), this.a);
        if (bVarA == null || (aVarA = bVarA.a()) == null) {
            return "";
        }
        String strB = aVarA.b();
        Logger.v("c", "get appName from local assets is{%s}", strB);
        return strB;
    }

    public d a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        String str2;
        if (this.h.isEmpty() && this.i.isEmpty()) {
            return null;
        }
        try {
            return (d) executorService.submit(new a(executorService, str, cVar)).get(b() != null ? r0.d() : 10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            str2 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
            Logger.w("c", str2, e);
            return null;
        } catch (CancellationException unused) {
            Logger.i("c", "{submitExcutorTaskWithTimeout} the computation was cancelled");
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            str2 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
            Logger.w("c", str2, e);
            return null;
        } catch (TimeoutException unused2) {
            Logger.w("c", "{submitExcutorTaskWithTimeout} the wait timed out");
            return null;
        } catch (Exception e3) {
            e = e3;
            str2 = "{submitExcutorTaskWithTimeout} catch Exception";
            Logger.w("c", str2, e);
            return null;
        }
    }

    public String a() {
        return this.l;
    }

    public synchronized void a(d dVar) {
        this.f.add(dVar);
        d dVar2 = this.d;
        if (dVar2 != null && (dVar2.o() || this.d.m())) {
            Logger.v("c", "grsResponseResult is ok");
            return;
        }
        if (dVar.n()) {
            Logger.i("c", "GRS server open 503 limiting strategy.");
            com.huawei.hms.framework.network.grs.h.d.a(this.a.getGrsParasKey(true, true, this.b), new d.a(dVar.k(), SystemClock.elapsedRealtime()));
            return;
        }
        if (dVar.m()) {
            Logger.i("c", "GRS server open 304 Not Modified.");
        }
        if (!dVar.o() && !dVar.m()) {
            Logger.v("c", "grsResponseResult has exception so need return");
            return;
        }
        this.d = dVar;
        this.c.a(this.a, dVar, this.b, this.j);
        for (Map.Entry<String, Future<d>> entry : this.e.entrySet()) {
            if (!entry.getKey().equals(dVar.l()) && !entry.getValue().isCancelled()) {
                Logger.i("c", "future cancel");
                entry.getValue().cancel(true);
            }
        }
    }

    public void a(com.huawei.hms.framework.network.grs.g.k.d dVar) {
        this.k = dVar;
    }

    public com.huawei.hms.framework.network.grs.g.k.d b() {
        return this.k;
    }
}
