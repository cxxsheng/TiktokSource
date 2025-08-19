package com.umeng.message;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.umeng.mc.Util;
import com.umeng.message.common.UPLog;
import com.umeng.message.core.UPushSdk;
import java.util.Calendar;

/* loaded from: classes3.dex */
public class a {
    public static volatile a a;
    public final com.umeng.message.store.a b = new com.umeng.message.store.a("push");
    public Boolean c = null;

    public boolean n() {
        return d("smart_");
    }

    public String d() {
        return this.b.b("srt", "");
    }

    public String f() {
        return this.b.b("device_token", "");
    }

    public boolean g() {
        return this.b.b("registered", false);
    }

    public boolean h() {
        return this.b.b("channel_e", true);
    }

    public boolean i() {
        return this.b.b("hb_e", false);
    }

    public long j() {
        return this.b.b("smart_lc", 0L);
    }

    public int l() {
        return this.b.b("smart_lt", 0);
    }

    public long m() {
        return this.b.b("smart_ts", 0L);
    }

    public String c() {
        return this.b.b("ak", "");
    }

    public String e() {
        String strB = this.b.b("cls_service", "");
        if (!TextUtils.isEmpty(strB)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strB);
                return strB;
            } catch (Throwable unused) {
                UPLog.e("Prefs", "custom service not exist:", strB, " if has removed. pls invoke PushAgent.setPushIntentServiceClass(null)");
            }
        }
        return "";
    }

    public void k() {
        if (this.c != null) {
            return;
        }
        try {
            if (!Util.isMainProcess(UPushSdk.getContext())) {
                return;
            }
            this.b.a("smart_lc", j() + 1);
        } finally {
            this.c = Boolean.TRUE;
        }
    }

    public boolean b() {
        Calendar calendar = Calendar.getInstance();
        long jB = 0;
        try {
            jB = this.b.b("start_time", 0L);
        } catch (Throwable unused) {
        }
        try {
            calendar.setTimeInMillis(jB);
        } catch (Exception e) {
            UPLog.e("Prefs", "launch ", e.getMessage());
        }
        Calendar calendar2 = Calendar.getInstance();
        if (calendar.get(6) != calendar2.get(6) || calendar.get(1) != calendar2.get(1)) {
            return false;
        }
        return true;
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void b(long j) {
        a("smart_", j);
    }

    public void c(boolean z) {
        this.b.a("hb_e", z);
    }

    public void a(boolean z) {
        this.b.a("registered", z);
    }

    public void b(boolean z) {
        this.b.a("channel_e", z);
    }

    public void c(String str) {
        if (str == null) {
            this.b.a("device_token");
        } else {
            this.b.a("device_token", str);
        }
    }

    public void a(int i) {
        this.b.a("smart_lt", i);
    }

    public void a(long j) {
        this.b.a("start_time", j);
    }

    public void b(String str) {
        if (str != null && !str.equals("")) {
            this.b.a("srt", str);
        } else {
            UPLog.e("Prefs", "message secret is empty!");
        }
    }

    private boolean d(String str) {
        com.umeng.message.store.a aVar = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("interval");
        long jB = aVar.b(StringBuilderCache.release(sb), 0L);
        if (jB <= 0) {
            return true;
        }
        com.umeng.message.store.a aVar2 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("ts");
        if (Math.abs(System.currentTimeMillis() - aVar2.b(StringBuilderCache.release(sb2), 0L)) / 1000 >= jB) {
            return true;
        }
        return false;
    }

    public <U extends UmengMessageService> void a(Class<U> cls) {
        if (cls == null) {
            this.b.a("cls_service");
        } else {
            this.b.a("cls_service", cls.getName());
        }
    }

    public void a(String str) {
        if (str != null && !str.equals("")) {
            this.b.a("ak", str);
        } else {
            UPLog.e("Prefs", "appkey is empty!");
        }
    }

    private void a(String str, long j) {
        com.umeng.message.store.a aVar = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("interval");
        aVar.a(StringBuilderCache.release(sb), j);
        com.umeng.message.store.a aVar2 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("ts");
        aVar2.a(StringBuilderCache.release(sb2), System.currentTimeMillis());
    }
}
