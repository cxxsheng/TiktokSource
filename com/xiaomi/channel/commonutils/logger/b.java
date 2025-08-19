package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.j;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class b {
    public static int a = 2;

    /* renamed from: a, reason: collision with other field name */
    public static Context f102a;

    /* renamed from: a, reason: collision with other field name */
    public static LoggerInterface f103a;

    /* renamed from: a, reason: collision with other field name */
    public static final Integer f104a;

    /* renamed from: a, reason: collision with other field name */
    public static String f105a;

    /* renamed from: a, reason: collision with other field name */
    public static final HashMap<Integer, Long> f106a;

    /* renamed from: a, reason: collision with other field name */
    public static AtomicInteger f107a;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f108a;
    public static final HashMap<Integer, String> b;

    /* renamed from: b, reason: collision with other field name */
    public static boolean f109b;

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1122a() {
        return false;
    }

    public static Integer a(String str) {
        if (a <= 1) {
            Integer numValueOf = Integer.valueOf(f107a.incrementAndGet());
            f106a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
            b.put(numValueOf, str);
            LoggerInterface loggerInterface = f103a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" starts");
            loggerInterface.log(StringBuilderCache.release(sb));
            return numValueOf;
        }
        return f104a;
    }

    public static void a(Integer num) {
        if (a <= 1) {
            HashMap<Integer, Long> map = f106a;
            if (map.containsKey(num)) {
                long jLongValue = map.remove(num).longValue();
                String strRemove = b.remove(num);
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                LoggerInterface loggerInterface = f103a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRemove);
                sb.append(" ends in ");
                sb.append(jCurrentTimeMillis);
                sb.append(" ms");
                loggerInterface.log(StringBuilderCache.release(sb));
            }
        }
    }

    public static void a(int i, String str) {
        if (i >= a) {
            f103a.log(str);
        } else {
            m1122a();
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= a) {
            f103a.log("", th);
        } else {
            m1122a();
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= a) {
            f103a.log(str, th);
        } else {
            m1122a();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1118a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(b());
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String a(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder("[Tid:");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("] [");
        sb.append(str);
        sb.append("] ");
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set log level as ");
            sb.append(i);
            a(2, StringBuilderCache.release(sb));
        }
        a = i;
    }

    public static void a(Context context) {
        f102a = context;
        if (j.m1703a(context)) {
            f108a = true;
        }
        if (j.m1702a()) {
            f109b = true;
        }
    }

    public static int a() {
        return a;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XMPush-");
        sb.append(Process.myPid());
        f105a = StringBuilderCache.release(sb);
        f103a = new a();
        f106a = new HashMap<>();
        b = new HashMap<>();
        f104a = -1;
        f107a = new AtomicInteger(1);
    }

    public static String b() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Tid:");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("] ");
        return StringBuilderCache.release(sb);
    }

    public static class a implements LoggerInterface {
        public String a = b.f105a;

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.a = str;
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f103a = loggerInterface;
    }

    public static void d(String str) {
        if (m1123a(4)) {
            a(4, m1118a(str));
        }
    }

    public static void e(String str) {
        if (f108a) {
            m1119a(str);
        } else {
            if (f109b) {
                return;
            }
            m1119a(str);
        }
    }

    public static void c(String str) {
        if (m1123a(0)) {
            a(1, m1118a(str));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1119a(String str) {
        if (m1123a(2)) {
            a(2, m1118a(str));
        }
    }

    public static void b(String str) {
        if (m1123a(0)) {
            a(0, m1118a(str));
        }
    }

    public static void a(Throwable th) {
        if (m1123a(4)) {
            a(4, th);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1123a(int i) {
        if (i < a && !m1122a()) {
            return false;
        }
        return true;
    }

    public static void b(String str, Object... objArr) {
        if (m1123a(1)) {
            a(1, a(str, objArr));
        }
    }

    public static void c(String str, String str2) {
        if (m1123a(4)) {
            a(4, b(str, str2));
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public static void m1124b(String str, String str2) {
        if (m1123a(1)) {
            a(1, b(str, str2));
        }
    }

    public static void d(String str, String str2) {
        if (f108a) {
            m1120a(str, str2);
        } else {
            if (f109b) {
                return;
            }
            m1120a(str, str2);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1120a(String str, String str2) {
        if (m1123a(2)) {
            a(2, b(str, str2));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1121a(String str, Object... objArr) {
        if (m1123a(2)) {
            a(2, a(str, objArr));
        }
    }

    public static String b(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(b());
        sb.append(a(str, str2));
        return StringBuilderCache.release(sb);
    }

    public static void a(String str, Throwable th) {
        if (m1123a(4)) {
            a(4, m1118a(str), th);
        }
    }
}
