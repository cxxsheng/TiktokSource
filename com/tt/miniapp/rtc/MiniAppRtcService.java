package com.tt.miniapp.rtc;

import X.C1796100wjN;
import X.C1796110wjO;
import X.C1796120wjP;
import X.C1796130wjQ;
import X.C1796140wjR;
import X.C1796150wjS;
import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpNetworkQualityStats;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcStreamInfo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS124S0201000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppRtcService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public IBdpRtcRoom bdpRtcRoom;
    public IBdpRtcVideo bdpRtcVideo;
    public final ArrayList<String> chatMembers;
    public volatile String curRoomId;
    public volatile String curUser;
    public volatile boolean inRtcRoom;
    public volatile boolean isRtcEngineCreating;
    public RtcOperateListener joinRoomListener;
    public volatile boolean localAudioOpen;
    public volatile Boolean localAudioPublish;
    public volatile boolean localVideoBackgroundPause;
    public volatile boolean localVideoOpen;
    public volatile Boolean localVideoPublish;
    public final ArrayList<Runnable> pendingTaskForRtcEngine;
    public final ArrayList<String> publishScreenMembers;
    public String rtcAppId;
    public final Lazy rtcConfig$delegate;
    public final Lazy runtimeParameter$delegate;
    public final Lazy scenarioConfig$delegate;
    public Function2<? super String, ? super String, Unit> sendMsgInterceptor;
    public final ArrayList<String> speakerMembers;
    public final ArrayList<String> startAudioCaptureMembers;
    public final ArrayList<String> startAudioPublishMembers;
    public final ArrayList<String> startVideoCaptureMembers;
    public final ArrayList<String> startVideoPublishMembers;
    public final ArrayList<String> videoMembers;

    public static final class Companion {
    }

    public final boolean hasAudioFromType(int i) {
        return i == 3 || i == 1;
    }

    public final boolean hasVideoFromType(int i) {
        return i == 3 || i == 2;
    }

    public final boolean isInRtcRoom() {
        return this.inRtcRoom;
    }

    public final void sendRoomTokenWillExpire() {
        sendMsg("onRoomTokenWillExpire", null);
    }

    private final JSONArray getRuntimeParameter() {
        return (JSONArray) this.runtimeParameter$delegate.getValue();
    }

    private final JSONArray getScenarioConfig() {
        return (JSONArray) this.scenarioConfig$delegate.getValue();
    }

    public final JSONObject getRtcConfig() {
        return (JSONObject) this.rtcConfig$delegate.getValue();
    }

    private final boolean checkHasCameraPermission() {
        return ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.CAMERA);
    }

    private final boolean checkHasMicrophonePermission() {
        return ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.RECORD_AUDIO);
    }

    private final boolean checkHasScreenRecordPermission() {
        return ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.SCREEN_RECORD);
    }

    private final void processPendingTaskWhenReady() {
        Iterator<Runnable> it = this.pendingTaskForRtcEngine.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.pendingTaskForRtcEngine.clear();
    }

    private final void sendChatSpeakersChanged() {
        JSONArray jSONArray = new JSONArray((Collection) this.speakerMembers);
        C1796110wjO c1796110wjO = new C1796110wjO();
        c1796110wjO.LIZ.put("userIdList", jSONArray);
        sendMsg("onRtcChatSpeakersChanged", new BdpCpApiInvokeParam(c1796110wjO.LIZ).toJson().toJson());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, inRtcRoom = ");
        sb.append(this.inRtcRoom);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        release();
    }

    public final void stopPublishScreen() {
        BdpLogger.i("MiniAppRtc", "stopPublishScreen");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            iBdpRtcVideo.stopScreenCapture();
        }
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            iBdpRtcRoom.unPublishScreen(2);
        }
        if (CollectionsKt___CollectionsKt.contains(this.publishScreenMembers, this.curUser)) {
            TypeIntrinsics.asMutableCollection(this.publishScreenMembers).remove(this.curUser);
            sendPublishScreenMembersChanged();
        }
    }

    private final void sendVideoMembersChanged() {
        JSONArray jSONArray = new JSONArray((Collection) this.videoMembers);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendVideoMembersChanged: ");
        sb.append(jSONArray);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        C1796150wjS c1796150wjS = new C1796150wjS();
        c1796150wjS.LIZ.put("userIdList", jSONArray);
        sendMsg("onRtcVideoMembersChanged", new BdpCpApiInvokeParam(c1796150wjS.LIZ).toJson().toJson());
    }

    public final void release() {
        BdpLogger.i("MiniAppRtc", BuildConfig.BUILD_TYPE);
        String str = this.curRoomId;
        if (str == null) {
            str = "";
        }
        exitRoom(str, null);
        String str2 = this.curUser;
        if (str2 != null) {
            doOnLocalUserLeave(str2);
        }
        stopAudioCapture(null);
        stopVideoCapture(null);
        this.inRtcRoom = false;
        this.curRoomId = "";
        this.curUser = "";
        this.rtcAppId = "";
        this.chatMembers.clear();
        this.videoMembers.clear();
        this.speakerMembers.clear();
        this.publishScreenMembers.clear();
        this.startVideoCaptureMembers.clear();
        this.startVideoPublishMembers.clear();
        this.startAudioCaptureMembers.clear();
        this.startAudioPublishMembers.clear();
        this.isRtcEngineCreating = false;
        this.pendingTaskForRtcEngine.clear();
        this.joinRoomListener = null;
        this.localVideoBackgroundPause = false;
        this.localVideoOpen = false;
        this.localAudioOpen = false;
        this.bdpRtcVideo = null;
        if (this.bdpRtcRoom != null) {
            ((BdpRtcService) BdpManager.getInst().getService(BdpRtcService.class)).releaseRtcVideo();
        }
        this.bdpRtcRoom = null;
        this.sendMsgInterceptor = null;
    }

    public final void sendChatMembersChanged() {
        JSONArray jSONArray = new JSONArray((Collection) this.chatMembers);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendChatMembersChanged：");
        sb.append(jSONArray);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        C1796150wjS c1796150wjS = new C1796150wjS();
        c1796150wjS.LIZ.put("userIdList", jSONArray);
        sendMsg("onRtcChatMembersChanged", new BdpCpApiInvokeParam(c1796150wjS.LIZ).toJson().toJson());
    }

    public final void sendPublishScreenMembersChanged() {
        JSONArray jSONArray = new JSONArray((Collection) this.publishScreenMembers);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPublishScreenMembersChanged: ");
        sb.append(jSONArray);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        C1796130wjQ c1796130wjQ = new C1796130wjQ();
        c1796130wjQ.LIZ.put("userIdList", jSONArray);
        sendMsg("onRtcPublishScreenMembersChanged", new BdpCpApiInvokeParam(c1796130wjQ.LIZ).toJson().toJson());
    }

    private final void initConfig() {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String strOptString2;
        Integer numValueOf;
        int length = getScenarioConfig().length();
        int i = 0;
        while (true) {
            jSONObjectOptJSONObject = null;
            if (i >= length) {
                break;
            }
            JSONObject jSONObjectOptJSONObject2 = getScenarioConfig().optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null) {
                strOptString2 = jSONObjectOptJSONObject2.optString(Settings.RtcRoomConfig.APP_ID.toString());
            } else {
                strOptString2 = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(strOptString2, getAppContext().getAppInfo().getAppId(), false, 2, null)) {
                IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
                if (iBdpRtcVideo != null) {
                    if (jSONObjectOptJSONObject2 != null) {
                        numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt(Settings.RtcRoomConfig.TYPE.toString()));
                    } else {
                        numValueOf = null;
                    }
                    iBdpRtcVideo.setAudioScenario(numValueOf);
                }
            } else {
                i++;
            }
        }
        int length2 = getRuntimeParameter().length();
        for (int i2 = 0; i2 < length2; i2++) {
            JSONObject jSONObjectOptJSONObject3 = getRuntimeParameter().optJSONObject(i2);
            if (jSONObjectOptJSONObject3 != null) {
                strOptString = jSONObjectOptJSONObject3.optString(Settings.RtcRoomConfig.APP_ID.toString());
            } else {
                strOptString = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(strOptString, getAppContext().getAppInfo().getAppId(), false, 2, null)) {
                IBdpRtcVideo iBdpRtcVideo2 = this.bdpRtcVideo;
                if (iBdpRtcVideo2 != null) {
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(Settings.RtcRoomConfig.PARAMS.toString());
                    }
                    iBdpRtcVideo2.setRuntimeParameters(jSONObjectOptJSONObject);
                    return;
                }
                return;
            }
        }
    }

    public final void addPendingTaskForRtcEngine(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.pendingTaskForRtcEngine.add(task);
    }

    public final void startPublishScreen(RtcOperateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpLogger.i("MiniAppRtc", "startPublishScreen");
        tryStartAndPublishScreenCapture(listener);
    }

    public final void tryCheckAndDoAudioMembersRemove(String str) {
        if (this.speakerMembers.contains(str)) {
            this.speakerMembers.remove(str);
            sendChatSpeakersChanged();
        }
    }

    public final void tryCheckAndDoVideoMembersRemove(String str) {
        if (this.videoMembers.contains(str)) {
            this.videoMembers.remove(str);
            sendVideoMembersChanged();
        }
    }

    private final void tryStartAndPublishScreenCapture(final RtcOperateListener rtcOperateListener) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.SCREEN_RECORD);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, null), new AppAuthorizeCallback() { // from class: com.tt.miniapp.rtc.MiniAppRtcService.tryStartAndPublishScreenCapture.1
            public static Intent com_tt_miniapp_rtc_MiniAppRtcService$tryStartAndPublishScreenCapture$1_1367631931_android_media_projection_MediaProjectionManager_createScreenCaptureIntent(MediaProjectionManager mediaProjectionManager) {
                if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager)) {
                    return mediaProjectionManager.createScreenCaptureIntent();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager, objArr)) {
                    return mediaProjectionManager.createScreenCaptureIntent();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/content/Intent;");
                extraInfo.setHashTokenValue(1367631931);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102100, "android/media/projection/MediaProjectionManager", "createScreenCaptureIntent", mediaProjectionManager, objArr, "android.content.Intent", extraInfo);
                return resultPreInvoke.isIntercept() ? (Intent) resultPreInvoke.getReturnValue() : mediaProjectionManager.createScreenCaptureIntent();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request screen record permission failed");
                RtcOperateListener rtcOperateListener2 = rtcOperateListener;
                if (rtcOperateListener2 != null) {
                    rtcOperateListener2.onFail(1000, "auth fail");
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpLogger.i("AppAuthorizeCallback", "request screen record permission onDenied");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    RtcOperateListener rtcOperateListener2 = rtcOperateListener;
                    if (rtcOperateListener2 != null) {
                        rtcOperateListener2.onCommonError(ResultType.ERROR_USER_AUTH_DENY);
                        return;
                    }
                    return;
                }
                RtcOperateListener rtcOperateListener3 = rtcOperateListener;
                if (rtcOperateListener3 == null) {
                    return;
                }
                rtcOperateListener3.onCommonError(ResultType.ERROR_SYSTEM_AUTH_DENY);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("AppAuthorizeCallback", "request screen record permission success, do start and publish screen");
                }
                final Activity currentActivity = MiniAppRtcService.this.getAppContext().getCurrentActivity();
                if (currentActivity == null) {
                    return;
                }
                Object systemService = currentActivity.getSystemService("media_projection");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                BdpActivityResultRequest bdpActivityResultRequest = new BdpActivityResultRequest(currentActivity);
                Intent intentCom_tt_miniapp_rtc_MiniAppRtcService$tryStartAndPublishScreenCapture$1_1367631931_android_media_projection_MediaProjectionManager_createScreenCaptureIntent = com_tt_miniapp_rtc_MiniAppRtcService$tryStartAndPublishScreenCapture$1_1367631931_android_media_projection_MediaProjectionManager_createScreenCaptureIntent((MediaProjectionManager) systemService);
                final MiniAppRtcService miniAppRtcService = MiniAppRtcService.this;
                final RtcOperateListener rtcOperateListener2 = rtcOperateListener;
                bdpActivityResultRequest.startForResult(intentCom_tt_miniapp_rtc_MiniAppRtcService$tryStartAndPublishScreenCapture$1_1367631931_android_media_projection_MediaProjectionManager_createScreenCaptureIntent, 1111, new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.rtc.MiniAppRtcService$tryStartAndPublishScreenCapture$1$onGranted$1
                    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                    public final void onActivityResult(int i, int i2, Intent intent) {
                        BdpRtcService bdpRtcService;
                        if (i == 1111) {
                            if (i2 == -1 && Build.VERSION.SDK_INT > 28 && (bdpRtcService = (BdpRtcService) BdpManager.getInst().getService(BdpRtcService.class)) != null) {
                                bdpRtcService.startRtcScreenCaptureService(currentActivity, intent);
                            }
                            IBdpRtcVideo iBdpRtcVideo = miniAppRtcService.bdpRtcVideo;
                            if (iBdpRtcVideo != null) {
                                iBdpRtcVideo.startScreenCapture(intent);
                            }
                            IBdpRtcRoom iBdpRtcRoom = miniAppRtcService.bdpRtcRoom;
                            if (iBdpRtcRoom != null) {
                                iBdpRtcRoom.publishScreen(2);
                            }
                            String str = miniAppRtcService.curUser;
                            if (str != null) {
                                MiniAppRtcService miniAppRtcService2 = miniAppRtcService;
                                if (!miniAppRtcService2.publishScreenMembers.contains(str)) {
                                    miniAppRtcService2.publishScreenMembers.add(str);
                                    miniAppRtcService2.sendPublishScreenMembersChanged();
                                }
                            }
                            RtcOperateListener rtcOperateListener3 = rtcOperateListener2;
                            if (rtcOperateListener3 != null) {
                                rtcOperateListener3.onSuccess();
                            }
                        }
                    }
                });
            }
        }, null);
    }

    public final void startAudioCapture(RtcOperateListener rtcOperateListener) {
        Integer numValueOf;
        BdpLogger.i("MiniAppRtc", "startAudioCapture");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.startAudioCapture());
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, rtcOperateListener, false, new ALambdaS560S0200000_35(this, rtcOperateListener, 81), null);
    }

    public final void startVideoCapture(RtcOperateListener rtcOperateListener) {
        Integer numValueOf;
        BdpLogger.i("MiniAppRtc", "startVideoCapture");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.startVideoCapture());
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, rtcOperateListener, false, new ALambdaS560S0200000_35(this, rtcOperateListener, 82), null);
    }

    public final void stopAudioCapture(RtcOperateListener rtcOperateListener) {
        Integer numValueOf;
        BdpLogger.i("MiniAppRtc", "stopAudioCapture");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.stopAudioCapture());
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, rtcOperateListener, false, new ALambdaS560S0200000_35(this, rtcOperateListener, 83), null);
    }

    public final void stopVideoCapture(RtcOperateListener rtcOperateListener) {
        Integer numValueOf;
        BdpLogger.i("MiniAppRtc", "stopVideoCapture");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.stopVideoCapture());
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, rtcOperateListener, false, new ALambdaS560S0200000_35(this, rtcOperateListener, 84), null);
    }

    public final void tryCheckAndDoAudioMembersAdd(String str) {
        if (this.startAudioCaptureMembers.contains(str) && this.startAudioPublishMembers.contains(str) && !this.speakerMembers.contains(str)) {
            this.speakerMembers.add(str);
            sendChatSpeakersChanged();
        }
    }

    public final void tryCheckAndDoVideoMembersAdd(String str) {
        if (this.startVideoCaptureMembers.contains(str) && this.startVideoPublishMembers.contains(str) && !this.videoMembers.contains(str)) {
            this.videoMembers.add(str);
            sendVideoMembersChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppRtcService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.chatMembers = new ArrayList<>();
        this.videoMembers = new ArrayList<>();
        this.speakerMembers = new ArrayList<>();
        this.publishScreenMembers = new ArrayList<>();
        this.startVideoCaptureMembers = new ArrayList<>();
        this.startVideoPublishMembers = new ArrayList<>();
        this.startAudioCaptureMembers = new ArrayList<>();
        this.startAudioPublishMembers = new ArrayList<>();
        this.pendingTaskForRtcEngine = new ArrayList<>();
        this.rtcAppId = "";
        this.rtcConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(610));
        this.scenarioConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 428));
        this.runtimeParameter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 427));
    }

    public final void doOnLocalUserLeave(String str) {
        this.startVideoCaptureMembers.remove(str);
        this.startVideoPublishMembers.remove(str);
        this.startAudioCaptureMembers.remove(str);
        this.startAudioPublishMembers.remove(str);
        this.chatMembers.clear();
        sendChatMembersChanged();
        if (!this.videoMembers.isEmpty()) {
            this.videoMembers.clear();
            sendVideoMembersChanged();
        }
        if (!this.speakerMembers.isEmpty()) {
            this.speakerMembers.clear();
            sendChatSpeakersChanged();
        }
        if (!this.publishScreenMembers.isEmpty()) {
            this.publishScreenMembers.clear();
            sendPublishScreenMembersChanged();
        }
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            iBdpRtcRoom.clearRtcRoomEventHandler();
        }
        IBdpRtcRoom iBdpRtcRoom2 = this.bdpRtcRoom;
        if (iBdpRtcRoom2 != null) {
            iBdpRtcRoom2.destroy();
        }
    }

    public final void initOnLocalUserJoin(String str) {
        if (!this.chatMembers.contains(str)) {
            this.chatMembers.add(str);
            sendChatMembersChanged();
        }
        if (this.localVideoOpen && !this.startVideoCaptureMembers.contains(str)) {
            this.startVideoCaptureMembers.add(str);
        }
        Boolean bool = this.localVideoPublish;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && !this.startVideoPublishMembers.contains(str)) {
            this.startVideoPublishMembers.add(str);
        }
        if (this.localAudioOpen && !this.startAudioCaptureMembers.contains(str)) {
            this.startAudioCaptureMembers.add(str);
        }
        if (Intrinsics.areEqual(this.localAudioPublish, bool2) && !this.startAudioPublishMembers.contains(str)) {
            this.startAudioPublishMembers.add(str);
        }
        tryCheckAndDoVideoMembersAdd(str);
        tryCheckAndDoAudioMembersAdd(str);
    }

    public final synchronized BaseOperateResult createRtcContext(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean z = true;
        BdpLogger.i("MiniAppRtc", "trigger create rtc context");
        if (this.bdpRtcVideo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rtc has already created, previous appId:");
            sb.append(this.rtcAppId);
            sb.append(", currentAppId:");
            sb.append(appId);
            BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(this.rtcAppId, appId)) {
                return BaseOperateResult.Companion.createOK();
            }
            if (ComponentConfig.Companion.shouldIgnoreRepeatedlyCreateRtc(getAppContext().getAppInfo().getAppId())) {
                BdpLogger.i("MiniAppRtc", "ignore repeatedly create rtc");
                return BaseOperateResult.Companion.createOK();
            }
            BdpLogger.i("MiniAppRtc", "release previous rtc");
            release();
        }
        this.rtcAppId = appId;
        BdpRtcService bdpRtcService = (BdpRtcService) BdpManager.getInst().getService(BdpRtcService.class);
        if (bdpRtcService != null && bdpRtcService.isFeatureSupport()) {
            this.isRtcEngineCreating = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.device_id", BdpAppInfoUtil.getInstance().getDeviceId(appId));
            jSONObject.put("rtc.audio_mode_strategy", new JSONObject("{\"Default\":1,\"ChatRoom\":1,\"GameStreaming\":1,\"Chorus\":1}"));
            IBdpRtcVideo iBdpRtcVideoCreateRtcVideo = bdpRtcService.createRtcVideo(getAppContext().getApplicationContext(), appId, new IBdpRtcVideoEventHandler() { // from class: com.tt.miniapp.rtc.MiniAppRtcService.createRtcContext.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onFirstRemoteVideoFrameRendered(BdpRtcStreamInfo bdpRtcStreamInfo) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFirstRemoteVideoFrameRendered: ");
                        sb2.append(bdpRtcStreamInfo);
                        BdpLogger.d("MiniAppRtc", StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onNetworkTypeChanged(int i) {
                    if (DebugUtil.DEBUG) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onNetworkTypeChanged: ");
                        sb2.append(i);
                        BdpLogger.d("MiniAppRtc", StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onAudioRouteChanged(String route) {
                    Intrinsics.checkNotNullParameter(route, "route");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAudioRouteChanged: ");
                    sb2.append(route);
                    BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onFirstRemoteAudioFrame(BdpRtcStreamInfo bdpRtcStreamInfo) {
                    String uid;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFirstRemoteAudioFrameRendered: ");
                    sb2.append(bdpRtcStreamInfo);
                    BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                    if (bdpRtcStreamInfo != null && (uid = bdpRtcStreamInfo.getUid()) != null) {
                        if (!MiniAppRtcService.this.startAudioCaptureMembers.contains(uid)) {
                            MiniAppRtcService.this.startAudioCaptureMembers.add(uid);
                        }
                        if (!MiniAppRtcService.this.startAudioPublishMembers.contains(uid)) {
                            MiniAppRtcService.this.startAudioPublishMembers.add(uid);
                        }
                        MiniAppRtcService.this.tryCheckAndDoAudioMembersAdd(uid);
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onFirstRemoteVideoFrameDecoded(BdpRtcStreamInfo bdpRtcStreamInfo) {
                    String uid;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFirstRemoteVideoFrameDecoded: ");
                    sb2.append(bdpRtcStreamInfo);
                    BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                    if (bdpRtcStreamInfo != null && (uid = bdpRtcStreamInfo.getUid()) != null) {
                        if (bdpRtcStreamInfo.isScreen()) {
                            if (!MiniAppRtcService.this.publishScreenMembers.contains(uid)) {
                                MiniAppRtcService.this.publishScreenMembers.add(uid);
                                MiniAppRtcService.this.sendPublishScreenMembersChanged();
                                return;
                            }
                            return;
                        }
                        if (!MiniAppRtcService.this.startVideoCaptureMembers.contains(uid)) {
                            MiniAppRtcService.this.startVideoCaptureMembers.add(uid);
                        }
                        if (!MiniAppRtcService.this.startVideoPublishMembers.contains(uid)) {
                            MiniAppRtcService.this.startVideoPublishMembers.add(uid);
                        }
                        MiniAppRtcService.this.tryCheckAndDoVideoMembersAdd(uid);
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onUserAudioCaptureStateChanged(String str, String str2, boolean z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserAudioCaptureStateChanged, uid = ");
                    sb2.append(str2);
                    sb2.append(" , stateOn = ");
                    sb2.append(z2);
                    BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                    if (str2 == null) {
                        return;
                    }
                    if (z2) {
                        if (!MiniAppRtcService.this.startAudioCaptureMembers.contains(str2)) {
                            MiniAppRtcService.this.startAudioCaptureMembers.add(str2);
                            MiniAppRtcService.this.tryCheckAndDoAudioMembersAdd(str2);
                            return;
                        }
                        return;
                    }
                    MiniAppRtcService.this.startAudioCaptureMembers.remove(str2);
                    MiniAppRtcService.this.tryCheckAndDoAudioMembersRemove(str2);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler
                public void onUserVideoCaptureStateChanged(String str, String str2, boolean z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserVideoCaptureStateChanged, uid = ");
                    sb2.append(str2);
                    sb2.append(", stateOn = ");
                    sb2.append(z2);
                    BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                    if (str2 == null) {
                        return;
                    }
                    if (z2) {
                        if (!MiniAppRtcService.this.startVideoCaptureMembers.contains(str2)) {
                            MiniAppRtcService.this.startVideoCaptureMembers.add(str2);
                            MiniAppRtcService.this.tryCheckAndDoVideoMembersAdd(str2);
                            return;
                        }
                        return;
                    }
                    MiniAppRtcService.this.startVideoCaptureMembers.remove(str2);
                    MiniAppRtcService.this.tryCheckAndDoVideoMembersRemove(str2);
                }
            }, jSONObject);
            this.bdpRtcVideo = iBdpRtcVideoCreateRtcVideo;
            if (iBdpRtcVideoCreateRtcVideo == null) {
                BdpLogger.e("MiniAppRtc", "create rtc engine failed");
                release();
                return BaseOperateResult.Companion.createInternalError("create rtc engine failed");
            }
            bdpRtcService.subscribeRtcVideoRelease(new BdpRtcService.RtcVideoReleaseListener() { // from class: com.tt.miniapp.rtc.MiniAppRtcService.createRtcContext.2
                @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService.RtcVideoReleaseListener
                public final void onRelease(String str) {
                    if (Intrinsics.areEqual(MiniAppRtcService.this.rtcAppId, str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("miniapp ");
                        sb2.append(MiniAppRtcService.this.getAppContext().getAppInfo().getAppId());
                        sb2.append(" rtc service ");
                        sb2.append(str);
                        sb2.append(" lose focus on rtc engine");
                        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
                        MiniAppRtcService.this.release();
                    }
                }
            });
            this.isRtcEngineCreating = false;
            initConfig();
            processPendingTaskWhenReady();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createRtcRoomContext success, cost time = ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb2));
            return BaseOperateResult.Companion.createOK();
        }
        Object[] objArr = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("feature not support in current app, bdpRtcService is null = ");
        if (this.bdpRtcVideo != null) {
            z = false;
        }
        sb3.append(z);
        objArr[0] = StringBuilderCache.release(sb3);
        BdpLogger.e("MiniAppRtc", objArr);
        return BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null);
    }

    public final void setLocalVideoView(String uid, TextureView textureView) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            iBdpRtcVideo.setLocalVideoCanvas(uid, textureView, null);
        }
    }

    public final void setAnsMode(int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAnsMode, mode = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.setAnsMode(Integer.valueOf(i)));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, false, null, null);
    }

    public final void setAudioPlaybackDevice(int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioPlaybackDevice, type = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.setAudioPlaybackDevice(i));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, false, null, null);
    }

    public final void setUserVisibility(boolean z, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibility = ");
        sb.append(z);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.setUserVisibility(z));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, null, null);
    }

    public final void startPublishStream(int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPublishStream, streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.publishStream(i));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, new ALambdaS124S0201000_35(this, i, listener, 4), null);
    }

    public final void stopPublishStream(int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPublishStream, streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.unPublishStream(i));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, new ALambdaS124S0201000_35(this, i, listener, 5), null);
    }

    public final void subscribeScreen(String user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeScreen, uid = ");
        sb.append(user);
        sb.append(", streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            iBdpRtcRoom.subscribeScreen(user, i);
        }
    }

    public final void switchCamera(boolean z, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch camera, isBack = ");
        sb.append(z);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.switchCamera(z));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, false, null, null);
    }

    public final void unSubscribeScreen(String user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSubscribeScreen, uid = ");
        sb.append(user);
        sb.append(" , streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            iBdpRtcRoom.unSubscribeScreen(user, i);
        }
    }

    public final void updateToken(String token, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpLogger.i("MiniAppRtc", "updateToken");
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.updateToken(token));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, null, new ALambdaS866S0100000_35(listener, 429));
    }

    private final void sendChatInterrupted(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendChatInterrupted, errCode = ");
        sb.append(i);
        sb.append(" , errMsg = ");
        sb.append(str);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        C1796100wjN c1796100wjN = new C1796100wjN();
        c1796100wjN.LIZ.put("errNo", Integer.valueOf(i));
        c1796100wjN.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        sendMsg("onRtcChatInterrupted", new BdpCpApiInvokeParam(c1796100wjN.LIZ).toJson().toJson());
    }

    private final void sendMsg(String str, JSONObject jSONObject) {
        RenderType renderType;
        BaseRenderView currentPageRenderer = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (!((JscCoreService) getAppContext().getService(JscCoreService.class)).isLynxMergeRuntime()) {
            if (currentPageRenderer != null) {
                renderType = currentPageRenderer.getRenderType();
            } else {
                renderType = null;
            }
            if (renderType == RenderType.ANNIE) {
                BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                if (bdpAnnieContainerService != null) {
                    BdpAppContext appContext = getAppContext();
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(appContext, str, jSONObject);
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(str, String.valueOf(jSONObject));
    }

    public final void exitRoom(String roomId, RtcOperateListener rtcOperateListener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (!this.inRtcRoom) {
            BdpLogger.i("MiniAppRtc", "not in rtc room, not need call leave room");
            if (rtcOperateListener != null) {
                rtcOperateListener.onSuccess();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exit room, roomId =  ");
        sb.append(roomId);
        sb.append(" userId = ");
        sb.append(this.curUser);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.leaveRoom());
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, rtcOperateListener, false, null, null);
    }

    public final void onPermissionClose(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPermissionClose, isCamera = ");
        sb.append(z);
        sb.append(" isMicroPhone = ");
        sb.append(z2);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        String str = "";
        if (z && this.localVideoBackgroundPause) {
            this.localVideoBackgroundPause = false;
            String str2 = this.curRoomId;
            if (str2 == null) {
                str2 = "";
            }
            exitRoom(str2, null);
            BdpLogger.i("MiniAppRtc", "close camera permission , not resume video capture, exit room");
        }
        if (z2 && this.localAudioOpen) {
            stopAudioCapture(null);
            String str3 = this.curRoomId;
            if (str3 != null) {
                str = str3;
            }
            exitRoom(str, null);
            BdpLogger.i("MiniAppRtc", "close audio permission , stop audio capture, exit room");
        }
    }

    public final void sendNetworkQuality(BdpNetworkQualityStats bdpNetworkQualityStats, List<BdpNetworkQualityStats> list) {
        JSONArray jSONArray;
        JSONObject json = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BdpNetworkQualityStats) it.next()).toJSON());
            }
            jSONArray = new JSONArray((Collection) arrayList);
        } else {
            jSONArray = null;
        }
        C1796120wjP c1796120wjP = new C1796120wjP();
        if (bdpNetworkQualityStats != null) {
            json = bdpNetworkQualityStats.toJSON();
        }
        c1796120wjP.LIZ.put("localQuality", json);
        c1796120wjP.LIZ.put("remoteQualities", jSONArray);
        sendMsg("onRtcNetworkQuality", new BdpCpApiInvokeParam(c1796120wjP.LIZ).toJson().toJson());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        if (event == Lifecycle.Event.ON_STOP) {
            if (this.inRtcRoom && !TextUtils.isEmpty(this.curRoomId)) {
                String stopReason = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getStopReason();
                if (!Intrinsics.areEqual(stopReason, "click_close_btn") && !Intrinsics.areEqual(stopReason, "backpress")) {
                    BdpLogger.i("MiniAppRtc", "enter background, pause video capture");
                    if (this.localVideoOpen) {
                        stopVideoCapture(null);
                        this.localVideoBackgroundPause = true;
                        return;
                    }
                    return;
                }
                BdpLogger.i("MiniAppRtc", "user close ,exit room");
                String str = this.curRoomId;
                if (str == null) {
                    str = "";
                }
                exitRoom(str, null);
                sendChatInterrupted(21107, "exit room when back to background");
                return;
            }
            return;
        }
        if (event != Lifecycle.Event.ON_START || !this.inRtcRoom) {
            return;
        }
        if (this.localVideoBackgroundPause && !checkHasCameraPermission()) {
            BdpLogger.i("MiniAppRtc", "onStart,camera permission not granted");
            String str2 = this.curRoomId;
            Intrinsics.checkNotNull(str2);
            exitRoom(str2, null);
            sendStateChanged(new JSONObject(), 21105, "no camera permission");
            this.localVideoBackgroundPause = false;
            return;
        }
        if (this.localAudioOpen && !checkHasMicrophonePermission()) {
            BdpLogger.i("MiniAppRtc", "onStart,microphone permission not granted");
            String str3 = this.curRoomId;
            Intrinsics.checkNotNull(str3);
            exitRoom(str3, null);
            sendStateChanged(new JSONObject(), 21106, "no microphone permission");
            return;
        }
        if (!this.localVideoBackgroundPause) {
            return;
        }
        BdpLogger.i("MiniAppRtc", "onStart,resume video capture");
        startVideoCapture(null);
        this.localVideoBackgroundPause = false;
    }

    public final void setRemoteVideoView(String uid, TextureView textureView, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            String str = this.curRoomId;
            if (str == null) {
                str = "";
            }
            iBdpRtcVideo.setRemoteVideoCanvas(str, uid, textureView, z, null);
        }
    }

    public final void sendStateChanged(JSONObject jSONObject, int i, String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendStateChanged, data = ");
            sb.append(jSONObject);
            sb.append(", errCode = ");
            sb.append(i);
            sb.append(" , errMsg = ");
            sb.append(str);
            BdpLogger.d("MiniAppRtc", StringBuilderCache.release(sb));
        }
        C1796140wjR c1796140wjR = new C1796140wjR();
        c1796140wjR.LIZ.put("data", jSONObject);
        c1796140wjR.LIZ.put("errNo", Integer.valueOf(i));
        c1796140wjR.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        sendMsg("onRtcStateChanged", new BdpCpApiInvokeParam(c1796140wjR.LIZ).toJson().toJson());
    }

    public final void subscribeStream(String uid, int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeStream, uid = ");
        sb.append(uid);
        sb.append(", streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.subscribeStream(uid, i));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, null, null);
    }

    public final void unSubscribeStream(String uid, int i, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSubscribeStream,uid = ");
        sb.append(uid);
        sb.append(", streamType = ");
        sb.append(i);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcRoom iBdpRtcRoom = this.bdpRtcRoom;
        if (iBdpRtcRoom != null) {
            numValueOf = Integer.valueOf(iBdpRtcRoom.unSubscribeStream(uid, i));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, true, null, null);
    }

    public final void setVideoEncoderConfig(int i, int i2, int i3, RtcOperateListener listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoEncoderConfig, width = ");
        sb.append(i);
        sb.append(" height = ");
        sb.append(i2);
        sb.append(", frameRate = ");
        sb.append(i3);
        BdpLogger.i("MiniAppRtc", StringBuilderCache.release(sb));
        IBdpRtcVideo iBdpRtcVideo = this.bdpRtcVideo;
        if (iBdpRtcVideo != null) {
            numValueOf = Integer.valueOf(iBdpRtcVideo.setVideoEncoderConfig(i, i2, i3));
        } else {
            numValueOf = null;
        }
        checkContextAndDealWithOperateStatus(numValueOf, listener, false, null, null);
    }

    private final void checkContextAndDealWithOperateStatus(Integer num, RtcOperateListener rtcOperateListener, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        if (this.bdpRtcVideo == null) {
            BdpLogger.i("MiniAppRtc", "rtc not init, should create rtcContext first");
            if (rtcOperateListener != null) {
                rtcOperateListener.onFail(21110, "engine has been destroyed,please invoke tt.createRtcRoomContext create new engine");
                return;
            }
            return;
        }
        if (z && !this.inRtcRoom) {
            if (rtcOperateListener != null) {
                rtcOperateListener.onFail(21113, "please join room first");
            }
            BdpLogger.i("MiniAppRtc", "not in rtc room, need to join room first");
            return;
        }
        if (num != null && num.intValue() == 0) {
            if (function0 != null) {
                function0.invoke();
                return;
            } else {
                if (rtcOperateListener == null) {
                    return;
                }
                rtcOperateListener.onSuccess();
                return;
            }
        }
        if (function02 != null) {
            function02.invoke();
        } else {
            if (rtcOperateListener == null) {
                return;
            }
            rtcOperateListener.onFail(21112, String.valueOf(num));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void joinRoom(java.lang.String r13, java.lang.String r14, java.lang.String r15, boolean r16, boolean r17, com.tt.miniapp.rtc.RtcOperateListener r18) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.rtc.MiniAppRtcService.joinRoom(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, com.tt.miniapp.rtc.RtcOperateListener):void");
    }

    public final synchronized void joinRoom(boolean z, final String token, final String roomId, final String uid, final boolean z2, final boolean z3, final RtcOperateListener rtcOperateListener) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.isRtcEngineCreating && z) {
            BdpLogger.i("MiniAppRtc", "rtc engine is creating, wait for engine ready");
            this.pendingTaskForRtcEngine.add(new Runnable() { // from class: com.tt.miniapp.rtc.MiniAppRtcService.joinRoom.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppRtcService.this.joinRoom(token, roomId, uid, z2, z3, rtcOperateListener);
                }
            });
        } else {
            joinRoom(token, roomId, uid, z2, z3, rtcOperateListener);
        }
    }
}
