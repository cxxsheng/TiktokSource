package com.bytedance.android.shopping.anchorv4.log;

import X.InterfaceC337720D5r;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GULShowManager {
    public static final Lazy<Boolean> LIZJ = LazyKt__LazyJVMKt.lazy((GULShowManager$Companion$isPreloadEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.log.GULShowManager$Companion$isPreloadEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object value;
            Object value2;
            Object hostSettings = Boolean.FALSE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("detail_favorite_card_opt", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("detail_favorite_card_opt", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("detail_favorite_card_opt", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            return (Boolean) hostSettings;
        }
    });
    public static final Lazy<Boolean> LIZLLL = LazyKt__LazyJVMKt.lazy((GULShowManager$Companion$isApiCacheEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.log.GULShowManager$Companion$isApiCacheEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object value;
            Object value2;
            Object hostSettings = Boolean.FALSE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("detail_favorite_api_cache_enable", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("detail_favorite_api_cache_enable", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("detail_favorite_api_cache_enable", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            return (Boolean) hostSettings;
        }
    });
    public static final Lazy<Boolean> LJ = LazyKt__LazyJVMKt.lazy((GULShowManager$Companion$isImagePrefetchEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.log.GULShowManager$Companion$isImagePrefetchEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object value;
            Object value2;
            Object hostSettings = Boolean.FALSE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("detail_favorite_image_prefetch_enable", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("detail_favorite_image_prefetch_enable", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("detail_favorite_image_prefetch_enable", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            return (Boolean) hostSettings;
        }
    });
    public static final Lazy<Integer> LJFF = LazyKt__LazyJVMKt.lazy((GULShowManager$Companion$preloadThreshold$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.anchorv4.log.GULShowManager$Companion$preloadThreshold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object value;
            Object value2;
            Object hostSettings = 3;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_detail_gul_preload_threshold", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("ec_detail_gul_preload_threshold", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_detail_gul_preload_threshold", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            return (Integer) hostSettings;
        }
    });
    public static final Lazy<HashMap<String, Object>> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(314));
    public static final Lazy<HashMap<String, Object>> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(315));
    public final Set<InterfaceC337720D5r> LIZ = new LinkedHashSet();
    public CompositeDisposable LIZIZ;

    public final void LIZ() {
        if (this.LIZIZ == null) {
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            Observable<Long> observableObserveOn = ECObservable.interval(0L, 17L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
            final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 165);
            compositeDisposable.add(observableObserveOn.subscribe(new Consumer(aLambdaS891S0100000_7) { // from class: X.02ZT
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS891S0100000_7, "function");
                    this.a = aLambdaS891S0100000_7;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            }));
            this.LIZIZ = compositeDisposable;
        }
    }
}
