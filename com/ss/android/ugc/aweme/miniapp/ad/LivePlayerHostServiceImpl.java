package com.ss.android.ugc.aweme.miniapp.ad;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LivePlayerHostServiceImpl extends DefaultPlayerBaseHostService {
    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerALogger alog() {
        return new ILivePlayerALogger() { // from class: com.ss.android.ugc.aweme.miniapp.ad.LivePlayerHostServiceImpl.alog.1
            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void d(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                CrashlyticsWrapper.log(3, tag, str);
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void e(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                CrashlyticsWrapper.log(6, tag, str);
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void i(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                CrashlyticsWrapper.log(4, tag, str);
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void w(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                CrashlyticsWrapper.log(5, tag, str);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerNetwork livePlayerNetwork() {
        return new ILivePlayerNetwork() { // from class: com.ss.android.ugc.aweme.miniapp.ad.LivePlayerHostServiceImpl.livePlayerNetwork.1
            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final String apiHost() {
                return "aweme.snssdk.com";
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final ILivePlayerApi createLivePlayerAPI() {
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(ILivePlayerApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                return (ILivePlayerApi) objCreate;
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final <T> T createAPIByClass(Class<T> cls) {
                Intrinsics.checkNotNullParameter(cls, "cls");
                return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(cls);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isLocalTest() {
        return Intrinsics.areEqual(channel(), "local_test");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int appId() {
        String appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
        return Integer.parseInt(appId);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appLogServerDeviceID() {
        String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
        return deviceId;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String channel() {
        String channel = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        return channel;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Context context() {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String currentUserId() {
        String string;
        Bundle userInfo = HostProcessBridge.getUserInfo("");
        if (userInfo != null) {
            string = userInfo.getString("userId");
        } else {
            string = null;
        }
        return String.valueOf(string);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int updateVersionCode() {
        String updateVersionCode = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getUpdateVersionCode(...)");
        return Integer.parseInt(updateVersionCode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final LivePlayerHostFlavor hostFlavor() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = LivePlayerHostFlavor.DOU_YIN;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = LivePlayerHostFlavor.DEFAULT;
        }
        return (LivePlayerHostFlavor) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void slardarLog(String tag, JSONObject info) {
        IMonitorDepend monitorDepend;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false);
        if (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin != null && (monitorDepend = iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin.getMonitorDepend()) != null) {
            monitorDepend.monitorCommonLog(tag, info);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void teaLog(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        HostProcessBridge.logEvent(eventName, new JSONObject(params));
    }
}
