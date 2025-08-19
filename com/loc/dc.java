package com.loc;

import android.os.SystemClock;
import com.loc.db;
import java.util.List;

/* loaded from: classes41.dex */
public final class dc {
    public static volatile dc g;
    public static Object h = new Object();
    public long c;
    public eh d;
    public eh f = new eh();
    public db a = new db();
    public dd b = new dd();
    public cy e = new cy();

    public static class a {
        public eh a;
        public List<ei> b;
        public long c;
        public long d;
        public boolean e;
        public long f;
        public byte g;
        public String h;
        public List<eb> i;
        public boolean j;
    }

    public static dc a() {
        if (g == null) {
            synchronized (h) {
                if (g == null) {
                    g = new dc();
                }
            }
        }
        return g;
    }

    public final de a(a aVar) {
        de deVar = null;
        if (aVar == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        eh ehVar = this.d;
        if (ehVar == null || aVar.a.a(ehVar) >= 10.0d) {
            db.a aVarA = this.a.a(aVar.a, aVar.j, aVar.g, aVar.h, aVar.i);
            List<ei> listA = this.b.a(aVar.a, aVar.b, aVar.e, aVar.d, jCurrentTimeMillis);
            if (aVarA != null || listA != null) {
                dz.a(this.f, aVar.a, aVar.f, jCurrentTimeMillis);
                deVar = new de(0, this.e.a(this.f, aVarA, aVar.c, listA));
            }
            this.d = aVar.a;
            this.c = jElapsedRealtime;
        }
        return deVar;
    }
}
