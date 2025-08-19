package com.bytedance.android.shopping.anchorv3.commentv2.monitor;

import X.C0DMV;
import X.C15SB;
import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentPerformanceMonitor {
    public static final Lazy<Map<String, CommentPerformanceMonitor>> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(15));
    public String LIZ = "";
    public String LIZIZ = "";
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public final void LIZ(Context context, int i, String type, String key) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZJ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C15SB c15sb = new C15SB();
        c15sb.a = i;
        String str = this.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c15sb.b = str;
        String str2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c15sb.c = str2;
        c15sb.d = jCurrentTimeMillis - this.LIZJ;
        c15sb.e = this.LJ - this.LIZLLL;
        c15sb.f = this.LJI - this.LJFF;
        c15sb.g = this.LJIIIIZZ - this.LJII;
        c15sb.h = jCurrentTimeMillis - this.LJIIIZ;
        c15sb.i = type;
        C0DMV.LIZIZ(c15sb, context, null);
        LJIIJ.getValue().remove(key);
    }
}
