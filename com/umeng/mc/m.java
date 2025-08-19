package com.umeng.mc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class m {
    public static SQLiteOpenHelper b;
    public static Context d;
    public AtomicInteger a;
    public SQLiteDatabase c;

    public static class a {
        public static final m a = new m();
    }

    public m() {
        this.a = new AtomicInteger();
    }

    public synchronized void b() {
        try {
            if (this.a.decrementAndGet() == 0) {
                this.c.close();
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized SQLiteDatabase a() {
        if (this.a.incrementAndGet() == 1) {
            this.c = b.getWritableDatabase();
        }
        return this.c;
    }

    public static m a(Context context) {
        if (d == null) {
            Context context2 = Util.a;
            d = context2;
            b = l.a(context2);
        }
        return a.a;
    }
}
