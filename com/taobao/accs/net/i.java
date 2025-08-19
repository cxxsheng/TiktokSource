package com.taobao.accs.net;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.internal.AccsJobService;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public abstract class i {
    public static volatile i b;
    public static final int[] c = {270, 360, 480};
    public Context a;
    public int d;
    public long e;
    public boolean f;
    public int[] g = {0, 0, 0};

    public abstract void a(long j);

    public long b() {
        return c[this.d];
    }

    public void d() {
        this.e = -1L;
        ALog.d("HeartbeatManager", "onNetworkFail", new Object[0]);
    }

    public void f() {
        this.d = 0;
        this.e = System.currentTimeMillis();
        ALog.d("HeartbeatManager", "resetLevel", new Object[0]);
    }

    public void c() {
        int i;
        this.e = -1L;
        if (this.f) {
            int[] iArr = this.g;
            int i2 = this.d;
            iArr[i2] = iArr[i2] + 1;
        }
        int i3 = this.d;
        if (i3 > 0) {
            i = i3 - 1;
        } else {
            i = 0;
        }
        this.d = i;
        ALog.d("HeartbeatManager", "onNetworkTimeout", new Object[0]);
    }

    public synchronized void a() {
        try {
            if (this.e < 0) {
                this.e = System.currentTimeMillis();
            }
            long jB = b();
            if (ALog.isPrintLog(ALog.Level.D)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set ");
                sb.append(jB);
                ALog.d("HeartbeatManager", StringBuilderCache.release(sb), new Object[0]);
            }
            a(jB);
        } catch (Throwable th) {
            ALog.e("HeartbeatManager", "set", th, new Object[0]);
        }
    }

    public void e() {
        ALog.d("HeartbeatManager", "onHeartbeatSucc", new Object[0]);
        if (System.currentTimeMillis() - this.e > 7199000) {
            int i = this.d;
            if (i < c.length - 1 && this.g[i] <= 2) {
                ALog.d("HeartbeatManager", "upgrade", new Object[0]);
                this.d++;
                this.f = true;
                this.e = System.currentTimeMillis();
                return;
            }
            return;
        }
        this.f = false;
        this.g[this.d] = 0;
    }

    public i(Context context) {
        try {
            this.a = context;
            this.e = System.currentTimeMillis();
        } catch (Throwable th) {
            ALog.e("HeartbeatManager", "HeartbeatManager", th, new Object[0]);
        }
    }

    public static boolean b(Context context) {
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), AccsJobService.class.getName()), 0);
            if (serviceInfo == null) {
                return false;
            }
            if (!serviceInfo.isEnabled()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            ALog.e("HeartbeatManager", "isJobServiceExist", th, new Object[0]);
            return false;
        }
    }

    public static i a(Context context) {
        if (b == null) {
            synchronized (i.class) {
                if (b == null) {
                    if (GlobalConfig.isJobHeartbeatEnable() && b(context)) {
                        ALog.i("HeartbeatManager", "hb use job", new Object[0]);
                        b = new h(context);
                    } else if (GlobalConfig.isAlarmHeartbeatEnable()) {
                        ALog.i("HeartbeatManager", "hb use alarm", new Object[0]);
                        b = new e(context);
                    } else {
                        ALog.i("HeartbeatManager", "hb use default", new Object[0]);
                        b = new f(context);
                    }
                }
            }
        }
        return b;
    }
}
