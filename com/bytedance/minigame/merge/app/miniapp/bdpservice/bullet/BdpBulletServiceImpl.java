package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import android.app.Activity;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.page.PageConfig;
import com.bytedance.ies.bullet.service.schema.BulletGlobalSchemaConfig;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpBulletServiceImpl implements BdpBulletService {
    public static final Companion Companion = new Companion();
    public final Map<String, List<BulletEventSubscriber>> jsEventSubscribersMap = new LinkedHashMap();

    public static final class Companion {
    }

    private final String getLiveGeckoAccessKey() {
        if (HostAppInfoUtil.getHostInfo().isDebugMode()) {
            return "36723dc3e85a23e701d1697d57de07ed";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService
    public List<BulletEventSubscriber> getJsEventSubscribers(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return this.jsEventSubscribersMap.get(scope);
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService
    public void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        DebugInfo debugInfo = new DebugInfo();
        debugInfo.setShowDebugTagView(true);
        debugInfo.setDebugTagPrefix("mg");
        InitializeConfig initializeConfig = new InitializeConfig(application, "micro_game");
        initializeConfig.setDebuggable(true);
        initializeConfig.setDebugInfo(debugInfo);
        BulletGlobalSchemaConfig bulletGlobalSchemaConfig = new BulletGlobalSchemaConfig("micro_game");
        bulletGlobalSchemaConfig.addInterceptor(new BulletInterceptor("micro_game"));
        initializeConfig.setSchemaConfig(bulletGlobalSchemaConfig);
        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        String appId = hostInfo.getAppId();
        ArrayList arrayList = new ArrayList();
        String versionName = hostInfo.getVersionName();
        String deviceId = hostInfo.getDeviceId("");
        GeckoConfig geckoConfig = new GeckoConfig(getLiveGeckoAccessKey(), "offlineX", new GeckoXDepender(), true, false);
        DownloaderDepend downloaderDepend = new DownloaderDepend();
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
        Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(\"\")");
        initializeConfig.setResourceLoaderConfig(new ResourceLoaderConfig("gecko.zijieapi.com", "CN", arrayList, appId, versionName, deviceId, geckoConfig, new LinkedHashMap(), downloaderDepend, null, null, false));
        initializeConfig.setPageConfig(new PageConfig(MicroGameBulletCardActivity.class));
        initializeConfig.addService(IWebKitService.class, new WebKitService(null, null));
        LynxConfig.Builder builder = new LynxConfig.Builder(application);
        builder.setDebug(true);
        initializeConfig.addService(ILynxKitService.class, new LynxKitService(builder.build(), null));
        XBridge.INSTANCE.registerMethod(XPublishEventMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        BulletSdk.INSTANCE.init(initializeConfig);
        BdpLogger.i("BdpBulletService", "Bullet SDK init success");
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService
    public void onBulletCardActivityDestroy(BdpAppContext appContext, int i) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (i != 2) {
            if ((i == 1 || i == 0) && (currentActivity = appContext.getCurrentActivity()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, i);
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService
    public String open(BdpAppContext appContext, String schema, Map<String, String> map, List<BulletEventSubscriber> list, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open lynx page, schema: ");
        sb.append(schema);
        BdpLogger.i("BdpBulletService", StringBuilderCache.release(sb));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        if (list != null && !list.isEmpty()) {
            this.jsEventSubscribersMap.put(string, list);
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BulletEventSubscriber) it.next()).getEventName());
            }
        }
        Activity currentActivity = appContext.getCurrentActivity();
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = 2;
        if (currentActivity != null) {
            if (i != 0 && i != 1) {
                BdpLogger.e("BdpBulletService", "invalid targetOrientation");
            } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity) != i) {
                iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, i);
            }
        }
        MicroGameBulletCardActivity.Companion.openMicroGameBulletCardActivity(appContext, schema, map, string, arrayList, iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation);
        return string;
    }
}
