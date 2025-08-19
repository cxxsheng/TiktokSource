package com.huawei.hms.push;

import O.O;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;
import java.net.URISyntaxException;

/* loaded from: classes3.dex */
public class s {
    public static final String[] c = {"url", "app", "cosa", "rp"};
    public Context a;
    public m b;

    private void a() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter launchApp, appPackageName =");
            sb.append(this.b.d());
            HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb));
            if (d.c(this.a, this.b.d())) {
                b();
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("launchApp error:");
            sb2.append(e.toString());
            HMSLog.e("PushSelfShowLog", StringBuilderCache.release(sb2));
        }
    }

    public void c() throws URISyntaxException {
        m mVar;
        HMSLog.d("PushSelfShowLog", "enter launchNotify()");
        if (this.a != null && (mVar = this.b) != null) {
            if ("app".equals(mVar.i())) {
                a();
                return;
            }
            if ("cosa".equals(this.b.i())) {
                b();
                return;
            }
            if ("rp".equals(this.b.i())) {
                new StringBuilder();
                HMSLog.w("PushSelfShowLog", O.C(this.b.i(), " not support rich message."));
                return;
            } else if ("url".equals(this.b.i())) {
                new StringBuilder();
                HMSLog.w("PushSelfShowLog", O.C(this.b.i(), " not support URL."));
                return;
            } else {
                new StringBuilder();
                HMSLog.d("PushSelfShowLog", O.C(this.b.i(), " is not exist in hShowType"));
                return;
            }
        }
        HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d0 A[Catch: Exception -> 0x00f3, TryCatch #1 {Exception -> 0x00f3, blocks: (B:3:0x0008, B:21:0x00d6, B:25:0x00e8, B:26:0x00ed, B:24:0x00e2, B:19:0x00d0, B:11:0x00a4, B:13:0x00ac, B:10:0x008c, B:5:0x0044, B:7:0x0058, B:8:0x0063), top: B:33:0x0008, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b() throws java.net.URISyntaxException {
        /*
            r6 = this;
            java.lang.String r0 = "run into launchCosaApp"
            java.lang.String r3 = "PushSelfShowLog"
            com.huawei.hms.support.log.HMSLog.i(r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = "enter launchExistApp cosa, appPackageName ="
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> Lf3
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = ",and msg.intentUri is "
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.n()     // Catch: java.lang.Exception -> Lf3
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.support.log.HMSLog.i(r3, r0)     // Catch: java.lang.Exception -> Lf3
            android.content.Context r1 = r6.a     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> Lf3
            android.content.Intent r2 = com.huawei.hms.push.d.b(r1, r0)     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.n()     // Catch: java.lang.Exception -> Lf3
            r4 = 0
            if (r0 == 0) goto La4
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = r0.n()     // Catch: java.lang.Exception -> L8b
            android.content.Intent r5 = android.content.Intent.parseUri(r0, r4)     // Catch: java.lang.Exception -> L8b
            r0 = 0
            r5.setSelector(r0)     // Catch: java.lang.Exception -> L8b
            android.content.ClipData r0 = r5.getClipData()     // Catch: java.lang.Exception -> L8b
            if (r0 != 0) goto L63
            java.lang.String r1 = "avoid intent add read permission flags"
            java.lang.String r0 = "avoid"
            android.content.ClipData r0 = android.content.ClipData.newPlainText(r1, r0)     // Catch: java.lang.Exception -> L8b
            r5.setClipData(r0)     // Catch: java.lang.Exception -> L8b
        L63:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = "Intent.parseUri(msg.intentUri, 0), action:"
            r1.append(r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = r5.getAction()     // Catch: java.lang.Exception -> L8b
            r1.append(r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L8b
            com.huawei.hms.support.log.HMSLog.i(r3, r0)     // Catch: java.lang.Exception -> L8b
            android.content.Context r1 = r6.a     // Catch: java.lang.Exception -> L8b
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L8b
            java.lang.Boolean r0 = com.huawei.hms.push.d.a(r1, r0, r5)     // Catch: java.lang.Exception -> L8b
            boolean r4 = r0.booleanValue()     // Catch: java.lang.Exception -> L8b
            goto Lca
        L8b:
            r5 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = "intentUri error."
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lf3
            r1.append(r0)     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.support.log.HMSLog.w(r3, r0)     // Catch: java.lang.Exception -> Lf3
            goto Lce
        La4:
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.a()     // Catch: java.lang.Exception -> Lf3
            if (r0 == 0) goto Lce
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.a()     // Catch: java.lang.Exception -> Lf3
            r5.<init>(r0)     // Catch: java.lang.Exception -> Lf3
            android.content.Context r1 = r6.a     // Catch: java.lang.Exception -> Lf3
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> Lf3
            java.lang.Boolean r0 = com.huawei.hms.push.d.a(r1, r0, r5)     // Catch: java.lang.Exception -> Lf3
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> Lf3
            if (r0 == 0) goto Lce
            goto Lcc
        Lca:
            if (r4 == 0) goto Lce
        Lcc:
            r2 = r5
            goto Ld6
        Lce:
            if (r2 != 0) goto Ld6
            java.lang.String r0 = "launchCosaApp,intent == null"
            com.huawei.hms.support.log.HMSLog.i(r3, r0)     // Catch: java.lang.Exception -> Lf3
            return
        Ld6:
            com.huawei.hms.push.m r0 = r6.b     // Catch: java.lang.Exception -> Lf3
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> Lf3
            r2.setPackage(r0)     // Catch: java.lang.Exception -> Lf3
            if (r4 == 0) goto Le2
            goto Le8
        Le2:
            r0 = 805437440(0x30020000, float:4.7293724E-10)
            r2.setFlags(r0)     // Catch: java.lang.Exception -> Lf3
            goto Led
        Le8:
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r0)     // Catch: java.lang.Exception -> Lf3
        Led:
            android.content.Context r0 = r6.a     // Catch: java.lang.Exception -> Lf3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r0, r2)     // Catch: java.lang.Exception -> Lf3
            return
        Lf3:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "launch Cosa App exception."
            r1.append(r0)
            java.lang.String r0 = r2.toString()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.huawei.hms.support.log.HMSLog.e(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.push.s.b():void");
    }

    public static boolean a(String str) {
        for (String str2 : c) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public s(Context context, m mVar) {
        this.a = context;
        this.b = mVar;
    }
}
