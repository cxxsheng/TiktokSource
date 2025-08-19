package com.bytedance.minigame.merge.cpapi.impl.handler.canvas;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.canvas.CanvasServiceCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateCanvasEnvSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateCanvasEnvSyncApiHandler extends AbsCreateCanvasEnvSyncApiHandler {
    public Exception failReason;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CanvasServiceCn) getContext().getService(CanvasServiceCn.class)).createCanvasEnvSync(new CanvasServiceCn.CanvasCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.canvas.CreateCanvasEnvSyncApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
            public void onSuccess() {
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
            public void onFail(Exception exc) {
                CreateCanvasEnvSyncApiHandler.this.failReason = exc;
            }
        });
        Exception exc = this.failReason;
        if (exc == null) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        return buildNativeException(exc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateCanvasEnvSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
