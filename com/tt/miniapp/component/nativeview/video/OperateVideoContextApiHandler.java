package com.tt.miniapp.component.nativeview.video;

import O.O;
import X.AbstractC1793880wfn;
import X.C1793890wfo;
import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OperateVideoContextApiHandler extends AbstractC1793880wfn {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateVideoContextApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793880wfn
    public void handleApi(final C1793890wfo paramParser, ApiInvokeInfo apiInvokeInfo) {
        int iIntValue;
        View componentView;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("video_OperateVideoContextApiHandler", apiInvokeInfo.getJsonParams().toString());
        NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.VIDEO)) {
            ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = ((NativeComponentService) getContext().getService(NativeComponentService.class)).getComponentViewV1(TTVideoPrerender.INSTANCE.getNewVideoId(paramParser.LIZIZ));
            if (componentViewV1.isSuccess() && componentViewV1.getData() != null) {
                componentView = componentViewV1.getData();
            } else {
                String errMsg = componentViewV1.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                callbackInternalError(errMsg);
                return;
            }
        } else {
            String str = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.videoId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str);
            if (numMapToViewId != null) {
                iIntValue = numMapToViewId.intValue();
            } else {
                iIntValue = -1;
            }
            componentView = ((NativeComponentService) getContext().getService(NativeComponentService.class)).getComponentView(iIntValue);
        }
        if (componentView instanceof NativeVideoView) {
            final NativeVideoView nativeVideoView = (NativeVideoView) componentView;
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.video.OperateVideoContextApiHandler.handleApi.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // java.lang.Runnable
                public final void run() {
                    float fIntValue;
                    int iLongValue;
                    try {
                        BdpLogger.i("video_OperateVideoContextApiHandler", paramParser.LIZJ);
                        String str2 = paramParser.LIZJ;
                        switch (str2.hashCode()) {
                            case -802181223:
                                if (str2.equals("exitFullScreen")) {
                                    nativeVideoView.exitFullScreen(VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_OPERATE_CONTEXT);
                                    this.callbackOk();
                                    break;
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler = this;
                                String strGenerateIllegalParamExtraInfo = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler.callbackInternalError(strGenerateIllegalParamExtraInfo);
                                break;
                            case 3443508:
                                if (str2.equals("play")) {
                                    if (!nativeVideoView.getVideoController().isPatchAdLoadingOrPlaying()) {
                                        nativeVideoView.startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_OPERATE_CONTEXT);
                                    } else {
                                        this.callbackInternalError("ad is loading or playing");
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler2 = this;
                                String strGenerateIllegalParamExtraInfo2 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler2.callbackInternalError(strGenerateIllegalParamExtraInfo2);
                                break;
                            case 3526264:
                                if (str2.equals("seek")) {
                                    Object obj = paramParser.LJFF;
                                    if (obj instanceof Double) {
                                        iLongValue = (int) ((Number) obj).doubleValue();
                                    } else if (obj instanceof Integer) {
                                        Intrinsics.checkNotNullExpressionValue(obj, "{\n                      …                        }");
                                        iLongValue = ((Number) obj).intValue();
                                    } else {
                                        if (obj instanceof Long) {
                                            iLongValue = (int) ((Number) obj).longValue();
                                        }
                                        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                                        String apiName = this.getApiName();
                                        String strGenerateIllegalParamExtraInfo3 = ApiCallResultHelper.generateIllegalParamExtraInfo("data");
                                        Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo3, "generateIllegalParamExtr…                        )");
                                        companion.createFail(apiName, strGenerateIllegalParamExtraInfo3, 21204, 4, "D").build();
                                        break;
                                    }
                                    if (iLongValue > -999) {
                                        if (!nativeVideoView.getVideoController().isPatchAdLoadingOrPlaying()) {
                                            nativeVideoView.seek(iLongValue * 1000, null, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT);
                                            this.callbackOk();
                                            break;
                                        } else {
                                            this.callbackInternalError("ad is loading or playing");
                                            break;
                                        }
                                    }
                                    ApiCallbackData.Builder.Companion companion2 = ApiCallbackData.Builder.Companion;
                                    String apiName2 = this.getApiName();
                                    String strGenerateIllegalParamExtraInfo32 = ApiCallResultHelper.generateIllegalParamExtraInfo("data");
                                    Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo32, "generateIllegalParamExtr…                        )");
                                    companion2.createFail(apiName2, strGenerateIllegalParamExtraInfo32, 21204, 4, "D").build();
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler22 = this;
                                String strGenerateIllegalParamExtraInfo22 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler22.callbackInternalError(strGenerateIllegalParamExtraInfo22);
                                break;
                            case 3540994:
                                if (str2.equals("stop")) {
                                    if (!nativeVideoView.getVideoController().isPatchAdLoadingOrPlaying()) {
                                        nativeVideoView.stopVideo(VideoEvents.OnVideoLogicEvent.Action.STOP_BY_OPERATE_CONTEXT);
                                        this.callbackOk();
                                        break;
                                    } else {
                                        this.callbackInternalError("ad is loading or playing");
                                        break;
                                    }
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler222 = this;
                                String strGenerateIllegalParamExtraInfo222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler222.callbackInternalError(strGenerateIllegalParamExtraInfo222);
                                break;
                            case 106440182:
                                if (str2.equals("pause")) {
                                    if (!nativeVideoView.getVideoController().isPatchAdLoadingOrPlaying()) {
                                        nativeVideoView.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_OPERATE_CONTEXT);
                                        this.callbackOk();
                                        break;
                                    } else {
                                        this.callbackInternalError("ad is loading or playing");
                                        break;
                                    }
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler2222 = this;
                                String strGenerateIllegalParamExtraInfo2222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler2222.callbackInternalError(strGenerateIllegalParamExtraInfo2222);
                                break;
                            case 458133450:
                                if (str2.equals("requestFullScreen")) {
                                    if (!((MediaService) this.getContext().getService(MediaService.class)).isGlobalFullScreen() || ((MediaService) this.getContext().getService(MediaService.class)).isKeepFullScreenWhenRemoveVideo()) {
                                        Object obj2 = paramParser.LJFF;
                                        int iOptInt = -1;
                                        if (obj2 != null) {
                                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                                            iOptInt = ((JSONObject) obj2).optInt("zIndex", -1);
                                        }
                                        Integer numValueOf = paramParser.LIZLLL;
                                        if (numValueOf == null) {
                                            numValueOf = Integer.valueOf(nativeVideoView.getVideoModel().direction);
                                        }
                                        int iIntValue2 = numValueOf.intValue();
                                        Boolean bool = paramParser.LJ;
                                        if (bool == null) {
                                            bool = Boolean.FALSE;
                                        }
                                        nativeVideoView.requestFullScreen(iOptInt, iIntValue2, bool.booleanValue(), VideoEvents.OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_OPERATE_CONTEXT);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler22222 = this;
                                String strGenerateIllegalParamExtraInfo22222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22222, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler22222.callbackInternalError(strGenerateIllegalParamExtraInfo22222);
                                break;
                            case 1355420059:
                                if (str2.equals("playbackRate")) {
                                    Object obj3 = paramParser.LJFF;
                                    if (obj3 instanceof Float) {
                                        fIntValue = ((Number) obj3).floatValue();
                                    } else if (obj3 instanceof Double) {
                                        fIntValue = (float) ((Number) obj3).doubleValue();
                                    } else if (obj3 instanceof Integer) {
                                        fIntValue = ((Number) obj3).intValue();
                                    } else {
                                        fIntValue = 1.0f;
                                    }
                                    if (VideoPlaybackRateInfo.INSTANCE.isValid(nativeVideoView.getVideoModel().videoId, fIntValue)) {
                                        nativeVideoView.getVideoController().changePlaybackSpeed(fIntValue, false, false);
                                    } else {
                                        OperateVideoContextApiHandler operateVideoContextApiHandler3 = this;
                                        operateVideoContextApiHandler3.callbackData(ApiCallbackData.Builder.Companion.createFail(operateVideoContextApiHandler3.getApiName(), "params invalid", 20000, 99, "D").build());
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                OperateVideoContextApiHandler operateVideoContextApiHandler222222 = this;
                                String strGenerateIllegalParamExtraInfo222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222222, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler222222.callbackInternalError(strGenerateIllegalParamExtraInfo222222);
                                break;
                            default:
                                OperateVideoContextApiHandler operateVideoContextApiHandler2222222 = this;
                                String strGenerateIllegalParamExtraInfo2222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                                Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222222, "generateIllegalParamExtr…                        )");
                                operateVideoContextApiHandler2222222.callbackInternalError(strGenerateIllegalParamExtraInfo2222222);
                                break;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.OperateVideoContextApiHandler$handleApi$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        Object[] objArr = new Object[1];
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("video_OperateVideoContextApiHandler, ");
                        String message = e.getMessage();
                        String str3 = "";
                        if (message == null) {
                            message = "";
                        }
                        sb.append(message);
                        objArr[0] = StringBuilderCache.release(sb);
                        DebugUtil.logOrThrow("video_OperateVideoContextApiHandler", objArr);
                        OperateVideoContextApiHandler operateVideoContextApiHandler4 = this;
                        String message2 = e.getMessage();
                        if (message2 != null) {
                            str3 = message2;
                        }
                        operateVideoContextApiHandler4.callbackUnknownError(str3);
                    }
                }
            });
        } else {
            callbackInternalError(O.C("VideoView not found: ", paramParser.LIZIZ));
        }
    }
}
