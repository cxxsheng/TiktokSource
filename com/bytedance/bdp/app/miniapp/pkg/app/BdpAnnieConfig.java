package com.bytedance.bdp.app.miniapp.pkg.app;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpAnnieConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(95));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(94));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(108));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(97));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(99));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(100));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(107));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(103));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(101));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(96));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(105));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(104));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(102));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(106));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(98));

    public static JSONObject LIZIZ() {
        return (JSONObject) LIZ.getValue();
    }

    public static boolean LIZ(String appID) {
        Intrinsics.checkNotNullParameter(appID, "appID");
        if ((DebugUtil.isLocalTest() && BdpLocalAB.UseLynxMergeRuntime.getValue()) || ((HashSet) LJIILIIL.getValue()).contains(appID) || ((HashSet) LJIIJ.getValue()).contains(appID)) {
            return true;
        }
        return false;
    }
}
