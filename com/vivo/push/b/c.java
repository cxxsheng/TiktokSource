package com.vivo.push.b;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class c extends com.vivo.push.v {
    public String a;
    public String b;
    public long c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;

    public final void e() {
        this.f = null;
    }

    @Override // com.vivo.push.v
    public String toString() {
        return "BaseAppCommand";
    }

    public final int d() {
        return this.e;
    }

    public final String f() {
        return this.a;
    }

    public final void b(int i) {
        this.e = i;
    }

    public final void c(String str) {
        this.h = str;
    }

    public final void b(String str) {
        this.a = str;
    }

    public final void d(String str) {
        this.g = str;
    }

    public final int a(Context context) {
        if (this.d == -1) {
            String strA = this.b;
            if (TextUtils.isEmpty(strA)) {
                com.vivo.push.util.t.a("BaseAppCommand", "pkg name is null");
                strA = a();
                if (TextUtils.isEmpty(strA)) {
                    com.vivo.push.util.t.a("BaseAppCommand", "src is null");
                    return -1;
                }
            }
            this.d = com.vivo.push.util.z.b(context, strA);
            if (!TextUtils.isEmpty(this.f)) {
                this.d = 2;
            }
        }
        return this.d;
    }

    @Override // com.vivo.push.v
    public void c(com.vivo.push.d dVar) {
        dVar.a("req_id", this.a);
        dVar.a(Constants.PACKAGE_NAME, this.b);
        dVar.a("sdk_version", 354L);
        dVar.a("PUSH_APP_STATUS", this.d);
        if (!TextUtils.isEmpty(this.f)) {
            dVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f);
        }
        dVar.a("BaseAppCommand.EXTRA_APPID", this.h);
        dVar.a("BaseAppCommand.EXTRA_APPKEY", this.g);
    }

    @Override // com.vivo.push.v
    public void d(com.vivo.push.d dVar) {
        this.a = dVar.a("req_id");
        this.b = dVar.a(Constants.PACKAGE_NAME);
        this.c = dVar.b("sdk_version", 0L);
        this.d = dVar.b("PUSH_APP_STATUS", 0);
        this.f = dVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION");
        this.h = dVar.a("BaseAppCommand.EXTRA_APPID");
        this.g = dVar.a("BaseAppCommand.EXTRA_APPKEY");
    }

    public c(int i, String str) {
        super(i);
        this.c = -1L;
        this.d = -1;
        this.b = str;
    }
}
