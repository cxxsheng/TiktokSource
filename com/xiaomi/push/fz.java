package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* loaded from: classes3.dex */
public class fz implements XMPushService.n {
    public static boolean a;

    /* renamed from: a, reason: collision with other field name */
    public int f585a;

    /* renamed from: a, reason: collision with other field name */
    public Context f586a;
    public boolean b;

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a, reason: collision with other method in class */
    public void mo1523a() {
        a(this.f586a);
        if (this.b && a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:");
            sb.append(System.currentTimeMillis());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            gd gdVarA = gc.a(this.f586a).a();
            if (!a(gdVarA)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:");
                sb2.append(System.currentTimeMillis());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                return;
            }
            a = true;
            ga.a(this.f586a, gdVarA);
        }
    }

    private boolean a() {
        if (Math.abs((System.currentTimeMillis() / 1000) - KevaSpAopHook.getSharedPreferences(this.f586a, "mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > this.f585a) {
            return true;
        }
        return false;
    }

    public static void a(boolean z) {
        a = z;
    }

    public fz(Context context) {
        this.f586a = context;
    }

    private String a(String str) {
        if ("com.xiaomi.xmsf".equals(str)) {
            return "1000271";
        }
        return KevaSpAopHook.getSharedPreferences(this.f586a, "pref_registered_pkg_names", 0).getString(str, null);
    }

    private void a(Context context) {
        this.b = com.xiaomi.push.service.ah.a(context).a(gj.TinyDataUploadSwitch.a(), true);
        int iA = com.xiaomi.push.service.ah.a(context).a(gj.TinyDataUploadFrequency.a(), 7200);
        this.f585a = iA;
        this.f585a = Math.max(60, iA);
    }

    private boolean a(gd gdVar) {
        if (!at.m1225a(this.f586a) || gdVar == null || TextUtils.isEmpty(a(this.f586a.getPackageName())) || !new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.f586a), "tiny_data.data").exists() || a) {
            return false;
        }
        if (com.xiaomi.push.service.ah.a(this.f586a).a(gj.ScreenOnOrChargingTinyDataUploadSwitch.a(), false) && !i.m1693a(this.f586a) && !i.m1696b(this.f586a)) {
            return false;
        }
        return true;
    }
}
