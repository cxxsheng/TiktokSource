package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.address.ChooseAddressHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.device.MakePhoneApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info.GetHostInfoSyncApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.info.GetSystemInfoTwinApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.OpenSchemaApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.launchoption.GetLaunchOptionSyncHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.location.OpenLocationHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.HideToastApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowActionSheetApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowToastApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.info.CpapiApiInfoHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes47.dex */
public final class CpapiApiHandlerFetcher implements IApiHandlerFetcher {
    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenLocationHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MakePhoneApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLaunchOptionSyncHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowToastApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HideToastApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowModalApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowActionSheetApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetHostInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSchemaApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSchemaApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseAddressHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.apt.api.cp.fet.cpa", "precla", "java/lang/Throwable", ProfileManager.VERSION);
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
            case -1925380643:
                if (!apiName.equals("chooseAddress")) {
                    return null;
                }
                return new ChooseAddressHandler(iApiRuntime, CpapiApiInfoHolder.ChooseAddressApiInfo);
            case -1920105040:
                if (!apiName.equals("showModal")) {
                    return null;
                }
                return new ShowModalApiHandler(iApiRuntime, CpapiApiInfoHolder.ShowModalApiInfo);
            case -1913642710:
                if (!apiName.equals("showToast")) {
                    return null;
                }
                return new ShowToastApiHandler(iApiRuntime, CpapiApiInfoHolder.ShowToastApiInfo);
            case -1650105360:
                if (!apiName.equals("getLaunchOptionsSync")) {
                    return null;
                }
                return new GetLaunchOptionSyncHandler(iApiRuntime, CpapiApiInfoHolder.GetLaunchOptionsSyncApiInfo);
            case -1641549650:
                if (!apiName.equals("getSystemInfoSync")) {
                    return null;
                }
                return new GetSystemInfoTwinApiHandler(iApiRuntime, CpapiApiInfoHolder.GetSystemInfoSyncApiInfo);
            case -550543988:
                if (!apiName.equals("showActionSheet")) {
                    return null;
                }
                return new ShowActionSheetApiHandler(iApiRuntime, CpapiApiInfoHolder.ShowActionSheetApiInfo);
            case 94388255:
                if (!apiName.equals("openLocation")) {
                    return null;
                }
                return new OpenLocationHandler(iApiRuntime, CpapiApiInfoHolder.OpenLocationApiInfo);
            case 180138151:
                if (!apiName.equals("getHostInfoSync")) {
                    return null;
                }
                return new GetHostInfoSyncApiHandler(iApiRuntime, CpapiApiInfoHolder.GetHostInfoSyncApiInfo);
            case 332589195:
                if (!apiName.equals("openSchema")) {
                    return null;
                }
                return new OpenSchemaApiHandler(iApiRuntime, CpapiApiInfoHolder.OpenSchemaApiInfo);
            case 344806259:
                if (!apiName.equals("getSystemInfo")) {
                    return null;
                }
                return new GetSystemInfoTwinApiHandler(iApiRuntime, CpapiApiInfoHolder.GetSystemInfoApiInfo);
            case 843366917:
                if (!apiName.equals("hideToast")) {
                    return null;
                }
                return new HideToastApiHandler(iApiRuntime, CpapiApiInfoHolder.HideToastApiInfo);
            case 1321118366:
                if (!apiName.equals("makePhoneCall")) {
                    return null;
                }
                return new MakePhoneApiHandler(iApiRuntime, CpapiApiInfoHolder.MakePhoneCallApiInfo);
            case 1862428397:
                if (!apiName.equals("openInnerSchema")) {
                    return null;
                }
                return new OpenSchemaApiHandler(iApiRuntime, CpapiApiInfoHolder.OpenInnerSchemaApiInfo);
            default:
                return null;
        }
    }
}
