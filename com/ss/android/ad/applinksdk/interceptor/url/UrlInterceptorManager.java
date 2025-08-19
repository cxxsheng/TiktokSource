package com.ss.android.ad.applinksdk.interceptor.url;

import X.C12W5;
import X.C12WB;
import X.C19807512Va;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UrlInterceptorManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(314));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(313));

    public static AppLinkResult LIZ(C19807512Va nativeModel, Context context, List list) {
        Intrinsics.checkNotNullParameter(nativeModel, "nativeModel");
        try {
            Lazy lazy = LIZIZ;
            ((List) lazy.getValue()).clear();
            ((List) lazy.getValue()).addAll((List) LIZ.getValue());
            if (list != null) {
                ((List) lazy.getValue()).addAll(((List) lazy.getValue()).size() - 1, list);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.int2.url4.UrlInterceptorManager", "int", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new C12WB((List) LIZIZ.getValue(), new C12W5(context, nativeModel), 0).LIZ();
    }
}
