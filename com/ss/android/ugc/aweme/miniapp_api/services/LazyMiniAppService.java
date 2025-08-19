package com.ss.android.ugc.aweme.miniapp_api.services;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnProfileCardOpenCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppAnrOpt;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS125S0400000_51;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS147S0101000_51;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS32S1101000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LazyMiniAppService implements IMiniAppService {
    public static final Companion Companion = new Companion();
    public static IInvokeHandler invokeHandler;
    public static volatile LazyMiniAppService sService;
    public final IInvokeHandler invokeHandler$1;
    public final Lazy maxPreloadCount$delegate;
    public final Lazy service$delegate;

    public static final class Companion {
        public final IInvokeHandler getInvokeHandler() {
            return LazyMiniAppService.invokeHandler;
        }

        public final LazyMiniAppService get() {
            LazyMiniAppService lazyMiniAppService = LazyMiniAppService.sService;
            if (lazyMiniAppService != null) {
                return lazyMiniAppService;
            }
            synchronized (LazyMiniAppService.class) {
                LazyMiniAppService lazyMiniAppService2 = LazyMiniAppService.sService;
                if (lazyMiniAppService2 != null) {
                    return lazyMiniAppService2;
                }
                IInvokeHandler invokeHandler = LazyMiniAppService.Companion.getInvokeHandler();
                if (invokeHandler == null) {
                    invokeHandler = new InvokeHandlerDefault();
                }
                LazyMiniAppService.sService = new LazyMiniAppService(invokeHandler);
                LazyMiniAppService lazyMiniAppService3 = LazyMiniAppService.sService;
                Intrinsics.checkNotNull(lazyMiniAppService3);
                return lazyMiniAppService3;
            }
        }

        public final void setInvokeHandler(IInvokeHandler iInvokeHandler) {
            LazyMiniAppService.invokeHandler = iInvokeHandler;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void reportMicroGameLocalCache() {
        getService().reportMicroGameLocalCache();
    }

    private final int getMaxPreloadCount() {
        return ((Number) this.maxPreloadCount$delegate.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void forceRequestMiniAppCloud() {
        this.invokeHandler$1.invoke();
        getService().forceRequestMiniAppCloud();
    }

    public final IMiniAppNewService getService() {
        return (IMiniAppNewService) this.service$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public Class<?> getMiniAppProxyActivityClass() {
        this.invokeHandler$1.invoke();
        Class<?> miniAppProxyActivityClass = getService().getMiniAppProxyActivityClass();
        Intrinsics.checkNotNullExpressionValue(miniAppProxyActivityClass, "getMiniAppProxyActivityClass(...)");
        return miniAppProxyActivityClass;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public IMobClickCombinerIpcService getMobClickCombinerIpcService() {
        this.invokeHandler$1.invoke();
        IMobClickCombinerIpcService mobClickCombinerIpcService = getService().getMobClickCombinerIpcService();
        Intrinsics.checkNotNullExpressionValue(mobClickCombinerIpcService, "getMobClickCombinerIpcService(...)");
        return mobClickCombinerIpcService;
    }

    public final IMiniAppNewService getRealService() {
        IMiniAppNewService iMiniAppNewServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppNewService.class, false);
        if (serviceFromMap != null) {
            iMiniAppNewServiceLJFF = (IMiniAppNewService) serviceFromMap;
        } else {
            iMiniAppNewServiceLJFF = MiniAppServiceDefaultImplWrapper.LJFF();
        }
        Intrinsics.checkNotNullExpressionValue(iMiniAppNewServiceLJFF, "getService(...)");
        return iMiniAppNewServiceLJFF;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public ITTDownloaderIpcService getTTDownloaderIpcService() {
        this.invokeHandler$1.invoke();
        ITTDownloaderIpcService tTDownloaderIpcService = getService().getTTDownloaderIpcService();
        Intrinsics.checkNotNullExpressionValue(tTDownloaderIpcService, "getTTDownloaderIpcService(...)");
        return tTDownloaderIpcService;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void initOnMiniProcessStart() {
        StartUpPendingLog.LIZ.LIZ("initOnMiniProcessStart on proxy");
        this.invokeHandler$1.invoke(1, new ALambdaS935S0100000_51(this, 231));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadMiniApp(String str) {
        preloadMiniApp(str, (Map<String, String>) null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean checkMiniAppEnable(Context context) {
        this.invokeHandler$1.invoke();
        return getService().checkMiniAppEnable(context);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean hasUsedMiniAppWithinNDays(int i) {
        this.invokeHandler$1.invoke();
        return getService().hasUsedMiniAppWithinNDays(i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean hasUsedMiniGameWithinNDays(int i) {
        this.invokeHandler$1.invoke();
        return getService().hasUsedMiniGameWithinNDays(i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void initMiniAppCloud(boolean z) {
        this.invokeHandler$1.invoke();
        getService().initMiniAppCloud(z);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean isMiniGameSchema(String str) {
        this.invokeHandler$1.invoke();
        return getService().isMiniGameSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void notifyFollowAwemeState(int i) {
        this.invokeHandler$1.invoke();
        getService().notifyFollowAwemeState(i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void tryMoveMiniAppActivityToFront(String str) {
        this.invokeHandler$1.invoke();
        getService().tryMoveMiniAppActivityToFront(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void tryMoveMiniGameActivityToFront(String str) {
        this.invokeHandler$1.invoke();
        getService().tryMoveMiniGameActivityToFront(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public BdpStartUpParam buildStartUpParam(String str) {
        this.invokeHandler$1.invoke();
        BdpStartUpParam bdpStartUpParamBuildStartUpParam = getService().buildStartUpParam(str);
        Intrinsics.checkNotNullExpressionValue(bdpStartUpParamBuildStartUpParam, "buildStartUpParam(...)");
        return bdpStartUpParamBuildStartUpParam;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public String getJsSdkVersion(Application application) {
        this.invokeHandler$1.invoke();
        String jsSdkVersion = getService().getJsSdkVersion(application);
        Intrinsics.checkNotNullExpressionValue(jsSdkVersion, "getJsSdkVersion(...)");
        return jsSdkVersion;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean handleMicroAppUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.invokeHandler$1.invoke();
        return getService().handleMicroAppUrl(url);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean handleMiniAppShortSchema(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.invokeHandler$1.invoke();
        return getService().handleMiniAppShortSchema(url);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean handleUrlToMicroApp(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.invokeHandler$1.invoke();
        return getService().handleUrlToMicroApp(url);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void updateMicroRecord(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.invokeHandler$1.invoke();
        getService().updateMicroRecord(schema);
    }

    public LazyMiniAppService(IInvokeHandler invokeHandler2) {
        Intrinsics.checkNotNullParameter(invokeHandler2, "invokeHandler");
        this.invokeHandler$1 = invokeHandler2;
        this.maxPreloadCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(176));
        this.service$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 297));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadMiniApp(ArrayList<String> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            MiniAppAnrOpt.INSTANCE.getClass();
            if (MiniAppAnrOpt.LJ(arrayList)) {
                return;
            }
            HashMap map = new HashMap();
            Iterator<String> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = next;
                String appId = BdpApiUtils.getAppId(str);
                if (appId != null && !map.containsKey(appId)) {
                    map.put(appId, str);
                    if (map.size() >= getMaxPreloadCount()) {
                        break;
                    }
                }
            }
            for (Object obj : map.values()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                this.invokeHandler$1.invoke(2, new ALambdaS175S1100000_51(this, (String) obj, 5));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean checkMiniAppShortcutEnable(Context context, String str) {
        this.invokeHandler$1.invoke();
        return getService().checkMiniAppShortcutEnable(context, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void getShareInfo(String str, ShareInfoCallback shareInfoCallback) {
        this.invokeHandler$1.invoke(4, new ALambdaS131S1200000_51(this, str, shareInfoCallback, 10));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean handleTmaTest(Context context, Uri uri) {
        this.invokeHandler$1.invoke();
        return getService().handleTmaTest(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void initWebViewSuffix(ContextWrapper contextWrapper, String str) {
        this.invokeHandler$1.invoke();
        getService().initWebViewSuffix(contextWrapper, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean isMinAppAvailable(Context context, String str) {
        this.invokeHandler$1.invoke();
        return getService().isMinAppAvailable(context, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void remoteMobV3(String str, JSONObject jSONObject) {
        this.invokeHandler$1.invoke(8, new ALambdaS131S1200000_51(this, str, jSONObject, 13));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadAppProcess(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        MiniAppAnrOpt.INSTANCE.getClass();
        if (MiniAppAnrOpt.LJFF(i, from)) {
            return;
        }
        this.invokeHandler$1.invoke(2, new ALambdaS147S0101000_51(this, i, 3));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadMiniApp(String str, Map<String, String> map) {
        MiniAppAnrOpt.INSTANCE.getClass();
        if (MiniAppAnrOpt.LIZLLL(str)) {
            return;
        }
        this.invokeHandler$1.invoke(2, new ALambdaS131S1200000_51((Map) map, (Map<String, String>) this, (LazyMiniAppService) str, (String) 12));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void reportTeaEventOnMiniAppProcess(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.invokeHandler$1.invoke();
        getService().reportTeaEventOnMiniAppProcess(eventName, params);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void initMiniApp(InitType type, String from) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        MiniAppAnrOpt.INSTANCE.getClass();
        if (MiniAppAnrOpt.LIZIZ(type, from)) {
            return;
        }
        this.invokeHandler$1.invoke(1, new ALambdaS131S1200000_51(this, type, from, 11));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadMiniApp(String str, int i) {
        MiniAppAnrOpt.INSTANCE.getClass();
        if (MiniAppAnrOpt.LIZJ(i, str, null)) {
            return;
        }
        this.invokeHandler$1.invoke(2, new ALambdaS32S1101000_51(this, str, i, 1));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean openMiniApp(Context context, String str, ExtraParams extraParams) {
        this.invokeHandler$1.invoke();
        return openMiniApp(context, str, extraParams, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void cleanMiniAppStorage(Context context, CleanTriggerType type, CleanTriggerLevel level) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        this.invokeHandler$1.invoke();
        getService().cleanMiniAppStorage(context, type, level);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void dispatchStaticCommand(String appId, String eventName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.invokeHandler$1.invoke();
        getService().dispatchStaticCommand(appId, eventName, bundle);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
        this.invokeHandler$1.invoke(16, new ALambdaS125S0400000_51(this, (LazyMiniAppService) socialGameSourceType, (SocialGameSourceType) getSocialGameListCallback, (GetSocialGameListCallback) map, (Map<String, Object>) 7));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public long getMiniAppCleanableStorageSize(Context context, CleanTriggerType type, CleanTriggerLevel level) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        this.invokeHandler$1.invoke();
        return getService().getMiniAppCleanableStorageSize(context, type, level);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void onRequestPermissionsResult(Activity activity, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        this.invokeHandler$1.invoke();
        getService().onRequestPermissionsResult(activity, permissions, grantResults);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams) {
        this.invokeHandler$1.invoke();
        return getService().openMiniApp(context, microAppInfo, extraParams);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void preloadMiniApp(final String str, final int i, final Map<String, String> map) {
        MiniAppAnrOpt.INSTANCE.getClass();
        if (MiniAppAnrOpt.LIZJ(i, str, map)) {
            return;
        }
        this.invokeHandler$1.invoke(2, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.preloadMiniApp.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                String str3 = str2;
                Map map2 = map;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                if (str3 != null && !map2.containsKey("preload_degrade_reason")) {
                    map2.put("preload_degrade_reason", str3);
                }
                this.getService().preloadMiniApp(str, i, map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback) {
        this.invokeHandler$1.invoke();
        getService().showInvitePanel(activity, map, map2, onInvitePanelCallback);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public boolean openMiniApp(Context context, String str, ExtraParams extraParams, BdpAppStatusListener bdpAppStatusListener) {
        return getService().openMiniApp(context, str, extraParams, bdpAppStatusListener);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void openProfileCard(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject) {
        this.invokeHandler$1.invoke();
        getService().logExcitingVideoAd(context, str, j, str2, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService
    public void openAwemeCameraActivity(Activity activity, String fromAppId, HashMap<String, String> commonParams, BdpAwemeService.AwemeCameraRequest request, BdpAwemeService.AwemeCameraCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.invokeHandler$1.invoke();
        getService().openAwemeCameraActivity(activity, fromAppId, commonParams, request, callback);
    }
}
