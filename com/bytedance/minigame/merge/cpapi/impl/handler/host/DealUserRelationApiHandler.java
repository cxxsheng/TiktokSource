package com.bytedance.minigame.merge.cpapi.impl.handler.host;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsDealUserRelationApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DealUserRelationApiHandler extends AbsDealUserRelationApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealUserRelationApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsDealUserRelationApiHandler
    public void handleApi(AbsDealUserRelationApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((HostRelatedService) getContext().getService(HostRelatedService.class)).dealUserRelation(apiInvokeInfo.getJsonParams().toJson(), paramParser.action, paramParser.userId, new HostRelatedService.DealUserRelationListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.host.DealUserRelationApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.DealUserRelationListener
            public void hostNotSupport() {
                DealUserRelationApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.DealUserRelationListener
            public void onSuccess() {
                DealUserRelationApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.DealUserRelationListener
            public void onInternalError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                DealUserRelationApiHandler.this.callbackInternalError(msg);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.DealUserRelationListener
            public void onDealUserRelationFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int iHashCode = msg.hashCode();
                if (iHashCode != -1422950858) {
                    if (iHashCode != -836030906) {
                        if (iHashCode == -572277541 && msg.equals("resultFail")) {
                            DealUserRelationApiHandler.this.callbackResultFail();
                            return;
                        }
                    } else if (msg.equals("userId")) {
                        DealUserRelationApiHandler.this.callbackInvalidUserId();
                        return;
                    }
                } else if (msg.equals("action")) {
                    DealUserRelationApiHandler.this.callbackInvalidAction();
                    return;
                }
                DealUserRelationApiHandler.this.callbackUnknownError(msg);
            }
        });
    }
}
