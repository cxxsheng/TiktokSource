package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsSetVolumeControlStreamApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SetVolumeControlStreamApiHandler extends AbsSetVolumeControlStreamApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetVolumeControlStreamApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsSetVolumeControlStreamApiHandler
    public void handleApi(AbsSetVolumeControlStreamApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        VolumeControlService volumeControlService = (VolumeControlService) getContext().getService(VolumeControlService.class);
        Integer num = paramParser.streamType;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.streamType");
        volumeControlService.setVolumeControlStream(num.intValue(), new VolumeControlService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.SetVolumeControlStreamApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultLessCallback
            public void onSucceed() {
                SetVolumeControlStreamApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultLessCallback
            public void onNativeException(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                SetVolumeControlStreamApiHandler.this.callbackNativeException(throwable);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                VolumeControlService.Companion companion = VolumeControlService.Companion;
                if (i == companion.getCAUSE_TRANSFORM_FAILED()) {
                    SetVolumeControlStreamApiHandler.this.callbackTransformFailed();
                } else if (i == companion.getCAUSE_INTERNAL_ERROR()) {
                    SetVolumeControlStreamApiHandler.this.callbackInternalError(extraMsg);
                } else {
                    SetVolumeControlStreamApiHandler.this.callbackUnknownError("setVolumeControlStream");
                }
            }
        });
    }
}
