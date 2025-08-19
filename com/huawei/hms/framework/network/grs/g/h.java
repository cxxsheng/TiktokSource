package com.huawei.hms.framework.network.grs.g;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.network.grs.h.d;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public class h {
    public final ExecutorService a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");
    public final Map<String, com.huawei.hms.framework.network.grs.g.k.b> b = new ConcurrentHashMap(16);
    public final Object c = new Object();
    public com.huawei.hms.framework.network.grs.e.a d;

    public class a implements Callable<d> {
        public final /* synthetic */ com.huawei.hms.framework.network.grs.g.k.c a;
        public final /* synthetic */ String b;
        public final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;

        public a(com.huawei.hms.framework.network.grs.g.k.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
            this.a = cVar;
            this.b = str;
            this.c = cVar2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d call() {
            return new c(this.a, h.this.d).a(h.this.a, this.b, this.c);
        }
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ com.huawei.hms.framework.network.grs.g.k.c a;
        public final /* synthetic */ String b;
        public final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
        public final /* synthetic */ com.huawei.hms.framework.network.grs.b d;

        public b(com.huawei.hms.framework.network.grs.g.k.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2, com.huawei.hms.framework.network.grs.b bVar) {
            this.a = cVar;
            this.b = str;
            this.c = cVar2;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.a(hVar.a(this.a, this.b, this.c), this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, com.huawei.hms.framework.network.grs.b bVar) {
        if (bVar != null) {
            if (dVar == null) {
                Logger.v("RequestController", "GrsResponse is null");
                bVar.a();
            } else {
                Logger.v("RequestController", "GrsResponse is not null");
                bVar.a(dVar);
            }
        }
    }

    public d a(com.huawei.hms.framework.network.grs.g.k.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
        Future<d> futureSubmit;
        String str2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request to server with service name is: ");
        sb.append(str);
        Logger.d("RequestController", StringBuilderCache.release(sb));
        String grsParasKey = cVar.b().getGrsParasKey(true, true, cVar.a());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request spUrlKey: ");
        sb2.append(grsParasKey);
        Logger.v("RequestController", StringBuilderCache.release(sb2));
        synchronized (this.c) {
            if (!NetworkUtil.isNetworkAvailable(cVar.a())) {
                return null;
            }
            d.a aVarA = com.huawei.hms.framework.network.grs.h.d.a(grsParasKey);
            com.huawei.hms.framework.network.grs.g.k.b bVar = this.b.get(grsParasKey);
            if (bVar != null && bVar.b()) {
                futureSubmit = bVar.a();
            } else {
                if (aVarA != null && aVarA.a()) {
                    return null;
                }
                Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");
                futureSubmit = this.a.submit(new a(cVar, str, cVar2));
                this.b.put(grsParasKey, new com.huawei.hms.framework.network.grs.g.k.b(futureSubmit));
            }
            try {
                return futureSubmit.get();
            } catch (InterruptedException e) {
                e = e;
                str2 = "RequestController";
                str3 = "when check result, find InterruptedException, check others";
                Logger.w(str2, str3, e);
                return null;
            } catch (CancellationException e2) {
                e = e2;
                str2 = "RequestController";
                str3 = "when check result, find CancellationException, check others";
                Logger.w(str2, str3, e);
                return null;
            } catch (ExecutionException e3) {
                e = e3;
                str2 = "RequestController";
                str3 = "when check result, find ExecutionException, check others";
                Logger.w(str2, str3, e);
                return null;
            }
        }
    }

    public void a(com.huawei.hms.framework.network.grs.e.a aVar) {
        this.d = aVar;
    }

    public void a(com.huawei.hms.framework.network.grs.g.k.c cVar, com.huawei.hms.framework.network.grs.b bVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
        this.a.execute(new b(cVar, str, cVar2, bVar));
    }

    public void a(String str) {
        synchronized (this.c) {
            this.b.remove(str);
        }
    }
}
