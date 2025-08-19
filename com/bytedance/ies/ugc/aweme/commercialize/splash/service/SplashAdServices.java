package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import com.bytedance.ies.ugc.aweme.commercialize.splash.HotSpotSplashServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdServicesControlExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.splash.AwesomeSplashShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.local_test.services.ad.info.ISplashAdDebugService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SplashAdServices {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final SplashAdServices LIZ = new SplashAdServices();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(110));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(108));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(109));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(112));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(113));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(105));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(111));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(114));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(105));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(107));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(106));

    public static final ISplashAdDebugService LIZLLL() {
        Object value = LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISplashAdDebugService) value;
    }

    public static final ISplashAdDepend LJ() {
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISplashAdDepend) value;
    }

    public static final ISplashAdEntryService LJFF() {
        Object value = LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISplashAdEntryService) value;
    }

    public static final ISplashAdInnerService LJI() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISplashAdInnerService) value;
    }

    public static final ISplashOptimizeLogHelper LJII() {
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISplashOptimizeLogHelper) value;
    }

    public static final ISplashServiceV2 getSplashServiceV2() {
        ISplashServiceV2 iSplashServiceV2LJJI;
        LIZ.getClass();
        if (LJIIIIZZ()) {
            iSplashServiceV2LJJI = SplashService.LJJI();
        } else {
            iSplashServiceV2LJJI = (ISplashServiceV2) LJIIJ.getValue();
        }
        Intrinsics.checkNotNull(iSplashServiceV2LJJI);
        return iSplashServiceV2LJJI;
    }

    public static final IBiddingTopViewService LIZ() {
        IBiddingTopViewService iBiddingTopViewServiceLJIIIZ;
        LIZ.getClass();
        if (LJIIIIZZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBiddingTopViewService.class, false);
            if (serviceFromMap != null) {
                iBiddingTopViewServiceLJIIIZ = (IBiddingTopViewService) serviceFromMap;
            } else {
                iBiddingTopViewServiceLJIIIZ = BiddingTopViewServiceDefault.LJIIIZ();
            }
        } else {
            iBiddingTopViewServiceLJIIIZ = (IBiddingTopViewService) LJIIJJI.getValue();
        }
        Intrinsics.checkNotNull(iBiddingTopViewServiceLJIIIZ);
        return iBiddingTopViewServiceLJIIIZ;
    }

    public static final HotSpotSplashService LIZIZ() {
        HotSpotSplashService hotSpotSplashServiceImpl;
        LIZ.getClass();
        if (LJIIIIZZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HotSpotSplashService.class, false);
            if (serviceFromMap != null) {
                hotSpotSplashServiceImpl = (HotSpotSplashService) serviceFromMap;
            } else {
                hotSpotSplashServiceImpl = new HotSpotSplashServiceImpl();
            }
        } else {
            hotSpotSplashServiceImpl = (HotSpotSplashService) LJIILIIL.getValue();
        }
        Intrinsics.checkNotNull(hotSpotSplashServiceImpl);
        return hotSpotSplashServiceImpl;
    }

    public static final IAwesomeSplashShowUtilsService LIZJ() {
        IAwesomeSplashShowUtilsService iAwesomeSplashShowUtilsServiceLIZJ;
        LIZ.getClass();
        if (LJIIIIZZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwesomeSplashShowUtilsService.class, false);
            if (serviceFromMap != null) {
                iAwesomeSplashShowUtilsServiceLIZJ = (IAwesomeSplashShowUtilsService) serviceFromMap;
            } else {
                iAwesomeSplashShowUtilsServiceLIZJ = AwesomeSplashShowUtilsServiceImpl.LIZJ();
            }
        } else {
            iAwesomeSplashShowUtilsServiceLIZJ = (IAwesomeSplashShowUtilsService) LJIIL.getValue();
        }
        Intrinsics.checkNotNull(iAwesomeSplashShowUtilsServiceLIZJ);
        return iAwesomeSplashShowUtilsServiceLIZJ;
    }

    public static boolean LJIIIIZZ() {
        if (!LIZIZ) {
            boolean zLJIIL = true;
            LIZIZ = true;
            if (((Boolean) SplashAdServicesControlExperiment.LIZ.getValue()).booleanValue()) {
                zLJIIL = LJFF().LJIIL();
            }
            LIZJ = zLJIIL;
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEntryEnable isInit: ");
            sb.append(LIZJ);
            splashAdLogger.d("SplashAdServices", StringBuilderCache.release(sb));
        }
        return LIZJ;
    }

    public static final ISplashAdService getSplashAdService() {
        ISplashAdService iSplashAdServiceLIZLLL;
        LIZ.getClass();
        if (LJIIIIZZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISplashAdService.class, false);
            if (serviceFromMap != null) {
                iSplashAdServiceLIZLLL = (ISplashAdService) serviceFromMap;
            } else {
                iSplashAdServiceLIZLLL = SplashAdServiceImpl.LIZLLL();
            }
        } else {
            iSplashAdServiceLIZLLL = (ISplashAdService) LJIIIZ.getValue();
        }
        Intrinsics.checkNotNull(iSplashAdServiceLIZLLL);
        return iSplashAdServiceLIZLLL;
    }
}
