package com.loc;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes41.dex */
public final class fb extends ez<fc> {
    public fb(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String a(fc fcVar) {
        return fcVar == null ? "" : fcVar.b();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public static void a2(fc fcVar, long j) {
        if (fcVar != null) {
            fcVar.f8248t = j;
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public static int b2(fc fcVar) {
        if (fcVar == null) {
            return 99;
        }
        return fcVar.s;
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    public static long c2(fc fcVar) {
        if (fcVar == null) {
            return 0L;
        }
        return fcVar.f8248t;
    }

    @Override // com.loc.ez
    public final /* bridge */ /* synthetic */ void a(fc fcVar, long j) {
        a2(fcVar, j);
    }

    @Override // com.loc.ez
    public final long b() {
        return ew.g;
    }

    @Override // com.loc.ez
    public final /* synthetic */ String b(fc fcVar) {
        return a(fcVar);
    }

    @Override // com.loc.ez
    public final /* synthetic */ int c(fc fcVar) {
        return b2(fcVar);
    }

    @Override // com.loc.ez
    public final long c() {
        return ew.h;
    }

    @Override // com.loc.ez
    public final /* synthetic */ long d(fc fcVar) {
        return c2(fcVar);
    }
}
