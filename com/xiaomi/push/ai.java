package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ai implements ah, InvocationHandler {
    public static final String[][] a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* renamed from: a, reason: collision with other field name */
    public Context f207a;

    /* renamed from: a, reason: collision with other field name */
    public Class f209a;

    /* renamed from: a, reason: collision with other field name */
    public Method f211a;
    public Class b;

    /* renamed from: b, reason: collision with other field name */
    public Method f212b;
    public Method c;
    public Method d;
    public Method e;
    public Method f;
    public Method g;

    /* renamed from: a, reason: collision with other field name */
    public final Object f210a = new Object();

    /* renamed from: a, reason: collision with other field name */
    public volatile int f205a = 0;

    /* renamed from: a, reason: collision with other field name */
    public volatile long f206a = 0;

    /* renamed from: a, reason: collision with other field name */
    public volatile a f208a = null;

    public class a {

        /* renamed from: a, reason: collision with other field name */
        public Boolean f213a;

        /* renamed from: a, reason: collision with other field name */
        public String f214a;
        public String b;
        public String c;
        public String d;

        public boolean a() {
            if (!TextUtils.isEmpty(this.f214a) || !TextUtils.isEmpty(this.b) || !TextUtils.isEmpty(this.c) || !TextUtils.isEmpty(this.d)) {
                this.f213a = Boolean.TRUE;
            }
            if (this.f213a != null) {
                return true;
            }
            return false;
        }

        public a() {
        }
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public String mo1210a() {
        a("getOAID");
        if (this.f208a == null) {
            return null;
        }
        return this.f208a.b;
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public boolean mo1211a() {
        a("isSupported");
        if (this.f208a != null && Boolean.TRUE.equals(this.f208a.f213a)) {
            return true;
        }
        return false;
    }

    private void a() {
        synchronized (this.f210a) {
            try {
                this.f210a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    public static void b(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mdid:");
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    public ai(Context context) {
        this.f207a = context.getApplicationContext();
        a(context);
        b(context);
    }

    private void b(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = -jElapsedRealtime;
        Class cls = this.b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                a(this.f211a, this.f209a.newInstance(), context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(classLoader, new Class[]{this.b}, this));
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call init sdk error:");
                sb.append(th);
                b(StringBuilderCache.release(sb));
            }
        } else {
            jElapsedRealtime = j;
        }
        this.f206a = jElapsedRealtime;
    }

    public static boolean a(Object obj) {
        if (!(obj instanceof Boolean) && !(obj instanceof Character) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double)) {
            return false;
        }
        return true;
    }

    private void a(String str) {
        if (this.f208a != null) {
            return;
        }
        long j = this.f206a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
        int i = this.f205a;
        if (jElapsedRealtime > PageSessionHandleDelay.DEFAULT && i < 3) {
            synchronized (this.f210a) {
                if (this.f206a == j && this.f205a == i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("retry, current count is ");
                    sb.append(i);
                    b(StringBuilderCache.release(sb));
                    this.f205a++;
                    b(this.f207a);
                    j = this.f206a;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                }
            }
        }
        if (this.f208a == null && j >= 0 && jElapsedRealtime <= PageSessionHandleDelay.DEFAULT && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            synchronized (this.f210a) {
                if (this.f208a == null) {
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" wait...");
                        b(StringBuilderCache.release(sb2));
                        this.f210a.wait(PageSessionHandleDelay.DEFAULT);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void a(Context context) {
        Class<?> clsA = a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> clsA2 = null;
        Class<?> clsA3 = null;
        int i = 0;
        while (true) {
            String[][] strArr = a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            clsA2 = a(context, strArr2[0]);
            clsA3 = a(context, strArr2[1]);
            if (clsA2 != null && clsA3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("found class in index ");
                sb.append(i);
                b(StringBuilderCache.release(sb));
                break;
            }
            i++;
        }
        this.f209a = clsA;
        this.f211a = a(clsA, "InitSdk", (Class<?>[]) new Class[]{Context.class, clsA2});
        this.b = clsA2;
        this.c = a(clsA3, "getOAID", (Class<?>[]) new Class[0]);
        this.f = a(clsA3, "isSupported", (Class<?>[]) new Class[0]);
        this.g = a(clsA3, "shutDown", (Class<?>[]) new Class[0]);
    }

    public static Class<?> a(Context context, String str) {
        try {
            return q.a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null) {
            try {
                return cls.getMethod(str, clsArr);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    public static <T> T a(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                if (t2 != null) {
                    return t2;
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f206a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            int length = objArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !a(obj2)) {
                    aVar.b = (String) a(this.c, obj2, new Object[0]);
                    aVar.f213a = (Boolean) a(this.f, obj2, new Object[0]);
                    a(this.g, obj2, new Object[0]);
                    if (aVar.a()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has get succ, check duplicate:");
                        if (this.f208a != null) {
                            z = true;
                        }
                        sb.append(z);
                        b(StringBuilderCache.release(sb));
                        synchronized (ai.class) {
                            if (this.f208a == null) {
                                this.f208a = aVar;
                            }
                        }
                    }
                }
                i++;
            }
        }
        a();
        return null;
    }
}
