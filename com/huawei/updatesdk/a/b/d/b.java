package com.huawei.updatesdk.a.b.d;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.a.a.b;
import com.huawei.updatesdk.a.a.c.g;
import com.huawei.updatesdk.a.b.d.a.c;
import com.huawei.updatesdk.a.b.d.a.d;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Executor;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AsyncTask<c, Void, d> {
    public c a;
    public d b;
    public com.huawei.updatesdk.a.b.d.a.a c;
    public com.huawei.updatesdk.a.a.a.b d;
    public int e;
    public int f;

    public b(c cVar, com.huawei.updatesdk.a.b.d.a.a aVar) {
        this.a = cVar;
        this.c = aVar;
    }

    private d a(String str, String str2, d dVar) {
        try {
            dVar.fromJson(new JSONObject(str2));
            dVar.a(0);
            return dVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | JSONException e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", "parse json error", e);
            return dVar;
        }
    }

    private void a(d dVar, int i, d.a aVar, Throwable th) {
        if (dVar != null) {
            dVar.a(i);
            dVar.a(aVar);
            dVar.a(th.toString());
        }
    }

    private void a(d dVar, Throwable th, String str) {
        int i;
        d.a aVar;
        d.a aVar2;
        if (!(th instanceof ConnectException)) {
            if ((th instanceof SocketTimeoutException) || (th instanceof ConnectTimeoutException)) {
                a(dVar, 2, d.a.CONNECT_EXCEPTION, th);
            } else {
                if (th instanceof IllegalArgumentException) {
                    i = 5;
                    aVar = d.a.PARAM_ERROR;
                } else if (th instanceof IllegalAccessException) {
                    aVar2 = d.a.UNKNOWN_EXCEPTION;
                } else if (th instanceof ArrayIndexOutOfBoundsException) {
                    i = 6;
                    aVar = d.a.NO_PROGUARD;
                } else if ((th instanceof InterruptedException) || (th instanceof InterruptedIOException)) {
                    i = 0;
                    aVar = d.a.NORMAL;
                } else if (th instanceof IOException) {
                    aVar2 = d.a.IO_EXCEPTION;
                } else if (dVar != null) {
                    dVar.a(th.toString());
                }
                a(dVar, i, aVar, th);
            }
            a(str, th);
        }
        aVar2 = d.a.CONNECT_EXCEPTION;
        a(dVar, 1, aVar2, th);
        a(str, th);
    }

    private void a(String str, Throwable th) {
        StringBuilder sb = new StringBuilder("invoke store error, exceptionType:");
        sb.append(th.toString());
        sb.append(", url:");
        sb.append(str);
        sb.append(", method:");
        sb.append(this.a.a());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(", retryTimes:");
        sb2.append(this.e);
        sb.append(StringBuilderCache.release(sb2));
        com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", sb.toString(), th);
    }

    private boolean a(String str) {
        return TextUtils.isEmpty(str) || !g.b(str);
    }

    private void b(String str) {
        TextUtils.isEmpty(str);
    }

    private boolean c(d dVar) {
        if (isCancelled()) {
            return false;
        }
        if (dVar.a() != 1 && dVar.a() != 2) {
            return false;
        }
        int i = this.e;
        this.e = i + 1;
        if (i >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retry completed total times = ");
            sb.append(this.e);
            sb.append(",response.responseCode = ");
            sb.append(dVar.a());
            com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("retry times = ");
        sb2.append(this.e);
        sb2.append(",response.responseCode = ");
        sb2.append(dVar.a());
        com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb2));
        return true;
    }

    private void d(d dVar) {
        StringBuilder sb;
        d.a aVar;
        if (isCancelled() || this.c == null) {
            return;
        }
        if (dVar == null) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("StoreTask", "notifyResult, response is null");
            try {
                dVar = a.a(this.a.a());
            } catch (IllegalAccessException e) {
                e = e;
                sb = new StringBuilder("notifyResult, create response error, method:");
                sb.append(this.a.a());
                com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", sb.toString(), e);
                dVar = new d();
                aVar = d.a.PARAM_ERROR;
                dVar.a(aVar);
                dVar.a(1);
                this.c.b(this.a, dVar);
            } catch (InstantiationException e2) {
                e = e2;
                sb = new StringBuilder("notifyResult, create response error, method:");
                sb.append(this.a.a());
                com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", sb.toString(), e);
                dVar = new d();
                aVar = d.a.PARAM_ERROR;
                dVar.a(aVar);
                dVar.a(1);
                this.c.b(this.a, dVar);
            }
            if (dVar != null) {
                aVar = d.a.UNKNOWN_EXCEPTION;
            } else {
                dVar = new d();
                aVar = d.a.PARAM_ERROR;
            }
            dVar.a(aVar);
            dVar.a(1);
        }
        this.c.b(this.a, dVar);
    }

    private void e() {
        d(this.b);
    }

    public final d a() {
        d dVarB = null;
        do {
            if (this.e > 0 && dVarB != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call store error! responseCode:");
                sb.append(dVarB.a());
                sb.append(", retryTimes:");
                sb.append(this.e);
                com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb));
            }
            dVarB = b();
            a(dVarB);
        } while (c(dVarB));
        this.b = dVarB;
        return dVarB;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public d doInBackground(c... cVarArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInBackground, method:");
        sb.append(this.a.a());
        com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb));
        com.huawei.updatesdk.service.d.a.b.a(this);
        d dVarA = a();
        com.huawei.updatesdk.a.b.d.a.a aVar = this.c;
        if (aVar != null) {
            aVar.a(this.a, dVarA);
        }
        return dVarA;
    }

    public void a(d dVar) {
    }

    public final void a(Executor executor) {
        AsyncTaskHook.executeOnExecutor(this, executor, this.a);
    }

    public d b() {
        String str;
        d dVar = null;
        try {
            d dVarA = a.a(this.a.a());
            try {
                if (!com.huawei.updatesdk.a.a.c.b.b.a(com.huawei.updatesdk.a.b.a.a.a().b())) {
                    dVarA.a(3);
                    dVarA.a(d.a.NO_NETWORK);
                    return dVarA;
                }
                String strB = this.a.b();
                String strD = this.a.d();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("callStore, method:");
                sb.append(this.a.a());
                sb.append(", url:");
                sb.append(strD);
                sb.append(", body:");
                sb.append(strB);
                com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb));
                com.huawei.updatesdk.a.a.a.b bVar = new com.huawei.updatesdk.a.a.a.b();
                this.d = bVar;
                b.a aVarA = bVar.a(strD, strB, "UTF-8", c(), com.huawei.updatesdk.a.b.a.a.a().b());
                String strA = aVarA.a();
                dVarA.b(aVarA.b());
                if (aVarA.b() / 100 == 5) {
                    dVarA.a(0);
                    return dVarA;
                }
                if (a(strA)) {
                    dVarA.a(1);
                    dVarA.a(d.a.JSON_ERROR);
                    b(strA);
                    return dVarA;
                }
                a(strB, strA, dVarA);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callStore response, method:");
                sb2.append(this.a.a());
                sb2.append(", url:");
                sb2.append(strD);
                sb2.append(", body:");
                sb2.append(strB);
                sb2.append(", Receive Json msg:");
                sb2.append(dVarA.toJson());
                com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb2));
                return dVarA;
            } catch (Throwable th) {
                th = th;
                str = null;
                dVar = dVarA;
                a(dVar, th, str);
                d dVar2 = dVar;
                if (dVar2 != null) {
                    return dVar2;
                }
                d dVar3 = new d();
                dVar3.a(5);
                dVar3.a(d.a.PARAM_ERROR);
                return dVar3;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(d dVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPostExecute, method:");
        sb.append(this.a.a());
        com.huawei.updatesdk.a.a.b.a.a.a.a("StoreTask", StringBuilderCache.release(sb));
        com.huawei.updatesdk.service.d.a.b.a().remove(this);
        e();
    }

    public String c() {
        String strA = com.huawei.updatesdk.service.d.a.a.a();
        return TextUtils.isEmpty(strA) ? "Android/1.0" : strA;
    }

    public void d() {
        com.huawei.updatesdk.a.a.a.b bVar = this.d;
        if (bVar != null) {
            bVar.a();
            this.d = null;
        }
    }
}
