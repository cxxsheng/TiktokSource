package com.bytedance.minigame.merge.cpapi.impl.handler.media.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateAudioApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OperateAudioApiHandler extends AbsOperateAudioApiHandler implements AudioService.ResultLessCallback {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
    public void onSucceed() {
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateAudioApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.ResultLessCallback
    public void onFailed(int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        AudioService.Companion companion = AudioService.Companion;
        if (i == companion.getAUDIO_INIT_FAIL_CODE()) {
            callbackFail(extraMsg, 10401, 2, "F");
            return;
        }
        if (i == companion.getAUDIO_CREATE_FAIL_CODE()) {
            callbackFail(extraMsg, 10401, 2, "F");
            return;
        }
        if (i == companion.getAPP_IN_BACKGROUND_CODE()) {
            callbackAppInBackground();
            return;
        }
        if (i == companion.getAUDIO_INTERNAL_ERROR_CODE()) {
            callbackInternalError(extraMsg);
            return;
        }
        if (i == companion.getAUDIO_STATE_ERROR_CODE()) {
            callbackFail(extraMsg, 10401, 3, "F");
            return;
        }
        if (i == companion.getAUDIO_PAUSE_ERROR_CODE()) {
            callbackFail(extraMsg, 10401, 4, "F");
            return;
        }
        if (i == companion.getCAUSE_INTERNAL_ERROR()) {
            callbackInternalError(extraMsg);
        } else if (i == companion.getCAUSE_UNKNOWN_COMMAND()) {
            callbackUnknownCommand();
        } else {
            callbackUnknownError("operateAudio");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateAudioApiHandler
    public void handleApi(AbsOperateAudioApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AudioService audioService = (AudioService) getContext().getService(AudioService.class);
        String str = paramParser.operationType;
        switch (str.hashCode()) {
            case 3443508:
                if (str.equals("play")) {
                    Integer num = paramParser.audioId;
                    Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                    audioService.operateAudio(num.intValue(), AudioService.Companion.getCOMMAND_PLAY(), this, new Object[0]);
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    Integer num2 = paramParser.audioId;
                    Intrinsics.checkNotNullExpressionValue(num2, "paramParser.audioId");
                    audioService.operateAudio(num2.intValue(), AudioService.Companion.getCOMMAND_SEEK(), this, paramParser.currentTime);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    Integer num3 = paramParser.audioId;
                    Intrinsics.checkNotNullExpressionValue(num3, "paramParser.audioId");
                    audioService.operateAudio(num3.intValue(), AudioService.Companion.getCOMMAND_STOP(), this, new Object[0]);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    Integer num4 = paramParser.audioId;
                    Intrinsics.checkNotNullExpressionValue(num4, "paramParser.audioId");
                    audioService.operateAudio(num4.intValue(), AudioService.Companion.getCOMMAND_PAUSE(), this, new Object[0]);
                    return;
                }
                break;
        }
        callbackUnknownCommand();
    }
}
