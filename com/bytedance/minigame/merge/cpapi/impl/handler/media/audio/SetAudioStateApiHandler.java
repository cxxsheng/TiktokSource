package com.bytedance.minigame.merge.cpapi.impl.handler.media.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetAudioStateApiHandler;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class SetAudioStateApiHandler extends AbsSetAudioStateApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetAudioStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetAudioStateApiHandler
    public ApiCallbackData handleApi(AbsSetAudioStateApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws InterruptedException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = buildUnknownError(getApiName(), new IllegalStateException("No result callback called."));
        ((AudioService) getContext().getService(AudioService.class)).setAudioState(apiInvokeInfo.getJsonParams().toString(), new AudioService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.SetAudioStateApiHandler.handleApi.1
            /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
            public void onSucceed() {
                objectRef.element = AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                countDownLatch.countDown();
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                objectRef.element = this.buildInternalError(extraMsg);
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        return (ApiCallbackData) objectRef.element;
    }
}
