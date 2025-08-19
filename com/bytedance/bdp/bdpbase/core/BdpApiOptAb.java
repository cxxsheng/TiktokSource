package com.bytedance.bdp.bdpbase.core;

import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpApiOptAb {
    public static final BdpApiOptAb INSTANCE = new BdpApiOptAb();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(218));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(221));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(248));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(249));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(222));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(220));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(219));

    @JvmStatic
    public static /* synthetic */ void isPreAllCtxService$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isPreLaunchCtxService$annotations() {
    }

    @JvmStatic
    public static final boolean isApiCostOpt() {
        return INSTANCE.getApiOptJo().optBoolean("cost_opt");
    }

    public static final boolean isPreAllCtxService() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static final boolean isPreLaunchCtxService() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public final JSONObject getApiOptJo() {
        return (JSONObject) LIZ.getValue();
    }

    public final HashSet<String> getDEF_NO_CB_SET() {
        return (HashSet) LIZJ.getValue();
    }

    public final JSONArray getDEF_NO_PRE_HANDLE_SET() {
        return (JSONArray) LIZLLL.getValue();
    }

    @JvmStatic
    public static final boolean isHitNoCallbackOpt(String str) {
        INSTANCE.getClass();
        return CollectionsKt___CollectionsKt.contains((Set) LIZIZ.getValue(), str);
    }

    @JvmStatic
    public static final boolean noPreHandle(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        INSTANCE.getClass();
        return ((Set) LJ.getValue()).contains(apiName);
    }
}
