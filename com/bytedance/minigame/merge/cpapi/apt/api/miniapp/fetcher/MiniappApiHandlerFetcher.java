package com.bytedance.minigame.merge.cpapi.apt.api.miniapp.fetcher;

import X.C1793900wfp;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.info.MiniappApiInfoHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.InsertWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.RemoveWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.UpdateWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes47.dex */
public final class MiniappApiHandlerFetcher implements IApiHandlerFetcher {
    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793900wfp.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveWebViewApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.apt.api.m.fet.min109", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public AbsApiHandler fetchApiHandler(IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        apiName.getClass();
        switch (apiName.hashCode()) {
            case -1321203688:
                if (!apiName.equals("removeVideoPlayer")) {
                    return null;
                }
                return new RemoveVideoPlayerApiHandler(iApiRuntime, MiniappApiInfoHolder.RemoveVideoPlayerApiInfo);
            case -885048637:
                if (!apiName.equals("insertVideoPlayer")) {
                    return null;
                }
                return new InsertVideoPlayerApiHandler(iApiRuntime, MiniappApiInfoHolder.InsertVideoPlayerApiInfo);
            case -190555469:
                if (!apiName.equals("updateVideoPlayer")) {
                    return null;
                }
                return new UpdateVideoPlayerApiHandler(iApiRuntime, MiniappApiInfoHolder.UpdateVideoPlayerApiInfo);
            case 717095000:
                if (!apiName.equals("operateVideoContext")) {
                    return null;
                }
                return new C1793900wfp(iApiRuntime, MiniappApiInfoHolder.OperateVideoContextApiInfo);
            case 960671466:
                if (!apiName.equals("removeHTMLWebView")) {
                    return null;
                }
                return new RemoveWebViewApiHandler(iApiRuntime, MiniappApiInfoHolder.RemoveHTMLWebViewApiInfo);
            case 1396826517:
                if (!apiName.equals("insertHTMLWebView")) {
                    return null;
                }
                return new InsertWebViewApiHandler(iApiRuntime, MiniappApiInfoHolder.InsertHTMLWebViewApiInfo);
            case 2091319685:
                if (!apiName.equals("updateHTMLWebView")) {
                    return null;
                }
                return new UpdateWebViewApiHandler(iApiRuntime, MiniappApiInfoHolder.UpdateHTMLWebViewApiInfo);
            default:
                return null;
        }
    }
}
