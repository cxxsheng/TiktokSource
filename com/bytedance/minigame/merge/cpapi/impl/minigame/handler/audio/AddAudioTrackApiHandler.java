package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio;

import X.C1783090wOO;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.AddAudioTrackStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsAddAudioTrackApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class AddAudioTrackApiHandler extends AbsAddAudioTrackApiHandler {
    public final String TAG;

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddAudioTrackApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "AddAudioTrackApiHandler";
    }

    public final void callbackFail(String str, ApiInvokeInfo apiInvokeInfo) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        AddAudioTrackStateChangeApiInvokeParamBuilder addAudioTrackStateChangeApiInvokeParamBuilderCreate = AddAudioTrackStateChangeApiInvokeParamBuilder.create();
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.state("fail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addAudioTrackStateChange:fail ");
        sb.append(str);
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.errMsg(StringBuilderCache.release(sb));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = addAudioTrackStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …\n                .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "addAudioTrackStateChange", bdpCpApiInvokeParamBuild).build());
    }

    public final void callbackProgress(int i, ApiInvokeInfo apiInvokeInfo) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        AddAudioTrackStateChangeApiInvokeParamBuilder addAudioTrackStateChangeApiInvokeParamBuilderCreate = AddAudioTrackStateChangeApiInvokeParamBuilder.create();
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.state("progressUpdate");
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.errMsg("addAudioTrackStateChange:ok");
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.progress(Integer.valueOf(i));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = addAudioTrackStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …\n                .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "addAudioTrackStateChange", bdpCpApiInvokeParamBuild).build());
    }

    public final void callbackSuccess(String str, ApiInvokeInfo apiInvokeInfo) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        AddAudioTrackStateChangeApiInvokeParamBuilder addAudioTrackStateChangeApiInvokeParamBuilderCreate = AddAudioTrackStateChangeApiInvokeParamBuilder.create();
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.state("success");
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.errMsg("addAudioTrackStateChange:ok");
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.videoPath(((PathService) getContext().getService(PathService.class)).toSchemePath(str));
        addAudioTrackStateChangeApiInvokeParamBuilderCreate.videoDuration(Integer.valueOf(C1783090wOO.LIZIZ(str)));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = addAudioTrackStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …\n                .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "addAudioTrackStateChange", bdpCpApiInvokeParamBuild).build());
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsAddAudioTrackApiHandler
    public void handleApi(AbsAddAudioTrackApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.videoPath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.videoPath");
        if (str.length() == 0) {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "videoPath"));
            return;
        }
        if (paramParser.audioParams.length() <= 0) {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "audioParams"));
            return;
        }
        AudioService audioService = (AudioService) getContext().getService(AudioService.class);
        String str2 = paramParser.videoPath;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.videoPath");
        JSONArray jSONArray = paramParser.audioParams;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.audioParams");
        audioService.addAudioTrack(str2, jSONArray, new AudioService.MediaEditListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.audio.AddAudioTrackApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.MediaEditListener
            public void onProgress(int i) {
                AddAudioTrackApiHandler.this.callbackProgress(i, apiInvokeInfo);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.MediaEditListener
            public void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                AddAudioTrackApiHandler.this.callbackFail(msg, apiInvokeInfo);
                AddAudioTrackApiHandler addAudioTrackApiHandler = AddAudioTrackApiHandler.this;
                addAudioTrackApiHandler.callbackData(ApiCallbackData.Builder.Companion.createFail(addAudioTrackApiHandler.getApiName(), msg, 21100, 1, "F").build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService.MediaEditListener
            public void onSuccess(String outputPath, long j) {
                Intrinsics.checkNotNullParameter(outputPath, "outputPath");
                AddAudioTrackApiHandler.this.callbackSuccess(outputPath, apiInvokeInfo);
                AddAudioTrackApiHandler.this.callbackOk();
            }
        });
    }
}
