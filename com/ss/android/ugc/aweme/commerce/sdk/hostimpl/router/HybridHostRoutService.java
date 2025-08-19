package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router;

import X.C0N31;
import X.C594430NDa;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commerce.service.videodetail.IECVideoDetailService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridHostRoutService implements C0N31 {
    public static final HybridHostRoutService LIZ = new HybridHostRoutService();
    public static final IECHostRouterManager LIZIZ;
    public static final Lazy LIZJ;

    static {
        Object service = ECSdk.INSTANCE.getService(IECHostService.class);
        Intrinsics.checkNotNull(service);
        LIZIZ = ((IECHostService) service).getIECHostRouterManager();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(516));
    }

    @Override // X.C0N31
    public final boolean LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IECRouterService iECRouterService = (IECRouterService) ECSdk.INSTANCE.getService(IECRouterService.class);
        if (iECRouterService == null) {
            return false;
        }
        return iECRouterService.match(uri, false);
    }

    @Override // X.C0N31
    public final boolean LIZJ(Context activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IECRouterService iECRouterService = (IECRouterService) ECSdk.INSTANCE.getService(IECRouterService.class);
        if (iECRouterService == null) {
            return false;
        }
        return iECRouterService.open(activity, uri, false, z);
    }

    @Override // X.C0N31
    public final void openSchemaWithAnimation(Context context, String str, Bundle animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withCallback(new C594430NDa(str, null));
        smartRouteBuildRoute.withBundleAnimation(animation);
        smartRouteBuildRoute.open();
    }

    @Override // X.C0N31
    public final void LIZIZ(Context context, String str, Map<String, Object> map) {
        if (str != null && context != null) {
            String str2 = "0";
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("enable_cover_transition");
                if (queryParameter != null) {
                    str2 = queryParameter;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ro.hyb48", "chisneetra6ani", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                ((IECVideoDetailService) LIZJ.getValue()).LIZIZ(context, str, map);
                return;
            }
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withCallback(new C594430NDa(str, map));
        smartRouteBuildRoute.open();
    }
}
