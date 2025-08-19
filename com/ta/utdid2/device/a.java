package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ta.a.b.e;
import com.ta.a.b.h;
import com.ta.a.c.g;

/* loaded from: classes3.dex */
public class a {
    public static final a a = new a();
    public static long c = PageSessionHandleDelay.DEFAULT;
    public String d = "";

    public static a a() {
        return a;
    }

    public synchronized String l() {
        return this.d;
    }

    private void g() {
        g.e();
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        try {
            final Context context = com.ta.a.a.a().getContext();
            if (!com.ta.a.c.a.m1042b(context)) {
                return;
            }
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ta.utdid2.device.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    try {
                        Thread.sleep(a.c);
                    } catch (Exception unused) {
                    }
                    if (!e.m1041a(context)) {
                        g.m1044a("", "unable upload!");
                    } else {
                        new h(context).run();
                    }
                }
            }));
        } catch (Throwable th) {
            g.m1044a("", th);
        }
    }

    private String k() {
        if (com.ta.a.a.a().getContext() == null) {
            return "";
        }
        String strD = e.d();
        if (c.m1046c(strD)) {
            g.m1044a("AppUtdid", "read utdid from V5AppFile");
            return strD;
        }
        return null;
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        try {
            com.ta.a.c.d.c();
            String strK = k();
            if (TextUtils.isEmpty(strK)) {
                strK = c.a(context).getValue();
            }
            if (!TextUtils.isEmpty(strK)) {
                this.d = strK;
                g();
                return this.d;
            }
            return "ffffffffffffffffffffffff";
        } catch (Throwable th) {
            try {
                g.a("AppUtdid", th, new Object[0]);
                return "ffffffffffffffffffffffff";
            } finally {
                com.ta.a.c.d.d();
            }
        }
    }
}
