package com.bytedance.minigame.merge.cpapi.impl.handler.media.recorder;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnRecorderStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateRecorderApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class OperateRecorderApiHandler extends AbsOperateRecorderApiHandler {
    public final String TAG;

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateRecorderApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "OperateRecorderApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateRecorderApiHandler
    public void handleApi(AbsOperateRecorderApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RecorderService recorderService = (RecorderService) getContext().getService(RecorderService.class);
        recorderService.registerRecorderCallback(new RecorderService.Callback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.recorder.OperateRecorderApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService.Callback
            public void onFrameRecorded(byte[] bArr, boolean z) {
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = OperateRecorderApiHandler.this.getCurrentApiRuntime();
                OnRecorderStateChangeApiInvokeParamBuilder onRecorderStateChangeApiInvokeParamBuilderCreate = OnRecorderStateChangeApiInvokeParamBuilder.create();
                onRecorderStateChangeApiInvokeParamBuilderCreate.state("frameRecorded");
                onRecorderStateChangeApiInvokeParamBuilderCreate.frameBuffer(Base64.encodeToString(bArr, 0));
                onRecorderStateChangeApiInvokeParamBuilderCreate.isLastFrame(Boolean.valueOf(z));
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onRecorderStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(\"frameRec…rame(isLastFrame).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onRecorderStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService.Callback
            public void onRecorderStateChange(String state, String args) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(args, "args");
                AppBrandLogger.d(OperateRecorderApiHandler.this.getTAG(), "onRecorderStateChange state = ", state, " , args = ", args);
                OperateRecorderApiHandler.this.setState(apiInvokeInfo, state, args);
            }
        });
        try {
            if (Intrinsics.areEqual("start", paramParser.operationType)) {
                recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_START(), paramParser.duration, paramParser.sampleRate, paramParser.encodeBitRate, paramParser.numberOfChannels, paramParser.format, paramParser.frameSize);
            } else {
                String str = paramParser.operationType;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                if (StringsKt__StringsJVMKt.endsWith$default(str, "pause", false, 2, null)) {
                    recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_PAUSE(), new Object[0]);
                } else {
                    String str2 = paramParser.operationType;
                    Intrinsics.checkNotNullExpressionValue(str2, "paramParser.operationType");
                    if (StringsKt__StringsJVMKt.endsWith$default(str2, "resume", false, 2, null)) {
                        recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_RESUME(), new Object[0]);
                    } else {
                        String str3 = paramParser.operationType;
                        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.operationType");
                        if (StringsKt__StringsJVMKt.endsWith$default(str3, "stop", false, 2, null)) {
                            recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_STOP(), new Object[0]);
                        } else {
                            callbackUnknownCommand();
                            return;
                        }
                    }
                }
            }
            callbackOk();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.med.rec1.ope133", "hapi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            callbackNativeException(e);
        }
    }

    public final void setState(ApiInvokeInfo apiInvokeInfo, String str, String str2) {
        String strRelease;
        OnRecorderStateChangeApiInvokeParamBuilder onRecorderStateChangeApiInvokeParamBuilderCreate = OnRecorderStateChangeApiInvokeParamBuilder.create();
        onRecorderStateChangeApiInvokeParamBuilderCreate.state(str);
        if (Intrinsics.areEqual(str, "stop")) {
            onRecorderStateChangeApiInvokeParamBuilderCreate.tempFilePath(((PathService) getContext().getService(PathService.class)).toSchemePath(str2));
        } else if (Intrinsics.areEqual(str, "error")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getApiName());
            sb.append(":fail");
            if (TextUtils.isEmpty(str2)) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            onRecorderStateChangeApiInvokeParamBuilderCreate.errMsg(StringBuilderCache.release(sb));
        }
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onRecorderStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "paramBuilder.build()");
        AppBrandLogger.d(this.TAG, "setState ", bdpCpApiInvokeParamBuild);
        apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(getCurrentApiRuntime(), "onRecorderStateChange", bdpCpApiInvokeParamBuild).build());
    }
}
