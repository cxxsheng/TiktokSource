package com.ss.android.ugc.aweme.experiment;

import X.C1965807gD;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_preview_ad_slide_params")
/* loaded from: classes45.dex */
public final class LivePreviewAdSlideParamsOpt {
    public static final LivePreviewAdSlideParamsOpt LIZ = new LivePreviewAdSlideParamsOpt();

    @Group(isDefault = true, value = "默认配置")
    public static final C1965807gD LIZIZ = new C1965807gD();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(319));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(318));

    public static C1965807gD LIZJ() {
        return (C1965807gD) LIZJ.getValue();
    }

    public static int LIZ() {
        Object objCreateFailure;
        Object obj;
        LiveData factor$default;
        Map map;
        Object obj2 = null;
        try {
            if (TTLiveService.getLiveService() != null) {
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "ad_live_preview_slide_params", (Map) LIZLLL.getValue(), false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null) {
                    obj = map.get("min_velocity");
                } else {
                    obj = null;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                objCreateFailure = Integer.valueOf(((Integer) obj).intValue());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.liv122", "adminvel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        Integer num = (Integer) obj2;
        if (num != null) {
            return num.intValue();
        }
        return LIZJ().LIZIZ();
    }

    public static int LIZIZ() {
        Object objCreateFailure;
        Object obj;
        LiveData factor$default;
        Map map;
        Object obj2 = null;
        try {
            if (TTLiveService.getLiveService() != null) {
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "ad_live_preview_slide_params", (Map) LIZLLL.getValue(), false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null) {
                    obj = map.get("touch_slop");
                } else {
                    obj = null;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                objCreateFailure = Integer.valueOf(((Integer) obj).intValue());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.liv122", "adtoslo1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        Integer num = (Integer) obj2;
        if (num != null) {
            return num.intValue();
        }
        return LIZJ().LJI();
    }
}
