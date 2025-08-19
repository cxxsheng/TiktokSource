package com.bytedance.imc.resource.impl;

import X.C1113430eyI;
import X.C141V;
import X.C1EJU;
import X.C1EJV;
import android.app.Application;
import com.bytedance.imc.resource.utils.ThreadUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IMCResourceManager {
    public static Application LIZ;
    public static C1EJV LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(54));
    public static boolean LIZLLL = true;
    public static boolean LJ;

    public static void LIZIZ(String version) {
        C1EJV c1ejvLIZ;
        Intrinsics.checkNotNullParameter(version, "version");
        C1EJV c1ejv = LIZIZ;
        if (c1ejv != null) {
            C1EJU c1eju = new C1EJU();
            String str = c1ejv.LIZJ;
            C1EJV c1ejv2 = c1eju.LIZ;
            c1ejv2.LIZJ = str;
            c1ejv2.LJFF = c1ejv.LJFF;
            c1ejv2.LJI = c1ejv.LJI;
            c1ejv2.LIZIZ = c1ejv.LIZIZ;
            c1ejv2.LIZ = c1ejv.LIZ;
            c1ejv2.LIZLLL = c1ejv.LIZLLL;
            c1ejv2.LJ = c1ejv.LJ;
            c1ejv2.LJII = version;
            c1ejvLIZ = c1eju.LIZ();
        } else {
            c1ejvLIZ = null;
        }
        LIZIZ = c1ejvLIZ;
    }

    public static void LIZ(List ids, Map extraMaps, C1113430eyI callBack) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(extraMaps, "extraMaps");
        if (((ArrayList) ids).isEmpty()) {
            ThreadUtilsKt.LIZIZ(new ALambdaS871S0100000_40(callBack, 52));
        } else {
            C141V.LIZ(ids, extraMaps, callBack);
        }
    }
}
