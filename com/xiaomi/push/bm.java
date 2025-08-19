package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;
import com.xiaomi.push.bv;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class bm {
    public static volatile bm a;

    /* renamed from: a, reason: collision with other field name */
    public Context f250a;

    /* renamed from: a, reason: collision with other field name */
    public bw f252a;

    /* renamed from: a, reason: collision with other field name */
    public bx f253a;
    public String e;
    public String f;

    /* renamed from: a, reason: collision with other field name */
    public final String f254a = "push_stat_sp";

    /* renamed from: b, reason: collision with other field name */
    public final String f255b = "upload_time";

    /* renamed from: c, reason: collision with other field name */
    public final String f256c = "delete_time";
    public final String d = "check_time";

    /* renamed from: a, reason: collision with other field name */
    public ad.a f251a = new ad.a() { // from class: com.xiaomi.push.bm.1
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.ad.a
        /* renamed from: a */
        public String mo1257a() {
            return "10052";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
            if (bm.this.f253a != null) {
                bm.this.f253a.a(bm.this.f250a);
                bm.this.b("upload_time");
            }
        }
    };
    public ad.a b = new ad.a() { // from class: com.xiaomi.push.bm.2
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.ad.a
        /* renamed from: a */
        public String mo1257a() {
            return "10054";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
            bv.a(bm.this.f250a).a(new bo(bm.this.c(), new WeakReference(bm.this.f250a)));
            bm.this.b("check_time");
        }
    };
    public ad.a c = new ad.a() { // from class: com.xiaomi.push.bm.3
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.ad.a
        /* renamed from: a */
        public String mo1257a() {
            return "10053";
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bm.this.f253a != null) {
                bm.this.f253a.b(bm.this.f250a);
                bm.this.b("delete_time");
            }
        }
    };

    /* renamed from: a, reason: collision with other method in class */
    public String m1265a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(by.a(this.f250a, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f250a.getDatabasePath(bn.f258a).getAbsolutePath();
    }

    private boolean a() {
        return com.xiaomi.push.service.ah.a(this.f250a).a(gj.StatDataSwitch.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.f250a, "push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        o.a(editorEdit);
    }

    public bm(Context context) {
        this.f250a = context;
    }

    public void a(bv.a aVar) {
        bv.a(this.f250a).a(aVar);
    }

    public static bm a(Context context) {
        if (a == null) {
            synchronized (bm.class) {
                if (a == null) {
                    a = new bm(context);
                }
            }
        }
        return a;
    }

    public void a(gi giVar) {
        if (!a() || !com.xiaomi.push.service.az.a(giVar.e())) {
            return;
        }
        a(bs.a(this.f250a, c(), giVar));
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f252a != null) {
            if (bool.booleanValue()) {
                this.f252a.a(this.f250a, str2, str);
            } else {
                this.f252a.b(this.f250a, str2, str);
            }
        }
    }
}
