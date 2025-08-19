package com.bytedance.ies.android.loki_base.utils;

import X.C1519230pWo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class GsonUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(48));

    public static Object LIZ(String str, Class cls) {
        Object objCreateFailure;
        try {
            objCreateFailure = ((Gson) LIZ.getValue()).fromJson(str, cls);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.ut.GsonUtils", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1519230pWo.LIZ(20, "数据解码错误", "数据解码错误", null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("method", "fromJson"), TuplesKt.to("error", String.valueOf(thM1869exceptionOrNullimpl.getMessage()))));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
