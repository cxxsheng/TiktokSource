package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.push.cd;
import com.xiaomi.push.dn;
import com.xiaomi.push.en;
import com.xiaomi.push.eo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class z {

    /* renamed from: a, reason: collision with other field name */
    public static final Pattern f1135a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");
    public static long a = 0;

    /* renamed from: a, reason: collision with other field name */
    public static ThreadPoolExecutor f1134a = new TransmitThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static void a() {
        dn.a aVarM1788a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((f1134a.getActiveCount() <= 0 || jCurrentTimeMillis - a >= 1800000) && en.m1456a().m1461a() && (aVarM1788a = ax.a().m1788a()) != null && aVarM1788a.e() > 0) {
            a = jCurrentTimeMillis;
            a(aVarM1788a.m1349a(), true);
        }
    }

    public static void b() throws Throwable {
        String strA = a("/proc/self/net/tcp");
        if (!TextUtils.isEmpty(strA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dump tcp for uid = ");
            sb.append(Process.myUid());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            com.xiaomi.channel.commonutils.logger.b.m1119a(strA);
        }
        String strA2 = a("/proc/self/net/tcp6");
        if (!TextUtils.isEmpty(strA2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dump tcp6 for uid = ");
            sb2.append(Process.myUid());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            com.xiaomi.channel.commonutils.logger.b.m1119a(strA2);
        }
    }

    public static String a(String str) throws Throwable {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File(str)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append("\n");
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        com.xiaomi.push.v.a(bufferedReader);
                        return string;
                    }
                }
            } catch (Exception unused) {
                com.xiaomi.push.v.a(bufferedReader);
                return null;
            } catch (Throwable th) {
                th = th;
                com.xiaomi.push.v.a(bufferedReader);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static boolean b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConnectivityTest: begin to connect to ");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            Socket socket = new Socket();
            socket.connect(cd.m1299a(str, 5222), 5000);
            socket.setTcpNoDelay(true);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ConnectivityTest: connect to ");
            sb2.append(str);
            sb2.append(" in ");
            sb2.append(jCurrentTimeMillis2);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            socket.close();
            return true;
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ConnectivityTest: could not connect to:");
            sb3.append(str);
            sb3.append(" exception: ");
            sb3.append(th.getClass().getSimpleName());
            sb3.append(" description: ");
            sb3.append(th.getMessage());
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb3));
            return false;
        }
    }

    public static void a(final List<String> list, final boolean z) {
        f1134a.execute(new Runnable() { // from class: com.xiaomi.push.service.z.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i;
                boolean zB = z.b("www.baidu.com:80");
                Iterator it = list.iterator();
                while (true) {
                    i = 1;
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (!zB && !z.b(str)) {
                            zB = false;
                        } else {
                            zB = true;
                            if (!z) {
                                break;
                            }
                        }
                    } else if (!zB) {
                        i = 2;
                    }
                }
                eo.a(i);
            }
        });
    }
}
