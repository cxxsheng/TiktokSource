package com.huawei.hms.base.log;

import O.O;
import android.content.Context;
import android.util.Log;

/* loaded from: classes3.dex */
public class a {
    public String b;
    public int a = 4;
    public b c = new e();

    public b a() {
        return this.c;
    }

    public void a(b bVar) {
        this.c = bVar;
    }

    public boolean a(int i) {
        if (i >= this.a) {
            return true;
        }
        return false;
    }

    public void a(String str, String str2) {
        c cVarA = a(4, str, str2, null);
        this.c.a(cVarA.c() + '\n' + cVarA.a(), 4, str, str2);
    }

    public void a(Context context, int i, String str) {
        this.a = i;
        this.b = str;
        this.c.a(context, "HMSCore");
    }

    public void a(int i, String str, String str2) {
        if (a(i)) {
            c cVarA = a(i, str, str2, null);
            new StringBuilder();
            this.c.a(O.C(cVarA.c(), cVarA.a()), i, str, str2);
        }
    }

    public final c a(int i, String str, String str2, Throwable th) {
        c cVar = new c(8, this.b, i, str);
        cVar.a((c) str2);
        cVar.a(th);
        return cVar;
    }

    public void b(int i, String str, String str2, Throwable th) {
        if (a(i)) {
            c cVarA = a(i, str, str2, th);
            String str3 = cVarA.c() + cVarA.a();
            this.c.a(str3, i, str, str2 + '\n' + Log.getStackTraceString(th));
        }
    }
}
