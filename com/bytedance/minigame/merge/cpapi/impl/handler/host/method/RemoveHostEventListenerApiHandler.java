package com.bytedance.minigame.merge.cpapi.impl.handler.host.method;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveHostEventListenerApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RemoveHostEventListenerApiHandler extends AbsRemoveHostEventListenerApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveHostEventListenerApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveHostEventListenerApiHandler
    public void handleApi(AbsRemoveHostEventListenerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) getContext().getService(HostMethodCtxService.class);
            String str = paramParser.eventName;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
            if (!hostMethodCtxService.canMonitorHostEvent(str)) {
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                String str2 = paramParser.eventName;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.eventName");
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "unauthorized event");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, str2, new BdpCpApiInvokeParam(sandboxJsonObject)).build());
                return;
            }
            hostMethodCtxService.removeHostEventListener(paramParser.eventName);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.hos.met.rem18", "hapi", "java/lang/Exception", ProfileManager.VERSION);
            IApiRuntimeBase apiRuntime2 = apiInvokeInfo.getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = getCurrentApiRuntime();
            String str3 = paramParser.eventName;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.eventName");
            SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
            sandboxJsonObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.toString());
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, str3, new BdpCpApiInvokeParam(sandboxJsonObject2)).build());
        }
    }
}
