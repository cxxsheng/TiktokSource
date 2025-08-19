package com.umeng.ut.b.b;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.umeng.mc.Util;
import com.umeng.ut.a.b.g;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class a {
    public static final a a = new a();
    public String b = "";

    public static a a() {
        return a;
    }

    public synchronized String b() {
        return this.b;
    }

    private void c() {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        try {
            Context contextB = com.umeng.ut.a.a.a().b();
            if (!Util.isMainProcess(contextB)) {
                return;
            }
            ThreadPoolExecutorFactory.schedule(new g(contextB), 3L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    public synchronized String a(Context context) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        try {
            String strA = d.a(context).a();
            if (!TextUtils.isEmpty(strA)) {
                this.b = strA;
                c();
                return this.b;
            }
            return "ffffffffffffffffffffffff";
        } catch (Throwable unused) {
            return "ffffffffffffffffffffffff";
        }
    }
}
