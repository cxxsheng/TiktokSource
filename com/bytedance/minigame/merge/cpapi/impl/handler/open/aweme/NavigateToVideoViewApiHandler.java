package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsNavigateToVideoViewApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class NavigateToVideoViewApiHandler extends AbsNavigateToVideoViewApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigateToVideoViewApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsNavigateToVideoViewApiHandler
    public void handleApi(AbsNavigateToVideoViewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((HostRelatedService) getContext().getService(HostRelatedService.class)).navigateToVideoView(paramParser.gid, new HostRelatedService.AwemeVideoViewCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.NavigateToVideoViewApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
            public void hostNotSupport() {
                NavigateToVideoViewApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
            public void onSuccess() {
                NavigateToVideoViewApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
            public void onFailure(String msg, int i) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errCode", i);
                    switch (i) {
                        case 1006:
                            NavigateToVideoViewApiHandler.this.callbackUnavailableNetwork(new SandboxJsonObject(jSONObject));
                            break;
                        case 1007:
                            NavigateToVideoViewApiHandler.this.callbackActivityIsNull(new SandboxJsonObject(jSONObject));
                            break;
                        case 1008:
                            NavigateToVideoViewApiHandler.this.callbackInvalidGId(new SandboxJsonObject(jSONObject));
                            break;
                        default:
                            NavigateToVideoViewApiHandler.this.callbackFailure(msg);
                            break;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.im.ha.ope1.aw.NavigateToVideoViewApiHandler$handleApi$1", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                    NavigateToVideoViewApiHandler.this.callbackNativeException(th);
                }
            }
        });
    }
}
