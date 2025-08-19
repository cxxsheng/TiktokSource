package com.bytedance.minigame.merge.cpapi.impl.handler.media.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsDestroyAudioInstanceApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DestroyAudioInstanceApiHandler extends AbsDestroyAudioInstanceApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestroyAudioInstanceApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsDestroyAudioInstanceApiHandler
    public void handleApi(AbsDestroyAudioInstanceApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AudioService audioService = (AudioService) getContext().getService(AudioService.class);
        Integer num = paramParser.audioId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
        audioService.destroyAudioInstance(num.intValue(), new AudioService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.DestroyAudioInstanceApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
            public void onSucceed() {
                DestroyAudioInstanceApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                DestroyAudioInstanceApiHandler.this.callbackInternalError(extraMsg);
            }
        });
    }
}
