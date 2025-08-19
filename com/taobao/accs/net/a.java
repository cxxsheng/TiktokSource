package com.taobao.accs.net;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.SessionCenter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class a {
    public String b;
    public int c;
    public Context d;
    public com.taobao.accs.data.d e;
    public int f;
    public volatile boolean g;
    public com.taobao.accs.client.b h;
    public AccsClientConfig i;
    public String j;
    public String k;

    /* renamed from: m, reason: collision with root package name */
    public String f14190m;
    public long n;
    public Runnable o;
    public ScheduledFuture<?> p;
    public String a = "android@umeng";
    public LinkedHashMap<Integer, Message> l = new LinkedHashMap<Integer, Message>() { // from class: com.taobao.accs.net.BaseConnection$1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Integer, Message> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    };

    public String a(int i) {
        return i != 1 ? i != 2 ? (i == 3 || i != 4) ? "DISCONNECTED" : "DISCONNECTING" : "CONNECTING" : "CONNECTED";
    }

    public abstract void a();

    public abstract void a(Message message, boolean z);

    public abstract void a(String str, boolean z);

    public abstract void a(boolean z, boolean z2);

    public abstract void b();

    public abstract String c();

    public void d() {
    }

    public boolean h() {
        return true;
    }

    public String i() {
        return this.b;
    }

    public void f() {
        ScheduledFuture<?> scheduledFuture = this.p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    public void e() {
        if (this.o == null) {
            this.o = new c(this);
        }
        f();
        this.p = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.o, 40000L, TimeUnit.MILLISECONDS);
    }

    public String g() {
        String inappHost = this.i.getInappHost();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(inappHost);
        return StringBuilderCache.release(sb);
    }

    public void k() {
        try {
            ThreadPoolExecutorFactory.schedule(new d(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            ALog.w(c(), "startChannelService", th, new Object[0]);
        }
    }

    public com.taobao.accs.client.b j() {
        if (this.h == null) {
            ALog.d(c(), "new ClientManager", "configTag", this.f14190m);
            this.h = new com.taobao.accs.client.b(this.d, this.f14190m);
        }
        return this.h;
    }

    public void a(Context context) {
        try {
            Config.Builder builder = new Config.Builder();
            builder.setAppkey(this.b);
            builder.setTag(this.i.getAppKey());
            SessionCenter.init(context, builder.build());
        } catch (Throwable th) {
            ALog.e(c(), "initAwcn", th, new Object[0]);
        }
    }

    public void b(int i) {
        if (i < 0) {
            ALog.e(c(), "reSendAck", "dataId", Integer.valueOf(i));
            Message message = this.l.get(Integer.valueOf(i));
            if (message != null) {
                a(message, 5000);
            }
        }
    }

    public String a(String str) {
        String strEncode;
        Object obj;
        String strG = UtilityImpl.g(this.d);
        try {
            strEncode = URLEncoder.encode(strG);
        } catch (Throwable th) {
            ALog.e(c(), "buildAuthUrl", th, new Object[0]);
            strEncode = strG;
        }
        String strA = UtilityImpl.a(i(), this.i.getAppSecret(), strG);
        StringBuilder sb = new StringBuilder(256);
        sb.append(str);
        sb.append("auth?1=");
        sb.append(strEncode);
        sb.append("&2=");
        sb.append(strA);
        sb.append("&3=");
        sb.append(i());
        if (this.k != null) {
            sb.append("&4=");
            sb.append(this.k);
        }
        sb.append("&5=");
        sb.append(this.c);
        sb.append("&6=");
        sb.append(UtilityImpl.d(this.d));
        sb.append("&7=");
        sb.append(UtilityImpl.d());
        sb.append("&8=");
        if (this.c == 1) {
            obj = "1.1.2";
        } else {
            obj = 221;
        }
        sb.append(obj);
        sb.append("&9=");
        sb.append(System.currentTimeMillis());
        sb.append("&10=1&11=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("&12=");
        sb.append(this.d.getPackageName());
        sb.append("&13=");
        sb.append(UtilityImpl.h(this.d));
        sb.append("&14=");
        sb.append(this.a);
        sb.append("&15=");
        sb.append(UtilityImpl.b(Build.MODEL));
        sb.append("&16=");
        sb.append(UtilityImpl.b(Build.BRAND));
        sb.append("&17=221&19=0&20=");
        sb.append(this.i.getStoreId());
        return sb.toString();
    }

    public void b(Message message, int i) {
        this.e.a(message, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2 */
    public boolean a(Message message, int i) {
        int i2 = 0;
        try {
            int i3 = message.retryTimes;
            if (i3 > 3) {
                return false;
            }
            message.retryTimes = i3 + 1;
            message.delyTime = i;
            String strC = c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reSend dataid:");
            sb.append(message.dataId);
            sb.append(" retryTimes:");
            sb.append(message.retryTimes);
            ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
            b(message, true);
            i2 = 1;
            return true;
        } catch (Throwable th) {
            this.e.a(message, -8);
            ALog.e(c(), "reSend error", th, new Object[i2]);
            return i2;
        }
    }

    public void b(Message message, boolean z) {
        long jA;
        if (!message.isAck && !UtilityImpl.f(this.d)) {
            ALog.e(c(), "sendMessage ready no network", "dataId", message.dataId);
            this.e.a(message, -13);
            return;
        }
        if (message.getType() != 2) {
            jA = this.e.c.a(message.serviceId, message.bizId);
            if (jA == -1) {
                ALog.e(c(), "sendMessage ready server limit high", "dataId", message.dataId);
                this.e.a(message, 70021);
                return;
            } else if (jA == -1000) {
                ALog.e(c(), "sendMessage ready server limit high for brush", "dataId", message.dataId);
                this.e.a(message, 70023);
                return;
            }
        } else {
            jA = 0;
        }
        if (jA > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.n;
            if (jCurrentTimeMillis > j) {
                message.delyTime = jA;
            } else {
                message.delyTime = (j + jA) - System.currentTimeMillis();
            }
            this.n = System.currentTimeMillis() + message.delyTime;
            ALog.e(c(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
        } else if ("accs".equals(message.serviceId)) {
            ALog.e(c(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
        } else if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(c(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
        }
        try {
            if (TextUtils.isEmpty(this.j)) {
                this.j = UtilityImpl.g(this.d);
            }
            if (!message.isTimeOut()) {
                a(message, z);
            } else {
                this.e.a(message, -9);
            }
        } catch (RejectedExecutionException unused) {
            this.e.a(message, 70008);
            ALog.e(c(), "sendMessage ready queue full", "size", Integer.valueOf(ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size()));
        }
    }

    public void a(String str, boolean z, long j) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new b(this, str, z), j, TimeUnit.MILLISECONDS);
    }

    public a(Context context, int i, String str) {
        this.b = "";
        this.c = i;
        this.d = context.getApplicationContext();
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        this.i = configByTag;
        if (configByTag != null) {
            this.f14190m = configByTag.getTag();
            this.b = this.i.getAppKey();
        }
        com.taobao.accs.data.d dVar = new com.taobao.accs.data.d(context, this);
        this.e = dVar;
        dVar.b = this.c;
        ALog.d(c(), "new connection", new Object[0]);
    }
}
