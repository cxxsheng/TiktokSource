package com.loc;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes41.dex */
public abstract class ez<T> {
    public String a;
    public File b;
    public boolean c;
    public Handler e;
    public String f;
    public boolean g;
    public Map<String, a> d = new ConcurrentHashMap();
    public Runnable h = new Runnable() { // from class: com.loc.ez.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            if (ez.this.c) {
                if (ez.this.g) {
                    ez.this.e();
                    ez.e(ez.this);
                }
                if (ez.this.e != null) {
                    ez.this.e.postDelayed(ez.this.h, 60000L);
                }
            }
        }
    };

    public static class a {
        public int a;
        public long b;
        public long c;

        public a(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }
    }

    public ez(Context context, String str, Handler handler) {
        this.f = null;
        if (context == null) {
            return;
        }
        this.e = handler;
        this.a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f = gd.l(context);
        try {
            this.b = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath(), this.a);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        d();
    }

    public static int a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    private void b(T t2, long j) {
        if (t2 == null || d((ez<T>) t2) < 0) {
            return;
        }
        String strB = b((ez<T>) t2);
        a aVar = this.d.get(strB);
        if (aVar == null) {
            a((ez<T>) t2, j);
            this.d.put(strB, new a(c((ez<T>) t2), d((ez<T>) t2), j));
            this.g = true;
            return;
        }
        aVar.c = j;
        if (aVar.a == c((ez<T>) t2)) {
            a((ez<T>) t2, aVar.b);
            return;
        }
        a((ez<T>) t2, j);
        aVar.a = c((ez<T>) t2);
        aVar.b = d((ez<T>) t2);
        this.g = true;
    }

    private void d() {
        try {
            Iterator<String> it = gd.a(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String[] strArrSplit = new String(fk.b(q.b(it.next()), this.f), "UTF-8").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    this.d.put(strArrSplit[0], new a(Integer.parseInt(strArrSplit[1]), Long.parseLong(strArrSplit[2]), strArrSplit.length >= 4 ? Long.parseLong(strArrSplit[3]) : gd.b()));
                } catch (Throwable th) {
                    if (this.b.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.b);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() throws IOException {
        if (c() > 0) {
            this.d.size();
            if (b() > 0) {
                long jB = gd.b();
                Iterator<Map.Entry<String, a>> it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    if (jB - this.d.get(it.next().getKey()).c > b()) {
                        it.remove();
                    }
                }
            }
            if (this.d.size() > c()) {
                ArrayList arrayList = new ArrayList(this.d.keySet());
                Collections.sort(arrayList, new Comparator<String>() { // from class: com.loc.ez.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.Comparator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(String str, String str2) {
                        return ez.a(((a) ez.this.d.get(str2)).c, ((a) ez.this.d.get(str)).c);
                    }
                });
                for (int iC = (int) c(); iC < arrayList.size(); iC++) {
                    this.d.remove(arrayList.get(iC));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, a> entry : this.d.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(entry.getKey());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(entry.getValue().a);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(entry.getValue().b);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(entry.getValue().c);
            String strRelease = StringBuilderCache.release(sb2);
            try {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(q.b(fk.a(strRelease.getBytes("UTF-8"), this.f)));
                sb3.append("\n");
                sb.append(StringBuilderCache.release(sb3));
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gd.a(this.b, string);
    }

    public static /* synthetic */ boolean e(ez ezVar) {
        ezVar.g = false;
        return false;
    }

    public final void a() {
        Handler handler;
        if (!this.c && (handler = this.e) != null) {
            QmiHandler.removeCallbacks2(handler, this.h);
            this.e.postDelayed(this.h, 60000L);
        }
        this.c = true;
    }

    public final void a(T t2) {
        b(t2, gd.b());
    }

    public abstract void a(T t2, long j);

    public final void a(List<T> list) {
        long jB = gd.b();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            b(it.next(), jB);
        }
        if (this.d.size() >= list.size()) {
            this.g = true;
        }
        if (this.d.size() > 16384 || c() <= 0) {
            this.d.clear();
            for (T t2 : list) {
                this.d.put(b((ez<T>) t2), new a(c((ez<T>) t2), d((ez<T>) t2), jB));
            }
        }
    }

    public final void a(boolean z) {
        Handler handler = this.e;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.h);
        }
        if (!z) {
            this.h.run();
        }
        this.c = false;
    }

    public abstract long b();

    public abstract String b(T t2);

    public abstract int c(T t2);

    public abstract long c();

    public abstract long d(T t2);

    public final long e(T t2) {
        return (gd.b() - d((ez<T>) t2)) / 1000;
    }
}
