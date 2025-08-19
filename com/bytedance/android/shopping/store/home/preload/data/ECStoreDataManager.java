package com.bytedance.android.shopping.store.home.preload.data;

import X.C0NRZ;
import X.C599530NWq;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.internal.observers.FutureObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreDataManager {
    public static final Lazy<ECStoreDataManager> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS311S0000000_14.get$arr$(396));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(397));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(398));

    public final ECStoreTabKitAPIDataCacheManager LIZLLL() {
        return (ECStoreTabKitAPIDataCacheManager) this.LIZ.getValue();
    }

    public final ECStoreDataFutureManager LJ() {
        return (ECStoreDataFutureManager) this.LIZIZ.getValue();
    }

    public final void LIZIZ(ECStoreParam storeParam) {
        Triple<ECShopHeadInfoBlock, Long, ShopAPIPreloadConfig> triple;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = LIZLLL();
        String uniqueId = ShopHelper.LIZLLL(storeParam);
        eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (uniqueId.length() != 0 && (triple = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.get(uniqueId)) != null && !ECStoreTabKitAPIDataCacheManager.LIZ(triple.getSecond().longValue(), triple.getThird())) {
            return;
        }
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        ECStoreDataFutureManager eCStoreDataFutureManagerLIZ = C599530NWq.LIZ();
        eCStoreDataFutureManagerLIZ.getClass();
        eCStoreDataFutureManagerLIZ.LIZIZ = storeParam;
        eCStoreDataFutureManagerLIZ.LIZJ = new FutureObserver<>();
        ECShopABSettings.LIZ.getClass();
        if (((Boolean) ECShopABSettings.LJII.getValue()).booleanValue()) {
            FutureObserver<ECShopHeadInfoBlock> futureObserver = eCStoreDataFutureManagerLIZ.LIZJ;
            if (futureObserver != null) {
                eCStoreDataFutureManagerLIZ.LIZ.LIZIZ(storeParam, 0, "/sws/home/info/").subscribeOn(Schedulers.io()).subscribe(futureObserver);
                return;
            }
            return;
        }
        Lazy<ECTaskManager> lazy2 = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(eCStoreDataFutureManagerLIZ, storeParam, 85);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZJ(aLambdaS539S0200000_14);
    }

    public final void LIZJ(ECStoreParam storeParam) {
        Triple<ECStoreHomeTabResponseTabkit, Long, ShopAPIPreloadConfig> triple;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = LIZLLL();
        String uniqueId = ShopHelper.LIZLLL(storeParam);
        eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (uniqueId.length() != 0 && (triple = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.get(uniqueId)) != null && !ECStoreTabKitAPIDataCacheManager.LIZ(triple.getSecond().longValue(), triple.getThird())) {
            return;
        }
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        ECStoreDataFutureManager eCStoreDataFutureManagerLIZ = C599530NWq.LIZ();
        eCStoreDataFutureManagerLIZ.getClass();
        eCStoreDataFutureManagerLIZ.LIZIZ = storeParam;
        eCStoreDataFutureManagerLIZ.LJFF = new FutureObserver<>();
        ECShopABSettings.LIZ.getClass();
        if (((Boolean) ECShopABSettings.LJII.getValue()).booleanValue()) {
            FutureObserver<ECStoreHomeTabResponseTabkit> futureObserver = eCStoreDataFutureManagerLIZ.LJFF;
            if (futureObserver != null) {
                eCStoreDataFutureManagerLIZ.LIZ.LIZ(storeParam, 0, "/shop/bff/tab/").subscribeOn(Schedulers.io()).subscribe(futureObserver);
                return;
            }
            return;
        }
        Lazy<ECTaskManager> lazy2 = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(eCStoreDataFutureManagerLIZ, storeParam, 86);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZJ(aLambdaS539S0200000_14);
    }

    public final void LIZ(String url, ShopAPIPreloadConfig shopPreloadConfig) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(shopPreloadConfig, "shopPreloadConfig");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ECStoreParam storeParam = ShopHelper.LIZ(uri);
        ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = LIZLLL();
        String uniqueId = ShopHelper.LIZLLL(storeParam);
        eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (Intrinsics.areEqual(shopPreloadConfig.getShouldPrefetch(), Boolean.TRUE)) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
                ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST", "store ai prefetch", null, null, 12, null);
            }
            eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZ.LIZIZ(storeParam, 1, "/shop/preload/sws/info/").subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS96S1200000_14(eCStoreTabKitAPIDataCacheManagerLIZLLL, uniqueId, shopPreloadConfig, 10), 49));
            eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZ.LIZ(storeParam, 1, "/shop/preload/home/tab/").subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS96S1200000_14(eCStoreTabKitAPIDataCacheManagerLIZLLL, uniqueId, shopPreloadConfig, 11), 49));
        }
    }

    public final ECShopHeadInfoBlock LJFF(long j, ECStoreParam storeParam) {
        FutureObserver<ECShopHeadInfoBlock> futureObserver;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = LIZLLL();
        String uniqueId = ShopHelper.LIZLLL(storeParam);
        eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Triple<ECShopHeadInfoBlock, Long, ShopAPIPreloadConfig> triple = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.get(uniqueId);
        ECShopHeadInfoBlock eCShopHeadInfoBlock = null;
        if (triple != null) {
            if (!ECStoreTabKitAPIDataCacheManager.LIZ(triple.getSecond().longValue(), triple.getThird())) {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
                    ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST", "preload info success | ai | valid", null, null, 12, null);
                }
                storeParam.setInfoAIPreloadType(AIPreloadType.AI_PRELOAD_SUCCESS);
                ECShopHeadInfoBlock first = triple.getFirst();
                if (first != null) {
                    return first;
                }
            } else {
                ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
                if (eCAppInfoService2.isDebug() || eCAppInfoService2.isLocalTest()) {
                    ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST", "preload info success | ai | invalid", null, null, 12, null);
                }
                storeParam.setInfoAIPreloadType(AIPreloadType.AI_PRELOAD_EXPIRED);
                eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.remove(uniqueId);
            }
        }
        if (LJ().LIZ(storeParam)) {
            ECStoreDataFutureManager eCStoreDataFutureManagerLJ = LJ();
            synchronized (eCStoreDataFutureManagerLJ.LIZLLL) {
                futureObserver = eCStoreDataFutureManagerLJ.LIZJ;
            }
            if (futureObserver != null) {
                try {
                    eCShopHeadInfoBlock = futureObserver.get(j, TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre1.dat.ecs110", "gsaf", "java/lang/Exception", ProfileManager.VERSION);
                }
                return eCShopHeadInfoBlock;
            }
        }
        return null;
    }
}
