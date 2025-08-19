package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.GetElapseTimeCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.PauseCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.ResumeCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.TrimCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnGameRecordStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateScreenRecorderApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class ApiOperateScreenRecorderHandler extends AbsOperateScreenRecorderApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiOperateScreenRecorderHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateScreenRecorderApiHandler
    public void handleApi(AbsOperateScreenRecorderApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) throws JSONException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StartCallback startCallback = new StartCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StartCallback.CallbackType.values().length];
                    try {
                        iArr[StartCallback.CallbackType.ILLEGAL_RECORDABLE_PARAM.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StartCallback.CallbackType.NO_RECORD_PERMISSION.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StartCallback.CallbackType.ILLEGAL_VIDEO_PATH.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StartCallback.CallbackType.HAS_START_RECORD.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StartCallback.CallbackType.NOT_READY_RECORD.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StartCallback.CallbackType.INTERNAL_ERROR.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStartCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback
            public void onSucceed() {
                this.this$0.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback
            public void onFailed(StartCallback.CallbackType callbackType, String str) {
                Intrinsics.checkNotNullParameter(callbackType, "callbackType");
                switch (WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()]) {
                    case 1:
                        this.this$0.callbackIllegalRecordableParam();
                        break;
                    case 2:
                        this.this$0.callbackNoRecordPermission();
                        break;
                    case 3:
                        this.this$0.callbackIllegalVideoPath();
                        break;
                    case 4:
                        this.this$0.callbackHasStartRecord();
                        break;
                    case 5:
                        this.this$0.callbackNotReadyRecord();
                        break;
                    case 6:
                        ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                        if (str == null) {
                            str = "extraMsg is null";
                        }
                        apiOperateScreenRecorderHandler.callbackInternalError(str);
                        break;
                    default:
                        ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler2 = this.this$0;
                        if (str == null) {
                            str = "extraMsg is null";
                        }
                        apiOperateScreenRecorderHandler2.callbackInternalError(str);
                        break;
                }
            }
        };
        StopCallback stopCallback = new StopCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mStopCallback$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StopCallback.CallbackType.values().length];
                    try {
                        iArr[StopCallback.CallbackType.NO_RECORD_PERMISSION.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStopCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StopCallback.CallbackType.NOT_START_RECORD.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStopCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[StopCallback.CallbackType.INTERNAL_ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mStopCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onSucceed(String videoPath, int i) {
                Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                AbsOperateScreenRecorderApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateScreenRecorderApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.videoPath(videoPath);
                callbackParamBuilderCreate.videoDuration(Integer.valueOf(i));
                apiOperateScreenRecorderHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onFailed(StopCallback.CallbackType callbackType, String str) {
                Intrinsics.checkNotNullParameter(callbackType, "callbackType");
                int i = WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                            if (str == null) {
                                str = "extraMsg is null";
                            }
                            apiOperateScreenRecorderHandler.callbackInternalError(str);
                            return;
                        }
                        ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler2 = this.this$0;
                        if (str == null) {
                            str = "extraMsg is null";
                        }
                        apiOperateScreenRecorderHandler2.callbackInternalError(str);
                        return;
                    }
                    this.this$0.callbackNotStartRecord();
                    return;
                }
                this.this$0.callbackNoRecordPermission();
            }
        };
        PauseCallback pauseCallback = new PauseCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mPauseCallback$1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.PauseCallback
            public void onSucceed() {
                this.this$0.callbackOk();
            }
        };
        ResumeCallback resumeCallback = new ResumeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mResumeCallback$1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.ResumeCallback
            public void onSucceed() {
                this.this$0.callbackOk();
            }
        };
        TrimCallback trimCallback = new TrimCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mTrimCallback$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[TrimCallback.CallbackType.values().length];
                    try {
                        iArr[TrimCallback.CallbackType.ILLEGAL_TRIM_PARAM.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mTrimCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[TrimCallback.CallbackType.ILLEGAL_RANGE_PARAM.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mTrimCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[TrimCallback.CallbackType.ILLEGAL_VIDEO_PATH_PARAM.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mTrimCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[TrimCallback.CallbackType.INTERNAL_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.mi.ha.rec.ApiOperateScreenRecorderHandler$handleApi$mTrimCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.TrimCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.TrimCallback
            public void onSucceed(String videoPath, Integer num) {
                Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                AbsOperateScreenRecorderApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateScreenRecorderApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.videoPath(videoPath);
                callbackParamBuilderCreate.videoDuration(num);
                apiOperateScreenRecorderHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.TrimCallback
            public void onFailed(TrimCallback.CallbackType callbackType, String str) {
                Intrinsics.checkNotNullParameter(callbackType, "callbackType");
                int i = WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                                if (str == null) {
                                    str = "extraMsg is null";
                                }
                                apiOperateScreenRecorderHandler.callbackInternalError(str);
                                return;
                            }
                            ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler2 = this.this$0;
                            if (str == null) {
                                str = "extraMsg is null";
                            }
                            apiOperateScreenRecorderHandler2.callbackInternalError(str);
                            return;
                        }
                        this.this$0.callbackIllegalVideoPathParam();
                        return;
                    }
                    this.this$0.callbackIllegalRangeParam();
                    return;
                }
                this.this$0.callbackIllegalTrimParam();
            }
        };
        GetElapseTimeCallback getElapseTimeCallback = new GetElapseTimeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mGetElapseTimeCallback$1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.GetElapseTimeCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.GetElapseTimeCallback
            public void onSucceed(long j) {
                ApiOperateScreenRecorderHandler apiOperateScreenRecorderHandler = this.this$0;
                AbsOperateScreenRecorderApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateScreenRecorderApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.elapseTime(Long.valueOf(j));
                apiOperateScreenRecorderHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        };
        RecordStateCallback recordStateCallback = new RecordStateCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.record.ApiOperateScreenRecorderHandler$handleApi$mStateCallback$1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStatePause(String state) {
                Intrinsics.checkNotNullParameter(state, "state");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStateResume(String state) {
                Intrinsics.checkNotNullParameter(state, "state");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStateStart(String state) {
                Intrinsics.checkNotNullParameter(state, "state");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStateError(String state, String error) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(error, "error");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                onGameRecordStateChangeApiInvokeParamBuilderCreate.reason(error);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).reason(error).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStateInterrupted(String state, String str) {
                Intrinsics.checkNotNullParameter(state, "state");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                onGameRecordStateChangeApiInvokeParamBuilderCreate.videoPath(str);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).videoPath(videoPath).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback
            public void onGameRecordStateStop(String state, String str) {
                Intrinsics.checkNotNullParameter(state, "state");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state(state);
                onGameRecordStateChangeApiInvokeParamBuilderCreate.videoPath(str);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameRecordStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().state(state).videoPath(videoPath).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameRecordStateChange", bdpCpApiInvokeParamBuild).build());
            }
        };
        String apiName = getApiName();
        switch (apiName.hashCode()) {
            case -1809877787:
                if (apiName.equals("startGameRecord")) {
                    ((RecordService) getContext().getService(RecordService.class)).start(apiInvokeInfo.getJsonParams().toJson(), startCallback, recordStateCallback);
                    break;
                }
                break;
            case -1648185211:
                if (apiName.equals("stopGameRecord")) {
                    ((RecordService) getContext().getService(RecordService.class)).stop(stopCallback);
                    break;
                }
                break;
            case 185176220:
                if (apiName.equals("clipVideoForRecorder")) {
                    ((RecordService) getContext().getService(RecordService.class)).trim(getApiName(), apiInvokeInfo.getJsonParams().toJson(), trimCallback);
                    break;
                }
                break;
            case 1104707566:
                if (apiName.equals("operateScreenRecorder")) {
                    String str = paramParser.operationType;
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -934426579:
                                if (str.equals("resume")) {
                                    ((RecordService) getContext().getService(RecordService.class)).resume(resumeCallback);
                                    break;
                                }
                                break;
                            case 3540994:
                                if (str.equals("stop")) {
                                    ((RecordService) getContext().getService(RecordService.class)).stop(stopCallback);
                                    break;
                                }
                                break;
                            case 3568674:
                                if (str.equals("trim")) {
                                    ((RecordService) getContext().getService(RecordService.class)).trim(getApiName(), apiInvokeInfo.getJsonParams().toJson(), trimCallback);
                                    break;
                                }
                                break;
                            case 106440182:
                                if (str.equals("pause")) {
                                    ((RecordService) getContext().getService(RecordService.class)).pause(pauseCallback);
                                    break;
                                }
                                break;
                            case 109757538:
                                if (str.equals("start")) {
                                    ((RecordService) getContext().getService(RecordService.class)).start(apiInvokeInfo.getJsonParams().toJson(), startCallback, recordStateCallback);
                                    break;
                                }
                                break;
                            case 655980235:
                                if (str.equals("getElapseTime")) {
                                    ((RecordService) getContext().getService(RecordService.class)).getElapseTime(getElapseTimeCallback);
                                    break;
                                }
                                break;
                        }
                    }
                    callbackIllegalOperationTypeParam();
                    break;
                }
                break;
        }
    }
}
