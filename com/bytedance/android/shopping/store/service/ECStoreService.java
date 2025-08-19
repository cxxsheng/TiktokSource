package com.bytedance.android.shopping.store.service;

import X.AbstractC603120NeN;
import X.C0NRZ;
import X.C318980CVp;
import X.C337620D5h;
import X.C598980NUn;
import X.C603360Nel;
import X.C680502eO;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ec.store.api.IShopEventListener;
import com.bytedance.android.ec.store.api.ITabKitEventListener;
import com.bytedance.android.ec.store.preload.DomainPreloadConfig;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase;
import com.bytedance.android.shopping.store.home.event.ECIsvComponentLoadEvent;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager;
import com.bytedance.android.shopping.store.home.preload.net.ECStoreNetPreloadManager;
import com.bytedance.android.shopping.store.hybrid.download.ISVDownloadManager;
import com.bytedance.android.shopping.store.lifecycle.ResPreloadConfig;
import com.bytedance.android.shopping.store.lifecycle.ShopEventListenCenter;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreFragment;
import com.bytedance.android.shopping.store.search.router.ECShopSearchRouter;
import com.bytedance.android.shopping.store.shopfeed.router.ECShopFeedRouter;
import com.bytedance.android.shopping.store.tabkit.container.TabKitActivity;
import com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity;
import com.bytedance.android.shopping.store.tabkit.events.TabKitEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECStoreService implements IECStoreService {
    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final Fragment createStoreShellFragment(String str, int i, String str2, Object handler, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return null;
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final String getFollowXTabSettings() {
        return ECSettingKeys.getEC_FOLLOW_GROUP_LYNX_URL();
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final Fragment getXTabFollowStoreFragment() {
        return new FollowStoreFragment();
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final Map<String, Object> getBizComponentFetchers() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_isv", new DynamicComponentFetcher() { // from class: X.1Ga2
            @Override // com.lynx.tasm.component.DynamicComponentFetcher
            public final void loadDynamicComponent(final String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
                String str2 = ISVDownloadManager.LIZ;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (str != null && loadedHandler != null) {
                    final Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                    if (applicationContext == null) {
                        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ISVDownloadManager"), "loadDynamicComponent failed as app context is null", null, 2, null);
                        return;
                    }
                    Uri uri = Uri.parse(str);
                    final String queryParameter = uri.getQueryParameter("version");
                    if (queryParameter == null) {
                        queryParameter = ProfileManager.VERSION;
                    }
                    final ECIsvComponentLoadEvent eCIsvComponentLoadEvent = new ECIsvComponentLoadEvent();
                    String string = uri.buildUpon().clearQuery().build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    final String element = ISVDownloadManager.LIZJ(string, queryParameter);
                    ISVDownloadManager.LIZIZ(applicationContext);
                    File file = new File(ISVDownloadManager.LIZIZ, "ec_isv");
                    String queryParameter2 = uri.getQueryParameter("log_isv_extra");
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    eCIsvComponentLoadEvent.setLogIsvExtra(queryParameter2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(element);
                    sb.append(".js");
                    final File file2 = new File(file, StringBuilderCache.release(sb));
                    eCIsvComponentLoadEvent.setCdnUrl(string);
                    if (!ISVDownloadManager.LIZLLL(applicationContext, element, file2, queryParameter)) {
                        loadedHandler.onComponentLoaded(FilesKt__FileReadWriteKt.readBytes(file2), null);
                        C615010NxY c615010NxY = ISVDownloadManager.LIZJ;
                        if (c615010NxY != null) {
                            Intrinsics.checkNotNullParameter(element, "element");
                            c615010NxY.LJI.remove(element);
                            c615010NxY.LJI.add(element);
                            c615010NxY.LIZLLL = true;
                        }
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadDynamicComponent hit local file, url: ");
                        sb2.append(str);
                        sb2.append(", timeCost: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        eCLoggerTag.i(StringBuilderCache.release(sb2));
                        eCIsvComponentLoadEvent.setExpired(Boolean.FALSE);
                        eCIsvComponentLoadEvent.setHitVersion(ISVDownloadManager.LIZ);
                        eCIsvComponentLoadEvent.setTimeCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        eCIsvComponentLoadEvent.post(null, null);
                        return;
                    }
                    eCIsvComponentLoadEvent.setExpired(Boolean.TRUE);
                    eCIsvComponentLoadEvent.setHitVersion(ISVDownloadManager.LIZ);
                    ISVDownloadManager.LIZ(applicationContext, file2, string, new Function1<DownloadInfo, Unit>() { // from class: com.bytedance.android.shopping.store.hybrid.download.ISVDownloadManager$loadDynamicComponent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DownloadInfo downloadInfo) throws JSONException {
                            String str3 = ISVDownloadManager.LIZ;
                            ISVDownloadManager.LJFF(applicationContext, element, queryParameter);
                            loadedHandler.onComponentLoaded(FilesKt__FileReadWriteKt.readBytes(file2), null);
                            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ISVDownloadManager");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadDynamicComponent cache expired, download success, url: ");
                            sb3.append(str);
                            sb3.append(", timeCost: ");
                            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            eCLoggerTag2.i(StringBuilderCache.release(sb3));
                            eCIsvComponentLoadEvent.setTimeCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            eCIsvComponentLoadEvent.post(null, null);
                            return Unit.INSTANCE;
                        }
                    }, new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.store.hybrid.download.ISVDownloadManager$loadDynamicComponent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            String message;
                            Throwable th2 = th;
                            loadedHandler.onComponentLoaded(null, th2);
                            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ISVDownloadManager");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadDynamicComponent download failed, url: ");
                            sb3.append(str);
                            sb3.append(", e: ");
                            if (th2 != null) {
                                message = th2.getMessage();
                            } else {
                                message = null;
                            }
                            sb3.append(message);
                            sb3.append(", timeCost: ");
                            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            eCLoggerTag2.i(StringBuilderCache.release(sb3));
                            eCIsvComponentLoadEvent.setTimeCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            eCIsvComponentLoadEvent.post(null, null);
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ISVDownloadManager");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadDynamicComponent failed, url: ");
                sb3.append(str);
                sb3.append(", handler: ");
                sb3.append(loadedHandler);
                ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb3), null, 2, null);
            }
        }));
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final List<Class<? extends Activity>> getLivePlayActivityClass() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{TabKitActivity.class, TabKitCompactActivity.class});
    }

    public ECStoreService() {
        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0NWk
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "goods/store";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:152:0x0388  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0392  */
            @Override // com.bytedance.android.ec.base.router.IECRouter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean open(android.content.Context r14, android.net.Uri r15, boolean r16) {
                /*
                    Method dump skipped, instructions count: 1002
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C599470NWk.open(android.content.Context, android.net.Uri, boolean):boolean");
            }
        });
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0Nem
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "brand_mall";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
            @Override // com.bytedance.android.ec.base.router.IECRouter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean open(android.content.Context r20, android.net.Uri r21, boolean r22) {
                /*
                    Method dump skipped, instructions count: 353
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C603370Nem.open(android.content.Context, android.net.Uri, boolean):boolean");
            }
        });
        eCRouterManager.addRouter(new C603360Nel());
        eCRouterManager.addRouter(new ECShopSearchRouter());
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0NX2
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "ec_shop/goods/list";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean open(Context context, Uri uri, boolean z) {
                C0NXP.LIZ(context, uri, z);
                return true;
            }
        });
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0NX1
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "goods/store/classification";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean open(Context context, Uri uri, boolean z) {
                C0NXP.LIZ(context, uri, z);
                return true;
            }
        });
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0NX3
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "ec_store/goods/list";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean open(Context context, Uri uri, boolean z) {
                C0NXP.LIZ(context, uri, z);
                return true;
            }
        });
        eCRouterManager.addRouter(new ECShopFeedRouter());
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void onStoreEntranceShow() {
        Object shopSetting;
        ECStoreNetPreloadManager value = ECStoreNetPreloadManager.LIZIZ.getValue();
        value.getClass();
        if (System.currentTimeMillis() - value.LIZ > 90000) {
            value.LIZ = System.currentTimeMillis();
            Lazy lazy = ECStoreSettings.LIZ;
            Unit unit = null;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_domain_preload_config", ExperimentEntityUtiilKt.setting("ec_shop_domain_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky()));
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_domain_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3dom2pre5con7", "java/lang/Throwable", ProfileManager.VERSION);
                shopSetting = null;
            }
            JsonElement jsonElement = (JsonElement) shopSetting;
            if (jsonElement != null) {
                try {
                    List<String> shopCoreHost = ((DomainPreloadConfig) GsonHelper.get().fromJson(jsonElement, DomainPreloadConfig.class)).getShopCoreHost();
                    if (shopCoreHost != null) {
                        Iterator<T> it = shopCoreHost.iterator();
                        while (it.hasNext()) {
                            C680502eO.LIZ((String) it.next());
                        }
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.hom.pre1.ne.ecs97", "predom", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final ITabKitEventListener getTabKitEventListener(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return TabKitEventCenter.LIZ(id);
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void unregisterShopFragmentListener(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ShopEventListenCenter shopEventListenCenter = ShopEventListenCenter.LIZ;
        if (!StringsKt__StringsKt.isBlank(id)) {
            ShopEventListenCenter.LIZ().remove(id);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void unregisterTabKitEventListener(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Lazy lazy = TabKitEventCenter.LIZ;
        if (!StringsKt__StringsKt.isBlank(id)) {
            ((ConcurrentHashMap) TabKitEventCenter.LIZ.getValue()).remove(id);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void preloadResource(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = Uri.parse(url).getQueryParameter("entrance_location");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.se.ecs33", "preres2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str != null && str.length() != 0) {
            try {
                Object objFromJson = GsonHelper.get().fromJson(ECStoreSettings.LIZJ(), (Class<Object>) ResPreloadConfig.class);
                Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
                ALambdaS190S1100000_14 aLambdaS190S1100000_14 = new ALambdaS190S1100000_14((ResPreloadConfig) objFromJson, str, 32);
                eCTaskManagerLIZ.getClass();
                ECTaskManager.LIZIZ(aLambdaS190S1100000_14);
                Result.m1866constructorimpl((ResPreloadConfig) objFromJson);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.se.ecs33", "preres2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    @Override // com.bytedance.android.ec.store.api.IECStoreService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldRefreshShopCache(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.service.ECStoreService.shouldRefreshShopCache(java.lang.String):boolean");
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void notifyFollowStoreVideoMiss(String str, String str2) {
        EventBusWrapper.post(new C318980CVp(str, str2));
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void preFetchShopAPI(String str, ShopAPIPreloadConfig shopAPIPreloadConfig) {
        Intrinsics.checkNotNullParameter(shopAPIPreloadConfig, "shopAPIPreloadConfig");
        if (C337620D5h.LIZJ(str)) {
            Lazy<ECStoreDataManager> lazy = ECStoreDataManager.LIZJ;
            ECStoreDataManager eCStoreDataManagerLIZ = C598980NUn.LIZ();
            Intrinsics.checkNotNull(str);
            eCStoreDataManagerLIZ.LIZ(str, shopAPIPreloadConfig);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void registerShopFragmentListener(String id, IShopEventListener listener) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ShopEventListenCenter shopEventListenCenter = ShopEventListenCenter.LIZ;
        if (!StringsKt__StringsKt.isBlank(id)) {
            if (ShopEventListenCenter.LIZ().containsKey(id)) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopEventCenter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register listener error! duplicate id: ");
                sb.append(id);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                return;
            }
            ShopEventListenCenter.LIZ().put(id, listener);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void registerTabKitEventListener(String id, ITabKitEventListener listener) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = TabKitEventCenter.LIZ;
        if (!StringsKt__StringsKt.isBlank(id)) {
            Lazy lazy2 = TabKitEventCenter.LIZ;
            if (((ConcurrentHashMap) lazy2.getValue()).containsKey(id)) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("TabKitEventCenter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register listener error! duplicate id: ");
                sb.append(id);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                return;
            }
            ((ConcurrentHashMap) lazy2.getValue()).put(id, listener);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IECStoreService
    public final void addBrandMallFractionListener(Function2<? super String, ? super WindowManager, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1) {
        ECStoreTabKitFragmentBase.p = new WeakReference<>(function2);
        ECStoreTabKitFragmentBase.q = new WeakReference<>(function1);
        new WeakReference(function22);
        AbstractC603120NeN.k = new WeakReference<>(function1);
        AbstractC603120NeN.j = new WeakReference<>(function2);
    }
}
