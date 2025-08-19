package com.loc;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes41.dex */
public final class fh extends ez<ei> {
    public fh(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String a(ei eiVar) {
        return eiVar == null ? "" : eiVar.a();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public static void a2(ei eiVar, long j) {
        if (eiVar != null) {
            eiVar.f = j;
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public static int b2(ei eiVar) {
        if (eiVar == null) {
            return -113;
        }
        return eiVar.c;
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    public static long c2(ei eiVar) {
        if (eiVar == null) {
            return 0L;
        }
        return eiVar.f;
    }

    @Override // com.loc.ez
    public final /* bridge */ /* synthetic */ void a(ei eiVar, long j) {
        a2(eiVar, j);
    }

    @Override // com.loc.ez
    public final long b() {
        return ew.e;
    }

    @Override // com.loc.ez
    public final /* synthetic */ String b(ei eiVar) {
        return a(eiVar);
    }

    @Override // com.loc.ez
    public final /* synthetic */ int c(ei eiVar) {
        return b2(eiVar);
    }

    @Override // com.loc.ez
    public final long c() {
        return ew.f;
    }

    @Override // com.loc.ez
    public final /* synthetic */ long d(ei eiVar) {
        return c2(eiVar);
    }
}
