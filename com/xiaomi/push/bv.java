package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.push.ad;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class bv {
    public static volatile bv a;

    /* renamed from: a, reason: collision with other field name */
    public Context f261a;

    /* renamed from: a, reason: collision with other field name */
    public bu f262a;

    /* renamed from: a, reason: collision with other field name */
    public final HashMap<String, bt> f264a = new HashMap<>();

    /* renamed from: a, reason: collision with other field name */
    public ThreadPoolExecutor f265a = new TransmitThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a, reason: collision with other field name */
    public final ArrayList<a> f263a = new ArrayList<>();

    public static abstract class a implements Runnable {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public bt f266a;

        /* renamed from: a, reason: collision with other field name */
        public a f267a;

        /* renamed from: a, reason: collision with other field name */
        public String f268a;

        /* renamed from: a, reason: collision with other field name */
        public WeakReference<Context> f269a;
        public String b;

        /* renamed from: a, reason: collision with other field name */
        public Random f270a = new Random();
        public int a = 0;

        /* renamed from: a, reason: collision with other method in class */
        public Object mo1267a() {
            return null;
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void b(Context context) {
        }

        /* renamed from: a, reason: collision with other method in class */
        public String m1268a() {
            return this.f268a;
        }

        public SQLiteDatabase a() {
            return this.f266a.getWritableDatabase();
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            final Context context;
            WeakReference<Context> weakReference = this.f269a;
            if (weakReference != null && (context = weakReference.get()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) != null && this.f266a != null && !TextUtils.isEmpty(this.f268a)) {
                File file = new File(this.f268a);
                t.a(context, new File(file.getParentFile(), az.b(file.getAbsolutePath())), new Runnable() { // from class: com.xiaomi.push.bv.a.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SQLiteDatabase sQLiteDatabaseA = null;
                        try {
                            try {
                                sQLiteDatabaseA = a.this.a();
                                if (sQLiteDatabaseA != null) {
                                    if (sQLiteDatabaseA.isOpen()) {
                                        sQLiteDatabaseA.beginTransaction();
                                        a.this.a(context, sQLiteDatabaseA);
                                        sQLiteDatabaseA.setTransactionSuccessful();
                                    }
                                    try {
                                        sQLiteDatabaseA.endTransaction();
                                    } catch (Exception e) {
                                        e = e;
                                        com.xiaomi.channel.commonutils.logger.b.a(e);
                                        a.this.a(context);
                                    }
                                }
                                bt btVar = a.this.f266a;
                                if (btVar != null) {
                                    btVar.close();
                                }
                            } catch (Exception e2) {
                                com.xiaomi.channel.commonutils.logger.b.a(e2);
                                if (sQLiteDatabaseA != null) {
                                    try {
                                        sQLiteDatabaseA.endTransaction();
                                    } catch (Exception e3) {
                                        e = e3;
                                        com.xiaomi.channel.commonutils.logger.b.a(e);
                                        a.this.a(context);
                                    }
                                }
                                bt btVar2 = a.this.f266a;
                                if (btVar2 != null) {
                                    btVar2.close();
                                }
                            }
                            a.this.a(context);
                        } catch (Throwable th) {
                            if (sQLiteDatabaseA != null) {
                                try {
                                    sQLiteDatabaseA.endTransaction();
                                } catch (Exception e4) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                                    a.this.a(context);
                                    throw th;
                                }
                            }
                            bt btVar3 = a.this.f266a;
                            if (btVar3 != null) {
                                btVar3.close();
                            }
                            a.this.a(context);
                            throw th;
                        }
                    }
                });
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1269a() {
            if (this.f266a != null && !TextUtils.isEmpty(this.b) && this.f269a != null) {
                return false;
            }
            return true;
        }

        public a(String str) {
            this.f268a = str;
        }

        public void a(a aVar) {
            this.f267a = aVar;
        }

        public void a(Context context) {
            if (this.f267a != null) {
                this.f267a.a(context, mo1267a());
            }
            b(context);
        }

        public void a(Context context, Object obj) {
            bv.a(context).a(this);
        }

        public void a(bt btVar, Context context) {
            this.f266a = btVar;
            this.b = btVar.a();
            this.f269a = new WeakReference<>(context);
        }
    }

    public static abstract class b<T> extends a {
        public CallbackRunnable _d_p;
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public String f272a;

        /* renamed from: a, reason: collision with other field name */
        public List<String> f273a;

        /* renamed from: a, reason: collision with other field name */
        public String[] f274a;
        public List<T> b;
        public String c;
        public String d;
        public String e;

        public abstract T a(Context context, Cursor cursor);

        public abstract void a(Context context, List<T> list);

        @Override // com.xiaomi.push.bv.a
        public SQLiteDatabase a() {
            return ((a) this).f266a.getReadableDatabase();
        }

        @Override // com.xiaomi.push.bv.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.b.clear();
            List<String> list = this.f273a;
            String strValueOf = null;
            if (list != null && list.size() > 0) {
                strArr = new String[this.f273a.size()];
                this.f273a.toArray(strArr);
            } else {
                strArr = null;
            }
            int i = this.a;
            if (i > 0) {
                strValueOf = String.valueOf(i);
            }
            Cursor cursorQuery = sQLiteDatabase.query(super.b, strArr, this.f272a, this.f274a, this.c, this.d, this.e, strValueOf);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tA = a(context, cursorQuery);
                    if (tA != null) {
                        this.b.add(tA);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            a(context, (List) this.b);
        }

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.b = new ArrayList();
            this.f273a = list;
            this.f272a = str2;
            this.f274a = strArr;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.a = i;
        }
    }

    private void a() {
        ad.a(this.f261a).b(new ad.a() { // from class: com.xiaomi.push.bv.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.ad.a
            /* renamed from: a */
            public String mo1257a() {
                return "100957";
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (bv.this.f263a) {
                    if (bv.this.f263a.size() > 0) {
                        if (bv.this.f263a.size() > 1) {
                            bv bvVar = bv.this;
                            bvVar.a(bvVar.f263a);
                        } else {
                            bv bvVar2 = bv.this;
                            bvVar2.b((a) bvVar2.f263a.get(0));
                        }
                        bv.this.f263a.clear();
                        System.gc();
                    }
                }
            }
        }, com.xiaomi.push.service.ah.a(this.f261a).a(gj.StatDataProcessFrequency.a(), 5));
    }

    public void a(Runnable runnable) {
        if (!this.f265a.isShutdown()) {
            this.f265a.execute(runnable);
        }
    }

    public static class c extends a {
        public CallbackRunnable _d_p;
        public ArrayList<a> a;

        @Override // com.xiaomi.push.bv.a
        public final void a(Context context) {
            super.a(context);
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context);
                }
            }
        }

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.bv.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context, sQLiteDatabase);
                }
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1266a(String str) {
        return a(str).a();
    }

    public bv(Context context) {
        this.f261a = context;
    }

    public static bv a(Context context) {
        if (a == null) {
            synchronized (bv.class) {
                if (a == null) {
                    a = new bv(context);
                }
            }
        }
        return a;
    }

    public void b(a aVar) {
        bt btVarA;
        if (aVar == null) {
            return;
        }
        if (this.f262a != null) {
            String strM1268a = aVar.m1268a();
            synchronized (this.f264a) {
                btVarA = this.f264a.get(strM1268a);
                if (btVarA == null) {
                    btVarA = this.f262a.a(this.f261a, strM1268a);
                    this.f264a.put(strM1268a, btVarA);
                }
            }
            if (!this.f265a.isShutdown()) {
                aVar.a(btVarA, this.f261a);
                a((Runnable) aVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec init method first!");
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f262a != null) {
            HashMap map = new HashMap();
            if (!this.f265a.isShutdown()) {
                Iterator<a> it = arrayList.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.m1269a()) {
                        next.a(a(next.m1268a()), this.f261a);
                    }
                    ArrayList arrayList2 = (ArrayList) map.get(next.m1268a());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map.put(next.m1268a(), arrayList2);
                    }
                    arrayList2.add(next);
                }
                for (String str : map.keySet()) {
                    ArrayList arrayList3 = (ArrayList) map.get(str);
                    if (arrayList3 != null && arrayList3.size() > 0) {
                        c cVar = new c(str, arrayList3);
                        cVar.a(((a) arrayList3.get(0)).f266a, this.f261a);
                        this.f265a.execute(cVar);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec setDbHelperFactory method first!");
    }

    private bt a(String str) {
        bt btVarA;
        bt btVar = this.f264a.get(str);
        if (btVar == null) {
            synchronized (this.f264a) {
                btVarA = this.f262a.a(this.f261a, str);
                this.f264a.put(str, btVarA);
            }
            return btVarA;
        }
        return btVar;
    }

    public void a(a aVar) {
        bt btVarA;
        if (aVar == null) {
            return;
        }
        if (this.f262a != null) {
            String strM1268a = aVar.m1268a();
            synchronized (this.f264a) {
                btVarA = this.f264a.get(strM1268a);
                if (btVarA == null) {
                    btVarA = this.f262a.a(this.f261a, strM1268a);
                    this.f264a.put(strM1268a, btVarA);
                }
            }
            if (!this.f265a.isShutdown()) {
                aVar.a(btVarA, this.f261a);
                synchronized (this.f263a) {
                    this.f263a.add(aVar);
                    a();
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec init method first!");
    }

    public static class e extends a {
        public CallbackRunnable _d_p;
        public ContentValues a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.a = contentValues;
        }

        @Override // com.xiaomi.push.bv.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.b, null, this.a);
        }
    }

    public static class d extends a {
        public CallbackRunnable _d_p;
        public String a;

        /* renamed from: a, reason: collision with other field name */
        public String[] f275a;

        @Override // com.xiaomi.push.bv.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.b, this.a, this.f275a);
        }

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.a = str2;
            this.f275a = strArr;
        }
    }
}
