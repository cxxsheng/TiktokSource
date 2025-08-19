package com.bytedance.android.shopping.commentv3.utils;

import X.C0DMV;
import X.C15SB;
import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InteractionPerfMonitor {
    public static final Lazy<Map<String, InteractionPerfMonitor>> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(21));
    public String LIZ = "";
    public String LIZIZ = "";
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;

    public final void LIZ(Context context, int i, String type, String key) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZJ;
        long j2 = jCurrentTimeMillis - j;
        if (j > 0 && j2 > 0) {
            C15SB c15sb = new C15SB();
            c15sb.a = i;
            String str = this.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c15sb.b = str;
            String str2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c15sb.c = str2;
            c15sb.d = jCurrentTimeMillis - this.LIZJ;
            c15sb.f = this.LJ - this.LIZLLL;
            c15sb.g = this.LJI - this.LJFF;
            c15sb.h = jCurrentTimeMillis - this.LJII;
            c15sb.i = type;
            C0DMV.LIZIZ(c15sb, context, null);
            LJIIIIZZ.getValue().remove(key);
        }
    }
}
