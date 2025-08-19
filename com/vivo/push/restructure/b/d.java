package com.vivo.push.restructure.b;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.PushConfig;
import com.vivo.push.util.g;
import com.vivo.push.util.t;
import com.vivo.push.util.y;
import com.vivo.push.util.z;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public final class d implements a {
    public static Map<String, c> a = new ConcurrentHashMap();
    public String b;
    public y c;
    public volatile PushConfig d;

    @Override // com.vivo.push.restructure.b.a
    public final void b() {
        a("");
    }

    @Override // com.vivo.push.restructure.b.a
    public final void d() {
        b("");
    }

    @Override // com.vivo.push.restructure.b.a
    public final void h() {
        this.c.c("APP_TAGS");
    }

    @Override // com.vivo.push.restructure.b.a
    public final void j() {
        this.c.c("APP_ALIAS");
    }

    @Override // com.vivo.push.restructure.b.a
    public final void e() {
        this.c.b();
        a.clear();
    }

    @Override // com.vivo.push.restructure.b.a
    public final String f() {
        return this.c.b("APP_TOKEN", (String) null);
    }

    @Override // com.vivo.push.restructure.b.a
    public final String g() {
        return this.c.b("APP_TAGS", (String) null);
    }

    @Override // com.vivo.push.restructure.b.a
    public final String i() {
        return this.c.b("APP_ALIAS", (String) null);
    }

    @Override // com.vivo.push.restructure.b.a
    public final String k() {
        com.vivo.push.model.a aVarA = z.a(com.vivo.push.restructure.a.a().b(), com.vivo.push.restructure.a.a().f());
        if (aVarA != null && !aVarA.c()) {
            return aVarA.a();
        }
        return null;
    }

    @Override // com.vivo.push.restructure.b.a
    public final PushConfig l() {
        boolean z;
        if (this.d != null) {
            return this.d;
        }
        boolean z2 = true;
        int iB = this.c.b("PUSH_CLIENT_CONFIG", 1);
        PushConfig.Builder builder = new PushConfig.Builder();
        if ((iB & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        builder.agreePrivacyStatement(z);
        if ((iB & 2) == 0) {
            z2 = false;
        }
        builder.openMultiUserMode(z2);
        return builder.build();
    }

    @Override // com.vivo.push.restructure.b.a
    public final String a() {
        c cVar = a.get(com.vivo.push.restructure.a.a().b().getPackageName());
        if (cVar != null) {
            String strA = cVar.a();
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        String strC = this.c.c();
        if (!TextUtils.isEmpty(strC)) {
            if (cVar == null) {
                cVar = new c();
            }
            cVar.a(strC);
            a.put(com.vivo.push.restructure.a.a().b().getPackageName(), cVar);
        }
        return strC;
    }

    @Override // com.vivo.push.restructure.b.a
    public final String c() {
        c cVar = a.get(com.vivo.push.restructure.a.a().b().getPackageName());
        if (cVar != null) {
            String strB = cVar.b();
            if (!TextUtils.isEmpty(strB)) {
                return strB;
            }
        }
        String strD = this.c.d();
        if (!TextUtils.isEmpty(strD)) {
            if (cVar == null) {
                cVar = new c();
            }
            cVar.b(strD);
            a.put(com.vivo.push.restructure.a.a().b().getPackageName(), cVar);
        }
        return strD;
    }

    public d(y yVar) {
        this.c = yVar;
    }

    @Override // com.vivo.push.restructure.b.a
    public final void c(String str) {
        this.c.a("APP_TOKEN", str);
    }

    @Override // com.vivo.push.restructure.b.a
    public final void e(String str) {
        this.c.a("APP_ALIAS", str);
    }

    @Override // com.vivo.push.restructure.b.a
    public final void d(String str) {
        this.c.a("APP_TAGS", str);
    }

    @Override // com.vivo.push.restructure.b.a
    public final void a(PushConfig pushConfig) {
        int i;
        if (pushConfig == null) {
            return;
        }
        this.d = null;
        Context contextB = com.vivo.push.restructure.a.a().b();
        boolean zIsAgreePrivacyStatement = pushConfig.isAgreePrivacyStatement();
        if (pushConfig.isOpenMultiUser()) {
            i = 2;
        } else {
            i = 0;
        }
        this.c.a("PUSH_CLIENT_CONFIG", (zIsAgreePrivacyStatement ? 1 : 0) | i);
        g.a().execute(new e(this, contextB, pushConfig));
        this.d = pushConfig;
    }

    @Override // com.vivo.push.restructure.b.a
    public final void b(String str) {
        this.c.a("APP_APIKEY", str);
        c cVar = a.get(com.vivo.push.restructure.a.a().b().getPackageName());
        if (cVar == null) {
            cVar = new c();
        }
        cVar.b(str);
        a.put(com.vivo.push.restructure.a.a().b().getPackageName(), cVar);
    }

    @Override // com.vivo.push.restructure.b.a
    public final void a(String str) {
        this.c.a("APP_APPID", str);
        c cVar = a.get(com.vivo.push.restructure.a.a().b().getPackageName());
        if (cVar == null) {
            cVar = new c();
        }
        cVar.a(str);
        a.put(com.vivo.push.restructure.a.a().b().getPackageName(), cVar);
    }

    @Override // com.vivo.push.restructure.b.a
    public final String a(Context context, String str) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            String packageName = context.getPackageName();
            String strA = a(context, packageName, str);
            this.b = strA;
            if (TextUtils.isEmpty(strA)) {
                t.d("PushRelyImpl", " reflectReceiver error: receiver for: " + str + " not found, package: " + packageName);
            }
            return this.b;
        }
        t.a("PushRelyImpl", "getReceiverClassName() params error, context = " + context + ", action = " + str);
        return "";
    }

    public static String a(Context context, String str, String str2) {
        String str3 = null;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intent = new Intent(str2);
            intent.setPackage(str);
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 64);
                if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                    str3 = listQueryBroadcastReceivers.get(0).activityInfo.name;
                    return str3;
                }
            } catch (Exception e) {
                t.a("PushRelyImpl", O.C("error  ", e.getMessage()));
            }
        }
        return str3;
    }
}
