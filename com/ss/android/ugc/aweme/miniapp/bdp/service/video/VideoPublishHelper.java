package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import X.InterfaceC1807680x23;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.CutTemplateIdUnavailableError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessInternalError;
import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.HashtagTitleMarker;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishState;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishTask;
import com.ss.android.ugc.aweme.miniapp.share.entity.PublishTitleMarker;
import com.ss.android.ugc.aweme.miniapp.share.entity.TitleObject;
import com.ss.android.ugc.aweme.miniapp.utils.GsonUtil;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.params.CutSameParam;
import com.ss.android.ugc.aweme.miniapp_api.model.params.MainProcessProxyParam;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaPublishVideoSetting;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS1S0110001_12;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoPublishHelper implements Serializable {
    public static final VideoPublishHelper INSTANCE = new VideoPublishHelper();
    public static final Map<String, VideoPublishTask> publishTaskMap = new LinkedHashMap();
    public static VideoPublishTask videoPublishTask;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PublishResult implements Serializable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PublishResult[] $VALUES;
        public static final PublishResult Cancel;
        public static final PublishResult Fail;
        public static final PublishResult Success;

        public static EnumEntries<PublishResult> getEntries() {
            return $ENTRIES;
        }

        public static PublishResult[] values() {
            return (PublishResult[]) $VALUES.clone();
        }

        static {
            PublishResult publishResult = new PublishResult("Success", 0);
            Success = publishResult;
            PublishResult publishResult2 = new PublishResult("Fail", 1);
            Fail = publishResult2;
            PublishResult publishResult3 = new PublishResult("Cancel", 2);
            Cancel = publishResult3;
            PublishResult[] publishResultArr = {publishResult, publishResult2, publishResult3};
            $VALUES = publishResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(publishResultArr);
        }

        public static PublishResult valueOf(String str) {
            return (PublishResult) Enum.valueOf(PublishResult.class, str);
        }

        public PublishResult(String str, int i) {
        }
    }

    public final int getErrorCode(Bundle bundle) {
        if (bundle != null && bundle.get("proxy_result_silent_clip") != null && !bundle.getBoolean("proxy_result_silent_clip")) {
            int i = bundle.getInt("proxy_result_code");
            if (i != -1007) {
                if (i != -1006) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        return -1;
    }

    public final void onProxyActivityFinished(String creationId) {
        VideoPublishState state;
        VideoPublishTask videoPublishTask2;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main process proxy activity finish, creationId = ");
        sb.append(creationId);
        BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
        VideoPublishTask videoPublishTask3 = videoPublishTask;
        if (videoPublishTask3 != null) {
            state = videoPublishTask3.getState();
        } else {
            state = null;
        }
        if (!(state instanceof VideoPublishState.Publishing) && (videoPublishTask2 = videoPublishTask) != null) {
            videoPublishTask2.setState(VideoPublishState.Cancel.INSTANCE);
        }
    }

    public final void changePublishTaskState(String creationId, VideoPublishState state) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(state, "state");
        VideoPublishTask videoPublishTask2 = videoPublishTask;
        if (videoPublishTask2 != null) {
            videoPublishTask2.setState(state);
        }
    }

    public final boolean videoPublish(final String creationId, final Activity activity, final Intent intent) {
        final float f;
        final MicroAppModel microAppModel;
        final VideoPublishInfo videoPublishInfo;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BdpLogger.i("miniapp_video_process_VideoPublishHelper", "video publish start");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        videoPublishTask = new VideoPublishTask(creationId, new VideoPublishTask.VideoPublishStateChangeListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper.videoPublish.1

            /* renamed from: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper$videoPublish$1$WhenMappings */
            /* loaded from: classes13.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] LIZ;

                static {
                    int[] iArr = new int[MiniAppVideoPublishResult.ResultType.values().length];
                    try {
                        iArr[MiniAppVideoPublishResult.ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$videoPublish$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[MiniAppVideoPublishResult.ResultType.Failed.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$videoPublish$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[MiniAppVideoPublishResult.ResultType.Cancel.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$videoPublish$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    LIZ = iArr;
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishTask.VideoPublishStateChangeListener
            public void onStateChanged(VideoPublishState originState, VideoPublishState targetState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(targetState, "targetState");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publish state change: ");
                sb.append(originState);
                sb.append(" -> ");
                sb.append(targetState);
                BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
                AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
                Bundle bundle = new Bundle();
                if (targetState instanceof VideoPublishState.Cancel) {
                    if (originState instanceof VideoPublishState.Start) {
                        bundle.putSerializable("publish_result", PublishResult.Cancel);
                        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                            asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
                        }
                        VideoPublishHelper.videoPublishTask = null;
                        return;
                    }
                    return;
                }
                if (!(targetState instanceof VideoPublishState.Finished)) {
                    return;
                }
                MiniAppVideoPublishResult result = ((VideoPublishState.Finished) targetState).getResult();
                int i = WhenMappings.LIZ[result.getResultType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            bundle.putSerializable("publish_result", PublishResult.Cancel);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        bundle.putSerializable("publish_result", PublishResult.Fail);
                    }
                } else {
                    bundle.putSerializable("publish_result", PublishResult.Success);
                    String value = result.getContentType().getValue();
                    String value2 = result.getContentScene().getValue();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String groupId = result.getGroupId();
                    if (groupId == null) {
                        groupId = "";
                    }
                    bundle.putParcelable("publish_result_data", new VideoPublishCallbackData(new VideoPublishCallbackData.ReportExtra(value, value2, jCurrentTimeMillis2, groupId), Boolean.valueOf(true ^ TextUtils.isEmpty(result.getUsedStickerId())), result.getAnchorAttach(), result.getAnchorAppId(), result.getContentType().getValue(), null));
                }
                bundle.putString("publish_result_msg", result.getResultMsg());
                if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent != null) {
                    asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent.callback(bundle);
                }
                VideoPublishHelper.videoPublishTask = null;
            }
        });
        VideoComposerHelperV2.LIZ.getClass();
        int screenHeight = DevicesUtil.getScreenHeight(activity);
        int screenWidth = DevicesUtil.getScreenWidth(activity);
        if (screenHeight != 0 && screenWidth != 0) {
            f = (screenWidth * 1.0f) / screenHeight;
        } else {
            f = 1.0f;
        }
        Serializable serializableExtra = intent.getSerializableExtra("micro_app_info");
        if (serializableExtra instanceof MicroAppModel) {
            microAppModel = (MicroAppModel) serializableExtra;
        } else {
            microAppModel = null;
        }
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null && baseLibDepend.isRecording()) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            String string = activity.getString(R.string.__res_0x7f1142c8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            toastUtils.showToast(activity, string, 0);
            return false;
        }
        Serializable serializableExtra2 = intent.getSerializableExtra("upload_douyin_video_info");
        if (serializableExtra2 instanceof VideoPublishInfo) {
            videoPublishInfo = (VideoPublishInfo) serializableExtra2;
        } else {
            videoPublishInfo = null;
        }
        if (videoPublishInfo == null) {
            BdpLogger.e("miniapp_video_process_VideoComposerHelperV2", "videoPublish: videoPublishInfo is null");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPublishInfo: ");
        sb.append(videoPublishInfo);
        BdpLogger.i("miniapp_video_process_VideoComposerHelperV2", StringBuilderCache.release(sb));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelperV2$videoPublish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final boolean z = !TextUtils.isEmpty(videoPublishInfo.getVideoPath());
                VideoComposerHelperV2 videoComposerHelperV2 = VideoComposerHelperV2.LIZ;
                final String str = creationId;
                final VideoPublishInfo videoPublishInfo2 = videoPublishInfo;
                final float f2 = f;
                final MicroAppModel microAppModel2 = microAppModel;
                videoComposerHelperV2.getClass();
                Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelperV2$getCreation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                        Creation creation3 = creation2;
                        Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                        creation3.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS1S0110001_12(z, videoPublishInfo2, f2, 1)));
                        creation3.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12(videoPublishInfo2, 572)));
                        creation3.setBizData(CreationDslKt.bizData(new ALambdaS137S1100000_12(str, microAppModel2, 57)));
                        creation3.setCamera(CreationDslKt.camera(new ALambdaS896S0100000_12(videoPublishInfo2, 575)));
                        creation3.setCallback(CreationDslKt.callback(new ALambdaS896S0100000_12(microAppModel2, 580)));
                        return Unit.INSTANCE;
                    }
                });
                if (z) {
                    IComposerService iComposerServiceComposerService = execute.composerService();
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, creation.getCallback(), null, 272, null);
                } else {
                    IComposerService iComposerServiceComposerService2 = execute.composerService();
                    CameraComposer camera = creation.getCamera();
                    if (camera == null) {
                        camera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
                    }
                    EditorComposer infiniEditor2 = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor2);
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService2, activity, camera, infiniEditor2, creation.getPublish(), creation.getBizData(), null, null, null, null, creation.getCallback(), 288, null);
                }
                return Unit.INSTANCE;
            }
        }).onFailure(new ALambdaS885S0100000_1(activity, 217));
        return true;
    }

    public final void videoCutSame(final Activity activity, final VideoPublishInfo params, final InterfaceC1807680x23 callback, final String str) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper$fillCrossProcessCutSameCallBack$1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                callback.LIZ(new VideoProcessInternalError("ipc connect error"));
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) throws JSONException {
                Object objCreateFailure;
                String str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onIpcCallback called with: callbackData = [");
                sb.append(bundle);
                sb.append(']');
                BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
                VideoPublishHelper videoPublishHelper = VideoPublishHelper.INSTANCE;
                int errorCode = videoPublishHelper.getErrorCode(bundle);
                if (errorCode != -1) {
                    if (VideoExtraInfo.optBoolean$default(params.getExtraInfo(), "abortWhenCutTemplateUnavailable", false, 2, null)) {
                        callback.LIZ(new CutTemplateIdUnavailableError(VideoExtraInfo.optString$default(params.getExtraInfo(), "cutTemplateId", null, 2, null), "use cut template fail"));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("跳转模板详情失败回调 called with: [");
                        sb2.append(errorCode);
                        sb2.append(":]callbackData = [");
                        sb2.append(bundle);
                        sb2.append(']');
                        BdpLogger.e("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb2));
                    } else {
                        videoPublishHelper.videoPublish(activity, params, callback, str);
                    }
                }
                if (bundle != null && bundle.get("proxy_result") != null) {
                    if (bundle.getBoolean("proxy_result")) {
                        try {
                            objCreateFailure = new JSONObject(bundle.getString("extra_data"));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$fillCrossProcessCutSameCallBack$1", "onIpcCallback", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = jSONObject;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                        InterfaceC1807680x23 interfaceC1807680x23 = callback;
                        String strOptString = jSONObject2.optString("contentStyle");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (jSONObject2.optBoolean("isFromShortCutPublish")) {
                            str2 = "daily";
                        } else {
                            str2 = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String strOptString2 = jSONObject2.optString("reportGroupId");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        VideoPublishCallbackData.ReportExtra reportExtra = new VideoPublishCallbackData.ReportExtra(strOptString, str2, jCurrentTimeMillis2, strOptString2);
                        Boolean boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("shareWithStickId"));
                        boolean zOptBoolean = jSONObject2.optBoolean("anchorAttach");
                        String strOptString3 = jSONObject2.optString("anchorAppId");
                        String strOptString4 = jSONObject2.optString("contentStyle");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        interfaceC1807680x23.LIZIZ(new VideoPublishCallbackData(reportExtra, boolValueOf, zOptBoolean, strOptString3, strOptString4, null));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("发布结果成功 called with: [");
                        sb3.append(errorCode);
                        sb3.append(":]callbackData = [");
                        sb3.append(bundle);
                        sb3.append(']');
                        BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb3));
                        return;
                    }
                    callback.onCancel();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("发布结果失败 called with: [");
                    sb4.append(errorCode);
                    sb4.append(":]callbackData = [");
                    sb4.append(bundle);
                    sb4.append(']');
                    BdpLogger.e("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb4));
                    return;
                }
                if (bundle != null && bundle.get("proxy_cancel") != null && bundle.getBoolean("proxy_cancel")) {
                    callback.onCancel();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("发布取消 called with: [");
                    sb5.append(errorCode);
                    sb5.append(":]callbackData = [");
                    sb5.append(bundle);
                    sb5.append(']');
                    BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb5));
                }
            }
        });
        MainProcessProxyParam mainProcessProxyParam = new MainProcessProxyParam();
        CutSameParam cutSameParam = new CutSameParam();
        cutSameParam.setId(VideoExtraInfo.optString$default(params.getExtraInfo(), "cutTemplateId", null, 2, null));
        cutSameParam.setMaterialFilePathList(new ArrayList());
        mainProcessProxyParam.setCutSameParam(cutSameParam);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoCutSame, creationId = ");
        sb.append(string);
        BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
        intent.putExtra("creation_id", string);
        intent.putExtra("proxy_type", 7);
        intent.putExtra("call_time", System.currentTimeMillis());
        intent.putExtra("main_process_param", mainProcessProxyParam);
        intent.addFlags(268435456);
        getClass();
        LIZ(activity, params, intent, 1, str, true, false, true);
        BdpPool.runOnMain(new ALambdaS560S0200000_35(activity, intent, 53));
    }

    public final void videoPublish(Activity activity, VideoPublishInfo params, final InterfaceC1807680x23 callback, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPublish, creationId = ");
        sb.append(string);
        BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
        intent.putExtra("upload_douyin_video_info", params);
        intent.addFlags(268435456);
        getClass();
        LIZ(activity, params, intent, 3, str, false, false, false);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper$fillCrossProcessCallBack$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] LIZ;

                static {
                    int[] iArr = new int[VideoPublishHelper.PublishResult.values().length];
                    try {
                        iArr[VideoPublishHelper.PublishResult.Cancel.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$fillCrossProcessCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[VideoPublishHelper.PublishResult.Success.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$fillCrossProcessCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    LIZ = iArr;
                }
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpLogger.e("miniapp_video_process_VideoPublishHelper", "onIpcConnectError");
                callback.LIZ(new VideoProcessInternalError("ipc fail"));
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                VideoPublishHelper.PublishResult publishResult;
                if (bundle == null) {
                    BdpLogger.e("miniapp_video_process_VideoPublishHelper", "callbackData return null, callback failed");
                    callback.LIZ(new VideoProcessInternalError("callbackData is null"));
                    return;
                }
                bundle.setClassLoader(VideoPublishCallbackData.class.getClassLoader());
                Serializable serializable = bundle.getSerializable("publish_result");
                VideoPublishCallbackData videoPublishCallbackData = null;
                if (serializable instanceof VideoPublishHelper.PublishResult) {
                    publishResult = (VideoPublishHelper.PublishResult) serializable;
                } else {
                    publishResult = null;
                }
                String string2 = bundle.getString("publish_result_msg");
                Parcelable parcelable = bundle.getParcelable("publish_result_data");
                if (parcelable instanceof VideoPublishCallbackData) {
                    videoPublishCallbackData = (VideoPublishCallbackData) parcelable;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callback msg, ");
                sb2.append(string2);
                BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb2));
                if (publishResult != null) {
                    int i = WhenMappings.LIZ[publishResult.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            if (videoPublishCallbackData != null) {
                                callback.LIZIZ(videoPublishCallbackData);
                                return;
                            } else {
                                callback.onSuccess();
                                return;
                            }
                        }
                    } else {
                        callback.onCancel();
                        return;
                    }
                }
                InterfaceC1807680x23 interfaceC1807680x23 = callback;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video publish fail: ");
                sb3.append(string2);
                interfaceC1807680x23.LIZ(new VideoProcessInternalError(StringBuilderCache.release(sb3)));
            }
        });
        intent.putExtra("creation_id", string);
        intent.putExtra("shoot_way", "microapp_upload_video");
        intent.putExtra("proxy_type", 22);
        intent.putExtra("call_time", System.currentTimeMillis());
        intent.putExtra("micro_app_id", params.getAppInfo().getAppId());
        BdpPool.runOnMain(new ALambdaS560S0200000_35(activity, intent, 53));
    }

    public final void videoCutSameWithSilentClip(final Activity activity, final VideoPublishInfo params, List<String> materialFilePathList, final AbsClipManager.ClipCallback clipCallback, final InterfaceC1807680x23 callback, final String str) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(materialFilePathList, "materialFilePathList");
        Intrinsics.checkNotNullParameter(clipCallback, "clipCallback");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper$fillCrossProcessSilentClipCallBack$1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                clipCallback.onFail(0, "");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) throws JSONException {
                Object objCreateFailure;
                String str2;
                JSONObject settings;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onIpcCallback called with: callbackData = [");
                sb.append(bundle);
                sb.append(']');
                BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
                VideoPublishHelper videoPublishHelper = VideoPublishHelper.INSTANCE;
                int errorCode = videoPublishHelper.getErrorCode(bundle);
                String str3 = "";
                if (bundle == null) {
                    clipCallback.onFail(0, "");
                } else if (bundle.get("proxy_result_silent_clip") != null) {
                    String string = bundle.getString("proxy_result_detail");
                    if (string != null) {
                        str3 = string;
                    }
                    if (bundle.getBoolean("proxy_result_silent_clip")) {
                        clipCallback.onSuccess(new AbsClipManager.ClipResult(str3));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onIpcCallback() called with: [");
                        sb2.append(errorCode);
                        sb2.append(':');
                        sb2.append(str3);
                        sb2.append("]callbackData = [");
                        sb2.append(bundle);
                        sb2.append(']');
                        BdpLogger.e("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb2));
                        clipCallback.onFail(errorCode, str3);
                    }
                }
                if (errorCode != -1 && ((settings = MiniAppSettingsHelper.getSettings("bdp_share_cutsame_config")) == null || settings.optInt("continue_video_publish_when_fail", 1) == 1)) {
                    if (VideoExtraInfo.optBoolean$default(params.getExtraInfo(), "abortWhenCutTemplateUnavailable", false, 2, null)) {
                        callback.LIZ(new CutTemplateIdUnavailableError(VideoExtraInfo.optString$default(params.getExtraInfo(), "cutTemplateId", null, 2, null), "use cut template fail"));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("跳转模板详情失败回调 called with: [");
                        sb3.append(errorCode);
                        sb3.append(":]callbackData = [");
                        sb3.append(bundle);
                        sb3.append(']');
                        BdpLogger.e("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb3));
                    } else {
                        params.setVideoPath(null);
                        videoPublishHelper.videoPublish(activity, params, callback, str);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("失败兜底拉起拍摄页 called with: [");
                        sb4.append(errorCode);
                        sb4.append(":]callbackData = [");
                        sb4.append(bundle);
                        sb4.append(']');
                        BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb4));
                    }
                }
                if (bundle != null && bundle.get("proxy_result") != null) {
                    if (bundle.getBoolean("proxy_result")) {
                        try {
                            objCreateFailure = new JSONObject(bundle.getString("extra_data"));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.vi.VideoPublishHelper$fillCrossProcessSilentClipCallBack$1", "onIpcCallback", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = jSONObject;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                        InterfaceC1807680x23 interfaceC1807680x23 = callback;
                        String strOptString = jSONObject2.optString("contentStyle");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (jSONObject2.optBoolean("isFromShortCutPublish")) {
                            str2 = "daily";
                        } else {
                            str2 = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String strOptString2 = jSONObject2.optString("reportGroupId");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        VideoPublishCallbackData.ReportExtra reportExtra = new VideoPublishCallbackData.ReportExtra(strOptString, str2, jCurrentTimeMillis2, strOptString2);
                        Boolean boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("shareWithStickId"));
                        boolean zOptBoolean = jSONObject2.optBoolean("anchorAttach");
                        String strOptString3 = jSONObject2.optString("anchorAppId");
                        String strOptString4 = jSONObject2.optString("contentStyle");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        interfaceC1807680x23.LIZIZ(new VideoPublishCallbackData(reportExtra, boolValueOf, zOptBoolean, strOptString3, strOptString4, null));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("发布结果成功 called with: [");
                        sb5.append(errorCode);
                        sb5.append(":]callbackData = [");
                        sb5.append(bundle);
                        sb5.append(']');
                        BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb5));
                        return;
                    }
                    callback.onCancel();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("发布结果失败 called with: [");
                    sb6.append(errorCode);
                    sb6.append(":]callbackData = [");
                    sb6.append(bundle);
                    sb6.append(']');
                    BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb6));
                    return;
                }
                if (bundle != null && bundle.get("proxy_cancel") != null && bundle.getBoolean("proxy_cancel")) {
                    callback.onCancel();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("发布取消 called with: [");
                    sb7.append(errorCode);
                    sb7.append(":]callbackData = [");
                    sb7.append(bundle);
                    sb7.append(']');
                    BdpLogger.d("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb7));
                }
            }
        });
        MainProcessProxyParam mainProcessProxyParam = new MainProcessProxyParam();
        CutSameParam cutSameParam = new CutSameParam();
        cutSameParam.setId(VideoExtraInfo.optString$default(params.getExtraInfo(), "cutTemplateId", null, 2, null));
        cutSameParam.setMaterialFilePathList(materialFilePathList);
        mainProcessProxyParam.setCutSameParam(cutSameParam);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoCutSameWithSilentClip, creationId = ");
        sb.append(string);
        BdpLogger.i("miniapp_video_process_VideoPublishHelper", StringBuilderCache.release(sb));
        intent.putExtra("creation_id", string);
        intent.putExtra("proxy_type", 7);
        intent.putExtra("call_time", System.currentTimeMillis());
        intent.putExtra("main_process_param", mainProcessProxyParam);
        LIZ(activity, params, intent, 1, str, true, true, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public static void LIZ(Activity activity, VideoPublishInfo videoPublishInfo, Intent intent, int i, String str, boolean z, boolean z2, boolean z3) throws JSONException {
        String str2;
        int i2;
        VideoPublishInfo.VideoPublishExtraInfo extraInfo = videoPublishInfo.getExtraInfo();
        AnchorType anchorType = extraInfo.getAnchorType();
        MicroAppModel microAppModel = new MicroAppModel();
        microAppModel.setSchema(videoPublishInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorSchema());
        microAppModel.setAppId(videoPublishInfo.getAppInfo().getAppId());
        microAppModel.setAppTitle(videoPublishInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorTitle());
        microAppModel.setAppUrl(videoPublishInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorPath());
        microAppModel.setDescription(videoPublishInfo.getExtraInfo().getMicroAppAnchorInfo().getAnchorDescription());
        microAppModel.setEnterPosition(videoPublishInfo.getAppInfo().getLaunchFrom());
        microAppModel.setCanMoveMiniAppToFront(z2);
        VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut = extraInfo;
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custom_title", str);
            jSONObject.put("default_title", microAppModel.getAppTitle());
            microAppModel.setAppTitle(str);
            videoPublishExtraInfoPut = extraInfo.put("mount_extra", jSONObject);
        }
        VideoExtraInfo videoExtraInfoPut = videoPublishExtraInfoPut;
        if (anchorType == AnchorType.POI) {
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfo = videoPublishExtraInfoPut;
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut2 = videoPublishExtraInfo.put("appId", videoPublishInfo.getAppInfo().getAppId());
            String spuId = videoPublishExtraInfo.getPoiAnchorInfo().getSpuId();
            String str3 = "";
            if (spuId == null) {
                spuId = "";
            }
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut3 = videoPublishExtraInfoPut2.put("anchor_id", spuId).put("anchor_title", videoPublishInfo.getTitle());
            int poiType = videoPublishExtraInfo.getPoiAnchorInfo().getPoiType();
            if (poiType != 0 && poiType == 1) {
                i2 = 13010;
            } else {
                i2 = 2;
            }
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut4 = videoPublishExtraInfoPut3.put("type", Integer.valueOf(i2));
            String poiId = videoPublishExtraInfo.getPoiAnchorInfo().getPoiId();
            if (poiId == null) {
                poiId = "";
            }
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut5 = videoPublishExtraInfoPut4.put("poi_id", poiId);
            String poiName = videoPublishExtraInfo.getPoiAnchorInfo().getPoiName();
            if (poiName == null) {
                poiName = "";
            }
            VideoPublishInfo.VideoPublishExtraInfo videoPublishExtraInfoPut6 = videoPublishExtraInfoPut5.put("poi_name", poiName);
            JSONObject jSONObject2 = new JSONObject();
            String spuId2 = videoPublishExtraInfo.getPoiAnchorInfo().getSpuId();
            if (spuId2 == null) {
                spuId2 = "";
            }
            jSONObject2.put("biz_id", spuId2);
            jSONObject2.put("biz_type", 1);
            String poiId2 = videoPublishExtraInfo.getPoiAnchorInfo().getPoiId();
            if (poiId2 != null) {
                str3 = poiId2;
            }
            jSONObject2.put("ss_poi_id", str3);
            videoExtraInfoPut = videoPublishExtraInfoPut6.put("poi_indirect", jSONObject2);
        }
        VideoExtraInfo videoExtraInfoPut2 = videoExtraInfoPut.put("timor_video_source", Integer.valueOf(i));
        String str4 = "mp_taskset_center";
        if (Intrinsics.areEqual(VideoExtraInfo.optString$default(videoExtraInfoPut2, "entrance_source", null, 2, null), "ma_taskbox")) {
            str2 = "mp_taskset_center";
        } else if (Intrinsics.areEqual(videoPublishInfo.getFrom(), "menu")) {
            str2 = "mp_shoot_menu";
        } else if (Intrinsics.areEqual(videoPublishInfo.getFrom(), "button")) {
            str2 = "mp_shoot_button";
        } else {
            str2 = "direct_shoot";
        }
        VideoExtraInfo videoExtraInfoPut3 = videoExtraInfoPut2.put("mp_shoot_way", str2);
        if (!Intrinsics.areEqual(VideoExtraInfo.optString$default(videoExtraInfoPut3, "entrance_source", null, 2, null), "ma_taskbox")) {
            str4 = "mp_shoot";
        }
        VideoExtraInfo videoExtraInfoPut4 = videoExtraInfoPut3.put("mp_bind_channel", str4);
        if (z3) {
            TitleObject titleObject = new TitleObject();
            String title = videoPublishInfo.getTitle();
            if (title == null) {
                title = VideoExtraInfo.optString$default(videoPublishInfo.getExtraInfo(), "video_title", null, 2, null);
            }
            TmaPublishVideoSetting tmaPublishVideoSetting = TmaPublishVideoSetting.INSTANCE;
            int iTitleLength = tmaPublishVideoSetting.titleLength();
            if (title.length() > iTitleLength) {
                title = title.substring(0, iTitleLength);
                Intrinsics.checkNotNullExpressionValue(title, "substring(...)");
            }
            titleObject.LIZ = title;
            if (tmaPublishVideoSetting.hashtagMarkersOpen()) {
                Gson gson = new Gson();
                List<HashtagTitleMarker> hashtagTitleMarkers = videoPublishInfo.getHashtagTitleMarkers();
                if (hashtagTitleMarkers != null) {
                    int i3 = 0;
                    for (Object obj : hashtagTitleMarkers) {
                        if (i3 < 5) {
                            try {
                                Object objFromJson = gson.fromJson(gson.toJson(obj), com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker hashtagTitleMarker = (com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker) objFromJson;
                                if (hashtagTitleMarker.LIZ(titleObject.LIZ.length())) {
                                    titleObject.LIZ(hashtagTitleMarker);
                                    i3++;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.vi.vid219", "bucuttemtitob", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("hashtagMarkers:");
                                sb.append(e.getMessage());
                                BdpLogger.e("VideoComposerHelper", StringBuilderCache.release(sb));
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker> arrayList2 = titleObject.LIZIZ;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper$buildCutTemplateTitleObject$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PublishTitleMarker) t3).LIZ), Integer.valueOf(((PublishTitleMarker) t2).LIZ));
                        }
                    });
                }
                StringBuilder sb2 = new StringBuilder(titleObject.LIZ);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PublishTitleMarker publishTitleMarker = (PublishTitleMarker) it.next();
                    if (publishTitleMarker instanceof com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('#');
                        sb3.append(((com.ss.android.ugc.aweme.miniapp.share.entity.HashtagTitleMarker) publishTitleMarker).LIZIZ);
                        sb3.append(' ');
                        sb2.insert(publishTitleMarker.LIZ, StringBuilderCache.release(sb3));
                    }
                }
                titleObject.LIZ = sb2.toString();
            }
            String str5 = titleObject.LIZ;
            if (str5 != null && str5.length() > 0) {
                videoExtraInfoPut4 = videoExtraInfoPut4.put("video_title", titleObject.LIZ);
            }
        }
        microAppModel.setExtra(videoExtraInfoPut4.toString());
        if (z) {
            if (GsonUtil.LIZ == null) {
                GsonUtil.LIZ = new Gson();
            }
            intent.putExtra("micro_app_info", GsonProtectorUtils.toJson(GsonUtil.LIZ, microAppModel));
        } else {
            intent.putExtra("micro_app_info", microAppModel);
        }
        intent.putExtra("micro_app_id", videoPublishInfo.getAppInfo().getAppId());
        intent.putExtra("micro_app_class", activity.getClass());
    }
}
