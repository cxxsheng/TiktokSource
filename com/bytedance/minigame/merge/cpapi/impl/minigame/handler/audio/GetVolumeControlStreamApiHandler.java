package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsGetVolumeControlStreamApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetVolumeControlStreamApiHandler extends AbsGetVolumeControlStreamApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((VolumeControlService) getContext().getService(VolumeControlService.class)).getVolumeControlStream(new VolumeControlService.ResultCallback<Integer>() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.GetVolumeControlStreamApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultCallback
            public void onNativeException(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                GetVolumeControlStreamApiHandler.this.callbackNativeException(throwable);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultCallback
            public /* bridge */ /* synthetic */ void onSucceed(Integer num) {
                onSucceed(num.intValue());
            }

            public void onSucceed(int i) {
                GetVolumeControlStreamApiHandler getVolumeControlStreamApiHandler = GetVolumeControlStreamApiHandler.this;
                AbsGetVolumeControlStreamApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetVolumeControlStreamApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.streamType(Integer.valueOf(i));
                getVolumeControlStreamApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                VolumeControlService.Companion companion = VolumeControlService.Companion;
                if (i == companion.getCAUSE_NULL_STREAM_TYPE()) {
                    GetVolumeControlStreamApiHandler.this.callbackNullStreamType();
                } else if (i == companion.getCAUSE_INTERNAL_ERROR()) {
                    GetVolumeControlStreamApiHandler.this.callbackInternalError(extraMsg);
                } else {
                    GetVolumeControlStreamApiHandler.this.callbackUnknownError("getVolumeControlStream");
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetVolumeControlStreamApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
