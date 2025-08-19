package com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service;

import X.C01O7;
import X.C01O8;
import X.C04CE;
import X.InterfaceC1038403v1;
import Y.AConsumerS89S0100000_1;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.coin.settings.flicker.CoinFlickerOptimizeSettings;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrowdIncentiveService {
    public static volatile CoinPendantConf LIZ;
    public static volatile long LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LIZIZ = true;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(916));

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy_crowd_incentive_repo_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static boolean LIZJ() {
        long j = LIZ().getLong("key_crowd_incentive_exit", 0L);
        if (j <= 0 || j == Long.MAX_VALUE || System.currentTimeMillis() - j < 259200000) {
            return false;
        }
        return true;
    }

    public static void LJI() {
        InterfaceC1038403v1 interfaceC1038403v1;
        InterfaceC1038403v1 interfaceC1038403v12;
        if (!LIZIZ) {
            LIZIZ = true;
            CoinPendantConf coinPendantConf = LIZ;
            if (coinPendantConf != null) {
                C04CE c04ce = C04CE.LIZIZ;
                Object objFindOwnerByPriority = c04ce.findOwnerByPriority(9990000);
                if (objFindOwnerByPriority != null && (objFindOwnerByPriority instanceof InterfaceC1038403v1) && (interfaceC1038403v12 = (InterfaceC1038403v1) objFindOwnerByPriority) != null) {
                    interfaceC1038403v12.LIZIZ(coinPendantConf);
                }
                Object objFindOwnerByPriority2 = c04ce.findOwnerByPriority(9970000);
                if (objFindOwnerByPriority2 != null && (objFindOwnerByPriority2 instanceof InterfaceC1038403v1) && (interfaceC1038403v1 = (InterfaceC1038403v1) objFindOwnerByPriority2) != null) {
                    interfaceC1038403v1.LIZIZ(coinPendantConf);
                }
            }
        }
    }

    public static void LJII() {
        InterfaceC1038403v1 interfaceC1038403v1;
        InterfaceC1038403v1 interfaceC1038403v12;
        if (LIZ != null) {
            LIZ().storeString("crowd_incentive_conf", "");
            LIZ = null;
            LIZIZ = true;
            C04CE c04ce = C04CE.LIZIZ;
            Object objFindOwnerByPriority = c04ce.findOwnerByPriority(9990000);
            if (objFindOwnerByPriority != null && (objFindOwnerByPriority instanceof InterfaceC1038403v1) && (interfaceC1038403v12 = (InterfaceC1038403v1) objFindOwnerByPriority) != null) {
                interfaceC1038403v12.LIZJ();
            }
            Object objFindOwnerByPriority2 = c04ce.findOwnerByPriority(9970000);
            if (objFindOwnerByPriority2 != null && (objFindOwnerByPriority2 instanceof InterfaceC1038403v1) && (interfaceC1038403v1 = (InterfaceC1038403v1) objFindOwnerByPriority2) != null) {
                interfaceC1038403v1.LIZJ();
            }
        }
    }

    public static boolean LIZIZ() {
        CoinPendantConf coinPendantConf;
        String guideType;
        if (((Number) CoinFlickerOptimizeSettings.LIZ.getValue()).intValue() == 1 && !LJFF && (coinPendantConf = LIZ) != null && (guideType = coinPendantConf.getGuideType()) != null) {
            int iHashCode = guideType.hashCode();
            if (iHashCode != -1479274141) {
                if (iHashCode != 254318849) {
                    if (iHashCode != 794010780 || !guideType.equals("crowd_incentive_watch_withdraw_video")) {
                        return false;
                    }
                } else if (!guideType.equals("crowd_incentive_sign_in")) {
                    return false;
                }
            } else if (!guideType.equals("crowd_incentive_lottery")) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LIZLLL(String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        CoinGlobalManager.LIZ().hideFromCrowIncentive();
        CoinRemoteServer.ICoinApi iCoinApi = CoinRemoteServer.LIZ;
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer$crowdTaskExit$tag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        CoinRemoteServer.ICoinApi iCoinApi2 = CoinRemoteServer.LIZ;
        Intrinsics.checkNotNull(str);
        Observable<C01O8> observableObserveOn = iCoinApi2.crowdTaskExit(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS89S0100000_1(new ALambdaS52S1000000_1(enterType, 19), 33), new AConsumerS89S0100000_1(new ALambdaS52S1000000_1(enterType, 20), 33));
        Task.callInBackground(new Callable() { // from class: X.03us
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1037403ur.LIZJ(null);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        CoinRemoteServer.ICoinApi iCoinApi = CoinRemoteServer.LIZ;
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer$crowdToRed$tag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        CoinRemoteServer.ICoinApi iCoinApi2 = CoinRemoteServer.LIZ;
        Intrinsics.checkNotNull(str);
        Observable<C01O7> observableObserveOn = iCoinApi2.crowdToRedCoin(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS89S0100000_1(new ALambdaS52S1000000_1(enterType, 21), 33), new AConsumerS89S0100000_1(new ALambdaS52S1000000_1(enterType, 22), 33));
    }

    public static boolean LJFF(CoinPendantConf coinPendantConf, long j) {
        String guideType;
        if (LJFF || coinPendantConf == null || (guideType = coinPendantConf.getGuideType()) == null) {
            return false;
        }
        int iHashCode = guideType.hashCode();
        if (iHashCode != -1479274141) {
            if (iHashCode != 254318849) {
                if (iHashCode != 794010780 || !guideType.equals("crowd_incentive_watch_withdraw_video")) {
                    return false;
                }
            } else if (!guideType.equals("crowd_incentive_sign_in")) {
                return false;
            }
        } else if (!guideType.equals("crowd_incentive_lottery")) {
            return false;
        }
        LIZJ = j;
        LIZLLL = true;
        return true;
    }
}
