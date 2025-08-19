package com.ss.android.ugc.aweme.utils;

import X.C1032070cr4;
import X.C752580TXh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS194S1100000_18;

/* loaded from: classes11.dex */
public final class RecommendCameraPositionCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(692));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        if (((Boolean) RecommendCameraPositionCacheSwitch.LIZ.getValue()).booleanValue()) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    objCreateFailure = (C752580TXh) GsonUtil.fromJson(LIZIZ().getString(str, ""), C752580TXh.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendCameraPositionCache", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C752580TXh c752580TXh = (C752580TXh) objCreateFailure;
                if (c752580TXh == null) {
                    return null;
                }
                return GsonUtil.toJson(c752580TXh.LIZ());
            }
        }
        return null;
    }

    public static void LIZJ(String str, List list) {
        if (((Boolean) RecommendCameraPositionCacheSwitch.LIZ.getValue()).booleanValue() && str != null && str.length() != 0) {
            LIZIZ().erase(str);
            if (list != null && !list.isEmpty()) {
                ThreadExtensionKt.LIZIZ(new ALambdaS194S1100000_18(list, (List<C1032070cr4>) str, (String) 18));
            }
        }
    }
}
