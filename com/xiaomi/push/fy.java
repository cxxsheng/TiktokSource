package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ae;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class fy {

    /* renamed from: a, reason: collision with other field name */
    public static ae f576a = new ae(true);
    public static volatile int a = -1;

    /* renamed from: a, reason: collision with other field name */
    public static long f575a = System.currentTimeMillis();

    /* renamed from: a, reason: collision with other field name */
    public static final Object f578a = new Object();

    /* renamed from: a, reason: collision with other field name */
    public static List<a> f580a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a, reason: collision with other field name */
    public static String f579a = "";

    /* renamed from: a, reason: collision with other field name */
    public static com.xiaomi.push.providers.a f577a = null;

    public static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f575a;
            f575a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * (i == 0 ? 13 : 11)) / 10;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    public static void a(a aVar) {
        for (a aVar2 : f580a) {
            if (aVar2.a(aVar)) {
                aVar2.f583b += aVar.f583b;
                return;
            }
        }
        f580a.add(aVar);
    }

    public static int b(Context context) {
        au auVarM1218a = at.m1218a();
        if (auVarM1218a == null) {
            return -1;
        }
        return auVarM1218a.a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1521a(Context context) {
        a = b(context);
    }

    public static class a {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public long f581a;

        /* renamed from: a, reason: collision with other field name */
        public String f582a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public long f583b;

        /* renamed from: b, reason: collision with other field name */
        public String f584b;

        public boolean a(a aVar) {
            if (TextUtils.equals(aVar.f582a, this.f582a) && TextUtils.equals(aVar.f584b, this.f584b) && aVar.a == this.a && aVar.b == this.b && Math.abs(aVar.f581a - this.f581a) <= 5000) {
                return true;
            }
            return false;
        }

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f582a = str;
            this.f581a = j;
            this.a = i;
            this.b = i2;
            this.f584b = str2;
            this.f583b = j2;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static com.xiaomi.push.providers.a m1518a(Context context) {
        com.xiaomi.push.providers.a aVar = f577a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f577a = aVar2;
        return aVar2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized void m1522a(String str) {
        if (!j.m1708d() && !TextUtils.isEmpty(str)) {
            f579a = str;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized String m1519a(Context context) {
        if (!TextUtils.isEmpty(f579a)) {
            return f579a;
        }
        return "";
    }

    public static int a(Context context) {
        if (a == -1) {
            a = b(context);
        }
        return a;
    }

    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f950a) {
                SQLiteDatabase writableDatabase = m1518a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(Constants.PACKAGE_NAME, aVar.f582a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f581a));
                        contentValues.put("network_type", Integer.valueOf(aVar.a));
                        contentValues.put("bytes", Long.valueOf(aVar.f583b));
                        contentValues.put("rcv", Integer.valueOf(aVar.b));
                        contentValues.put("imsi", aVar.f584b);
                        writableDatabase.insert("traffic", null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    public static void a(final Context context, String str, long j, boolean z, long j2) {
        int iA;
        boolean zIsEmpty;
        String strM1519a;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iA = a(context))) {
            return;
        }
        synchronized (f578a) {
            zIsEmpty = f580a.isEmpty();
            if (iA == 0) {
                strM1519a = m1519a(context);
            } else {
                strM1519a = "";
            }
            a(new a(str, j2, iA, z ? 1 : 0, strM1519a, j));
        }
        if (zIsEmpty) {
            f576a.a(new ae.b() { // from class: com.xiaomi.push.fy.1
                @Override // com.xiaomi.push.ae.b
                public void b() {
                    ArrayList arrayList;
                    synchronized (fy.f578a) {
                        arrayList = new ArrayList(fy.f580a);
                        fy.f580a.clear();
                    }
                    fy.b(context, arrayList);
                }
            }, 5000L);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }
}
