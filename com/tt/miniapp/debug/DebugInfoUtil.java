package com.tt.miniapp.debug;

import X.C0IX7;
import X.C0IZW;
import X.C483300Iqb;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DebugInfoUtil {
    public static final DebugInfoUtil INSTANCE = new DebugInfoUtil();
    public static Map<String, String> sInfoMap;

    private final String convertInfoMapToStr(final Map<String, String> map) {
        return CollectionsKt___CollectionsKt.joinToString$default(map.keySet(), "\n", null, null, 0, null, new Function1<String, CharSequence>() { // from class: com.tt.miniapp.debug.DebugInfoUtil.convertInfoMapToStr.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it);
                sb.append(": ");
                sb.append(map.get(it));
                return StringBuilderCache.release(sb);
            }
        }, 30, null);
    }

    private final Map<String, String> generateStaticDebugInfo(BdpAppContext bdpAppContext) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(bdpAppContext.getAppInfo().getAppId());
            Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceI…ntext.appInfo.getAppId())");
            linkedHashMap.put("deviceId", deviceId);
            String appId = BdpAppInfoUtil.getInstance().getAppId();
            Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
            linkedHashMap.put("aid", appId);
            String channel = BdpAppInfoUtil.getInstance().getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "getInstance().channel");
            linkedHashMap.put("channel", channel);
            String osVersion = BdpAppInfoUtil.getInstance().getOsVersion();
            Intrinsics.checkNotNullExpressionValue(osVersion, "getInstance().osVersion");
            linkedHashMap.put("osVersion", osVersion);
            String versionCode = BdpAppInfoUtil.getInstance().getVersionCode();
            Intrinsics.checkNotNullExpressionValue(versionCode, "getInstance().versionCode");
            linkedHashMap.put("hostVersionCode", versionCode);
            if (DebugUtil.debug()) {
                linkedHashMap.put("iHostVersion", "16.0.2.1");
                linkedHashMap.put("littleAppVersion", "16.0.2.1");
                linkedHashMap.put("adVersion", "7.2.0");
                linkedHashMap.put("i18NVersion", "4.1.1");
            }
            if (ChannelUtil.isLocalTest()) {
                MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
                if (metaInfo instanceof MiniAppMetaInfo) {
                    linkedHashMap.put("buildTag", ((MiniAppMetaInfo) metaInfo).LJIIIIZZ());
                    return linkedHashMap;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.deb14", "gesta3dei", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DebugInfoUtil", th);
            DebugUtil.outputError("DebugInfoUtil", th);
        }
        return linkedHashMap;
    }

    private final boolean useTTNet(Context context, IAppInfo iAppInfo) {
        try {
            BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(context, iAppInfo.getAppId());
            Intrinsics.checkNotNullExpressionValue(tTRequestType, "service.getTTRequestType…text, appInfo.getAppId())");
            if (tTRequestType == BdpRequestType.HOST) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.deb14", "usettnet1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DebugInfoUtil", "get request type error:", th);
            return false;
        }
    }

    public final String generateDebugInfo(BdpAppContext appContext, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (sInfoMap == null) {
            sInfoMap = generateStaticDebugInfo(appContext);
        }
        Map<String, String> map = sInfoMap;
        Intrinsics.checkNotNull(map);
        HashMap map2 = new HashMap(map);
        fillDynamicDebugInfo(map2, appContext, i);
        return convertInfoMapToStr(map2);
    }

    private final void fillDynamicDebugInfo(Map<String, String> map, BdpAppContext bdpAppContext, int i) {
        TMARuntime tMARuntime;
        String str;
        AppbrandSinglePage page;
        String appId = bdpAppContext.getAppInfo().getAppId();
        String str2 = "";
        if (appId == null) {
            appId = "";
        }
        map.put("appId", appId);
        new C0IZW();
        map.putAll(new HashMap<>());
        map.put("baseBundleVersion", ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundleVerString());
        BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null) {
            for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : baseBundle.getBizVersionList()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(unisusBaseBundleBizPair.type);
                sb.append("BundleVersion");
                map.put(StringBuilderCache.release(sb), unisusBaseBundleBizPair.versionStr);
            }
        }
        map.put("tn", String.valueOf(useTTNet(bdpAppContext.getApplicationContext(), bdpAppContext.getAppInfo())));
        map.put("newUserDir", String.valueOf(((PathService) bdpAppContext.getService(PathService.class)).getUserDirStrategy()));
        if (!bdpAppContext.getAppInfo().isInteractGame()) {
            String startMode = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getStartMode();
            Intrinsics.checkNotNullExpressionValue(startMode, "appContext.getService(La…er::class.java).startMode");
            map.put("startMode", startMode);
        }
        for (Map.Entry<String, PluginFileDao> entry : PluginSources.getAllCachedPluginFileDao().entrySet()) {
            map.put(entry.getKey(), entry.getValue().metaInfo.getVersion());
        }
        WebViewManager.IRender render = ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).getRender(i);
        BaseRenderView renderView = null;
        if (render != null && (page = render.getPage()) != null) {
            renderView = page.getRenderView();
            String pagePath = page.getPagePath();
            if (pagePath != null) {
                str2 = pagePath;
            }
        }
        map.put("renderPath", str2);
        if (renderView instanceof NativeNestWebView) {
            NativeNestWebView nativeNestWebView = (NativeNestWebView) renderView;
            map.put("isTTWebView", String.valueOf(nativeNestWebView.getWebView().isTTWebView()));
            if (nativeNestWebView.getWebView().isTTWebView()) {
                str = "TTWebView";
            } else {
                str = "SysWebView";
            }
            map.put("renderType", str);
            map.put("isRenderInBrowser", String.valueOf(nativeNestWebView.getWebView().isRenderInBrowserEnabled()));
            map.put("isNativeVideoView", String.valueOf(!nativeNestWebView.getWebView().isUseWebVideo()));
            map.put("isNativeLivePlayer", String.valueOf(!nativeNestWebView.getWebView().isUseWebLivePlayer()));
        } else {
            map.put("renderType", "webview");
        }
        map.put("traceBdpPool", String.valueOf(BdpTrace.ENABLE));
        map.put("traceWebView", String.valueOf(((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).isJsEnableTrace()));
        map.put("ttWebViewVersion", C483300Iqb.b.getLoadSoVersionCode());
        MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.dependIndustrySdk) {
            map.put("industrySdkVersion", MiniAppIndustrySdkManager.getCurIndustrySdkDao().version);
        }
        JsRuntime jsRuntime = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getJsRuntime();
        if ((jsRuntime instanceof TMARuntime) && (tMARuntime = (TMARuntime) jsRuntime) != null) {
            Map<String, C0IX7> uniqueIdFirstReadXPluginFileInfo = tMARuntime.getUniqueIdFirstReadXPluginFileInfo();
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, C0IX7> entry2 : uniqueIdFirstReadXPluginFileInfo.entrySet()) {
                if (sb2.length() > 0) {
                    sb2.append(";");
                }
                PackageInfo packageInfo = entry2.getValue().LIZ;
                sb2.append('[');
                sb2.append(packageInfo.id);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(packageInfo.type);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(packageInfo.version);
                sb2.append("]");
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "xPluginInfoString.toString()");
            map.put("xPluginList", string);
        }
    }
}
