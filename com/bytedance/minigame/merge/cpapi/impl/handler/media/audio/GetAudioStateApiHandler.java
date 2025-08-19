package com.bytedance.minigame.merge.cpapi.impl.handler.media.audio;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BdpAudioState;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetAudioStateApiHandler;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetAudioStateApiHandler extends AbsGetAudioStateApiHandler {
    public final String TAG;

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAudioStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "GetAudioStateApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetAudioStateApiHandler
    public ApiCallbackData handleApi(AbsGetAudioStateApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AudioService audioService = (AudioService) getContext().getService(AudioService.class);
        Integer num = paramParser.audioId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
        BdpAudioState audioState = audioService.getAudioState(num.intValue());
        if (audioState != null && audioState.getDuration() >= 0) {
            AppBrandLogger.d(this.TAG, "audioState.currentTime ", Long.valueOf(audioState.getCurrentTime()));
            String src = audioState.getSrc();
            PathService pathService = (PathService) getContext().getService(PathService.class);
            if (src == null) {
                str = "";
            } else {
                str = src;
            }
            String schemePath = pathService.toSchemePath(str);
            AppBrandLogger.d(this.TAG, "schemaUrl ", schemePath, " ", src);
            AbsGetAudioStateApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetAudioStateApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.src(schemePath);
            callbackParamBuilderCreate.startTime(Long.valueOf(audioState.getStartTime()));
            callbackParamBuilderCreate.paused(Boolean.valueOf(audioState.getPaused()));
            callbackParamBuilderCreate.currentTime(Long.valueOf(audioState.getCurrentTime()));
            callbackParamBuilderCreate.duration(Long.valueOf(audioState.getDuration()));
            callbackParamBuilderCreate.obeyMuteSwitch(Boolean.valueOf(audioState.getObeyMuteSwitch()));
            callbackParamBuilderCreate.buffered(Integer.valueOf(audioState.getBuffered()));
            callbackParamBuilderCreate.loop(Boolean.valueOf(audioState.getLoop()));
            callbackParamBuilderCreate.autoplay(Boolean.valueOf(audioState.getAutoPlay()));
            callbackParamBuilderCreate.volume(Double.valueOf(audioState.getVolume()));
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        return buildInternalError("Failed to get audio state info.");
    }
}
