package com.bytedance.minigame.merge.cpapi.impl.handler.media.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateAudioInstanceApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CreateAudioInstanceApiHandler extends AbsCreateAudioInstanceApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((AudioService) getContext().getService(AudioService.class)).createAudioInstance(new AudioService.ResultCallback<Integer>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.CreateAudioInstanceApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultCallback
            public /* bridge */ /* synthetic */ void onSucceed(Integer num) {
                onSucceed(num.intValue());
            }

            public void onSucceed(int i) {
                CreateAudioInstanceApiHandler createAudioInstanceApiHandler = CreateAudioInstanceApiHandler.this;
                AbsCreateAudioInstanceApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateAudioInstanceApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.audioId(Integer.valueOf(i));
                createAudioInstanceApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                CreateAudioInstanceApiHandler.this.callbackInternalError(extraMsg);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAudioInstanceApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
