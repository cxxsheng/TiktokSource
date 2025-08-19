package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public class dc implements LoggerInterface {
    public static volatile dc a;

    /* renamed from: a, reason: collision with other field name */
    public Context f354a;

    /* renamed from: a, reason: collision with other field name */
    public Handler f355a;
    public String b;

    /* renamed from: a, reason: collision with other field name */
    public static final SimpleDateFormat f352a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: a, reason: collision with other field name */
    public static String f351a = "/MiPushLog";

    /* renamed from: a, reason: collision with other field name */
    public static List<Pair<String, Throwable>> f353a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113 A[ORIG_RETURN, RETURN] */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m1341a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.dc.m1341a():void");
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void setTag(String str) {
        this.b = str;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String str) {
        log(str, null);
    }

    public static dc a(Context context) {
        if (a == null) {
            synchronized (dc.class) {
                if (a == null) {
                    a = new dc(context);
                }
            }
        }
        return a;
    }

    public dc(Context context) {
        this.f354a = context;
        if (context.getApplicationContext() != null) {
            this.f354a = context.getApplicationContext();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f354a.getPackageName());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Process.myPid());
        this.b = StringBuilderCache.release(sb);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Log2FileHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "dc_<init>_a");
        this.f355a = transmitHandler;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(final String str, final Throwable th) {
        this.f355a.post(new Runnable() { // from class: com.xiaomi.push.dc.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                dc.f353a.add(new Pair(String.format("%1$s %2$s %3$s ", dc.f352a.format(new Date()), dc.this.b, str), th));
                if (dc.f353a.size() > 20000) {
                    int size = (dc.f353a.size() - 20000) + 50;
                    for (int i = 0; i < size; i++) {
                        try {
                            if (dc.f353a.size() > 0) {
                                dc.f353a.remove(0);
                            }
                        } catch (IndexOutOfBoundsException unused) {
                        }
                    }
                    List list = dc.f353a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flush ");
                    sb.append(size);
                    sb.append(" lines logs.");
                    list.add(new Pair(String.format("%1$s %2$s %3$s ", dc.f352a.format(new Date()), dc.this.b, StringBuilderCache.release(sb)), null));
                }
                try {
                    dc.this.m1341a();
                } catch (Exception unused2) {
                }
            }
        });
    }
}
