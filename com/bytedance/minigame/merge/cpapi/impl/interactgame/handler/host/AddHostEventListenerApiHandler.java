package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsAddHostEventListenerApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AddHostEventListenerApiHandler extends AbsAddHostEventListenerApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddHostEventListenerApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsAddHostEventListenerApiHandler
    public void handleApi(AbsAddHostEventListenerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) getContext().getService(HostMethodCtxService.class);
            if (!Intrinsics.areEqual("dynamicPlugin", paramParser._from) && !Intrinsics.areEqual("tmar", paramParser._from)) {
                String str = paramParser.eventName;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                if (!hostMethodCtxService.canMonitorHostEvent(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Other call unauthorized: ");
                    sb.append(paramParser._pluginName);
                    sb.append(", event: ");
                    sb.append(paramParser.eventName);
                    BdpLogger.e("AddHostEventListenerApiHandler", StringBuilderCache.release(sb));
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
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Other call: ");
                    sb2.append(paramParser._pluginName);
                    sb2.append(", event: ");
                    sb2.append(paramParser.eventName);
                    BdpLogger.d("AddHostEventListenerApiHandler", StringBuilderCache.release(sb2));
                }
            } else if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Call from ");
                sb3.append(paramParser._from);
                sb3.append(": ");
                sb3.append(paramParser._pluginName);
                sb3.append(", event: ");
                sb3.append(paramParser.eventName);
                BdpLogger.d("AddHostEventListenerApiHandler", StringBuilderCache.release(sb3));
            }
            String str3 = paramParser.eventName;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.eventName");
            if (str3.length() == 0) {
                IApiRuntimeBase apiRuntime2 = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime2 = getCurrentApiRuntime();
                String str4 = paramParser.eventName;
                Intrinsics.checkNotNullExpressionValue(str4, "paramParser.eventName");
                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                sandboxJsonObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "empty event");
                apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, str4, new BdpCpApiInvokeParam(sandboxJsonObject2)).build());
                return;
            }
            String str5 = paramParser.eventName;
            Intrinsics.checkNotNullExpressionValue(str5, "paramParser.eventName");
            IHostEventCallback hostEventCallback = hostMethodCtxService.getHostEventCallback(str5);
            if (hostEventCallback == null) {
                hostEventCallback = new IHostEventCallback(this, paramParser, paramParser.eventName) { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host.AddHostEventListenerApiHandler.handleApi.1
                    public final /* synthetic */ AbsAddHostEventListenerApiHandler.ParamParser $paramParser;
                    public final /* synthetic */ AddHostEventListenerApiHandler this$0;

                    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
                    public void onEventCallback(JSONObject jSONObject) {
                        IApiRuntimeBase apiRuntime3 = this.$apiInvokeInfo.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime3 = this.this$0.getCurrentApiRuntime();
                        String str6 = this.$paramParser.eventName;
                        Intrinsics.checkNotNullExpressionValue(str6, "paramParser.eventName");
                        apiRuntime3.handleApiInvoke(companion3.create(currentApiRuntime3, str6, new BdpCpApiInvokeParam(new SandboxJsonObject(jSONObject))).build());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(eventName);
                        Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                    }
                };
            }
            hostMethodCtxService.addHostEventListener(hostEventCallback);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.hos.add27", "hapi", "java/lang/Exception", ProfileManager.VERSION);
            IApiRuntimeBase apiRuntime3 = apiInvokeInfo.getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime3 = getCurrentApiRuntime();
            String str6 = paramParser.eventName;
            Intrinsics.checkNotNullExpressionValue(str6, "paramParser.eventName");
            SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
            sandboxJsonObject3.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.toString());
            apiRuntime3.handleApiInvoke(companion3.create(currentApiRuntime3, str6, new BdpCpApiInvokeParam(sandboxJsonObject3)).build());
        }
    }
}
