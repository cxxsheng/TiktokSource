package com.ta.a.b;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class h implements Runnable {
    public static volatile boolean a;
    public CallbackRunnable _d_p;
    public Context mContext;

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Throwable th) {
            com.ta.a.c.g.a("", th, new Object[0]);
        }
    }

    private void a() {
        com.ta.a.c.g.e();
        if (com.ta.a.c.e.c(this.mContext) && !a) {
            a = true;
            try {
                b();
            } catch (Throwable unused) {
            }
            a = false;
        }
    }

    private void b() {
        com.ta.a.c.g.e();
        String strE = e();
        if (TextUtils.isEmpty(strE)) {
            com.ta.a.c.g.m1044a("postData is empty", new Object[0]);
        } else if (a(strE)) {
            com.ta.a.c.g.m1044a("", "upload success");
        } else {
            com.ta.a.c.g.m1044a("", "upload fail");
        }
    }

    private String e() {
        String strL = com.ta.utdid2.device.a.a().l();
        if (TextUtils.isEmpty(strL)) {
            return null;
        }
        String strA = com.ta.a.a.a.a(strL);
        if (com.ta.a.c.g.m1045a()) {
            com.ta.a.c.g.b("", strA);
        }
        return com.ta.a.a.b.b(strA);
    }

    public h(Context context) {
        this.mContext = context;
    }

    private boolean a(String str) throws Throwable {
        a aVarA = b.a("https://msg.umengcloud.com/v2.0/a/audid/req/", str, true);
        if (aVarA == null) {
            return false;
        }
        return com.ta.utdid2.device.d.a(aVarA);
    }
}
