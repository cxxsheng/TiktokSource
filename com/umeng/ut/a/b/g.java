package com.umeng.ut.a.b;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class g implements Runnable {
    public static volatile boolean b;
    public CallbackRunnable _d_p;
    public Context a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Throwable unused) {
        }
    }

    private void b() throws Throwable {
        String strC = c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        a(strC);
    }

    private String c() {
        String strB = com.umeng.ut.b.b.a.a().b();
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return com.umeng.ut.a.a.b.a(com.umeng.ut.a.a.a.a(strB));
    }

    private void a() {
        if (NetworkStatusHelper.isConnected() && !b) {
            b = true;
            if (!com.umeng.ut.b.b.d.a(this.a).b()) {
                return;
            }
            try {
                b();
            } catch (Throwable unused) {
            }
            b = false;
        }
    }

    public g(Context context) {
        this.a = context;
    }

    private boolean a(String str) throws Throwable {
        a aVarA = b.a("https://audid.umeng.com/v3/a/audid/req", str, true);
        if (aVarA == null) {
            return false;
        }
        return com.umeng.ut.b.b.e.a(aVarA);
    }
}
