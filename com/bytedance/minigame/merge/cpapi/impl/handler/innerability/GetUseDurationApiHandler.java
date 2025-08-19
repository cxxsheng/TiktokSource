package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedServiceCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetUseDurationApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class GetUseDurationApiHandler extends AbsGetUseDurationApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        long useDuration = ((HostRelatedServiceCn) getContext().getService(HostRelatedServiceCn.class)).getUseDuration();
        if (useDuration != -1) {
            try {
                AbsGetUseDurationApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetUseDurationApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.duration(Long.valueOf(useDuration));
                callbackOk(callbackParamBuilderCreate.build());
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.inn3.get109", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                callbackInternalError(e.toString());
                return;
            }
        }
        callbackFeatureNotSupport();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUseDurationApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
