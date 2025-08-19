package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.info.InteractGameApiInfoHolder;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.CheckSessionApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserTotalInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.LoginApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.AdTrackUrlsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.SendAdLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.adcommerce.SendLogV3ApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateCloudSocketTaskSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.OperateCloudSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host.AddHostEventListenerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host.CallHostMethodApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host.CallHostMethodSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.info.GetAppbrandSettingsSyncApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes43.dex */
public final class InteractGameApiHandlerFetcher implements IApiHandlerFetcher {
    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LoginApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckSessionApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserTotalInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallContainerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateCloudSocketTaskSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateCloudSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudUploadFileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudDownloadFileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateInnerGatewayRequestApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendLogV3ApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendAdLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AdTrackUrlsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAppbrandSettingsSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddHostEventListenerApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.apt.api.int4.fet.int98", "precla", "java/lang/Throwable", ProfileManager.VERSION);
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
            case -1978676430:
                if (!apiName.equals("cloudUploadFile")) {
                    return null;
                }
                return new CloudUploadFileApiHandler(iApiRuntime, InteractGameApiInfoHolder.CloudUploadFileApiInfo);
            case -1251560920:
                if (!apiName.equals("getUserProfile")) {
                    return null;
                }
                return new GetUserProfileApiHandler(iApiRuntime, InteractGameApiInfoHolder.GetUserProfileApiInfo);
            case -801459998:
                if (!apiName.equals("callHostMethodSync")) {
                    return null;
                }
                return new CallHostMethodSyncApiHandler(iApiRuntime, InteractGameApiInfoHolder.CallHostMethodSyncApiInfo);
            case -262852276:
                if (!apiName.equals("createCloudSocketTaskSync")) {
                    return null;
                }
                return new CreateCloudSocketTaskSyncApiHandler(iApiRuntime, InteractGameApiInfoHolder.CreateCloudSocketTaskSyncApiInfo);
            case -238006873:
                if (!apiName.equals("callHostMethod")) {
                    return null;
                }
                return new CallHostMethodApiHandler(iApiRuntime, InteractGameApiInfoHolder.CallHostMethodApiInfo);
            case -1491591:
                if (!apiName.equals("sendAdLog")) {
                    return null;
                }
                return new SendAdLogApiHandler(iApiRuntime, InteractGameApiInfoHolder.SendAdLogApiInfo);
            case 9019961:
                if (!apiName.equals("sendLogV3")) {
                    return null;
                }
                return new SendLogV3ApiHandler(iApiRuntime, InteractGameApiInfoHolder.SendLogV3ApiInfo);
            case 46741753:
                if (!apiName.equals("cloudDownloadFile")) {
                    return null;
                }
                return new CloudDownloadFileApiHandler(iApiRuntime, InteractGameApiInfoHolder.CloudDownloadFileApiInfo);
            case 103149417:
                if (!apiName.equals("login")) {
                    return null;
                }
                return new LoginApiHandler(iApiRuntime, InteractGameApiInfoHolder.LoginApiInfo);
            case 268596945:
                if (!apiName.equals("getUserTotalInfo")) {
                    return null;
                }
                return new GetUserTotalInfoApiHandler(iApiRuntime, InteractGameApiInfoHolder.GetUserTotalInfoApiInfo);
            case 638061061:
                if (!apiName.equals("addHostEventListener")) {
                    return null;
                }
                return new AddHostEventListenerApiHandler(iApiRuntime, InteractGameApiInfoHolder.AddHostEventListenerApiInfo);
            case 775088389:
                if (!apiName.equals("createInnerGatewayRequest")) {
                    return null;
                }
                return new CreateInnerGatewayRequestApiHandler(iApiRuntime, InteractGameApiInfoHolder.CreateInnerGatewayRequestApiInfo);
            case 783988474:
                if (!apiName.equals("getAppbrandSettingsSync")) {
                    return null;
                }
                return new GetAppbrandSettingsSyncApiHandler(iApiRuntime, InteractGameApiInfoHolder.GetAppbrandSettingsSyncApiInfo);
            case 896469385:
                if (!apiName.equals("operateCloudSocketTask")) {
                    return null;
                }
                return new OperateCloudSocketTaskApiHandler(iApiRuntime, InteractGameApiInfoHolder.OperateCloudSocketTaskApiInfo);
            case 1701166019:
                if (!apiName.equals("callContainer")) {
                    return null;
                }
                return new CallContainerApiHandler(iApiRuntime, InteractGameApiInfoHolder.CallContainerApiInfo);
            case 1811096719:
                if (!apiName.equals("getUserInfo")) {
                    return null;
                }
                return new GetUserInfoApiHandler(iApiRuntime, InteractGameApiInfoHolder.GetUserInfoApiInfo);
            case 1924332654:
                if (!apiName.equals("checkSession")) {
                    return null;
                }
                return new CheckSessionApiHandler(iApiRuntime, InteractGameApiInfoHolder.CheckSessionApiInfo);
            case 2051718124:
                if (!apiName.equals("adTrackUrls")) {
                    return null;
                }
                return new AdTrackUrlsApiHandler(iApiRuntime, InteractGameApiInfoHolder.AdTrackUrlsApiInfo);
            default:
                return null;
        }
    }
}
