package com.tt.miniapp.component.webcomponent.webVideo.video;

import X.AbstractC2223511Bta;
import X.C2223491BtY;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.IOnCastError;
import com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener;
import com.tt.miniapp.cast.SimpleOnConnStatusChanged;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.webcomponent.webVideo.WebVideoEventPublisher;
import com.tt.miniapp.component.webcomponent.webVideo.WebVideoEvents;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.view.webcore.NestWebView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OperateWebVideoApiHandler extends AbstractC2223511Bta {
    public final OperateWebVideoApiHandler$mCastConnListener$1 mCastConnListener;
    public final OperateWebVideoApiHandler$mCastError$1 mCastError;
    public C2223491BtY mParamParser;

    public final void onEvent(Event event) throws JSONException {
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        WebVideoEventPublisher webVideoEventPublisher = new WebVideoEventPublisher(context);
        JSONObject jSONObjectAddCommonParam = addCommonParam(event, this.mParamParser);
        if ((event instanceof WebVideoEvents.OnVideoError) || (event instanceof WebVideoEvents.OnInvokeWebVideoEvent) || (event instanceof WebVideoEvents.OnVideoCastingStateChange) || (event instanceof WebVideoEvents.OnCloseVideoCastingDeviceList)) {
            String name = event.getName();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAddCommonParam);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "paramJson.toString()");
            webVideoEventPublisher.publishEventToWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final long parseNumber2Long(Object obj) {
        if (obj instanceof Double) {
            return (long) ((Number) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        return -1000L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler$mCastError$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler$mCastConnListener$1] */
    public OperateWebVideoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.mCastError = new IOnCastError() { // from class: com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler$mCastError$1
            @Override // com.tt.miniapp.cast.IOnCastError
            public void onError(int i, int i2, String msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.this$0.onEvent(new WebVideoEvents.OnVideoError(msg));
            }
        };
        this.mCastConnListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler$mCastConnListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCompletion() throws JSONException {
                this.this$0.onEvent(new WebVideoEvents.OnInvokeWebVideoEvent("ended", null));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() throws JSONException {
                this.this$0.onEvent(new WebVideoEvents.OnInvokeWebVideoEvent("play", null));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPause() throws JSONException {
                long j;
                long j2 = 1000;
                long castPlayingProgress = ByteCastSourceManager.getCastPlayingProgress() / j2;
                CastInfo castInfo = ByteCastSourceManager.getCastInfo();
                if (castInfo != null) {
                    j = castInfo.totalDuration();
                } else {
                    j = 0;
                }
                OperateWebVideoApiHandler operateWebVideoApiHandler = this.this$0;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", castPlayingProgress);
                jSONObject.put("currentTime", j / j2);
                operateWebVideoApiHandler.onEvent(new WebVideoEvents.OnInvokeWebVideoEvent("pause", jSONObject));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onConnectionStateChanged(int i) throws JSONException {
                String str;
                if (i != 10003) {
                    if (i == 10005) {
                        str = "connected";
                    } else {
                        return;
                    }
                } else {
                    str = "connecting";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnectionStateChanged ----->>>> = ");
                sb.append(str);
                BdpLogger.d("video_OperateWebVideoApiHandler", StringBuilderCache.release(sb));
                this.this$0.onEvent(new WebVideoEvents.OnVideoCastingStateChange(str, ByteCastSourceManager.getCastPlayingProgress() / 1000, ByteCastSourceManager.getCastPlayingDeviceName()));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) throws JSONException {
                long j3 = 1000;
                long j4 = j / j3;
                OperateWebVideoApiHandler operateWebVideoApiHandler = this.this$0;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j2 / j3);
                jSONObject.put("currentTime", j4);
                operateWebVideoApiHandler.onEvent(new WebVideoEvents.OnInvokeWebVideoEvent("timeupdate", jSONObject));
                String castPlayingDeviceName = ByteCastSourceManager.getCastPlayingDeviceName();
                if (ByteCastSourceManager.INSTANCE.getCurConnState() == 10005) {
                    this.this$0.onEvent(new WebVideoEvents.OnVideoCastingStateChange("connected", j4, castPlayingDeviceName));
                }
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onSeekComplete(long j, long j2) throws JSONException {
                OperateWebVideoApiHandler operateWebVideoApiHandler = this.this$0;
                JSONObject jSONObject = new JSONObject();
                long j3 = 1000;
                jSONObject.put("duration", j2 / j3);
                jSONObject.put("currentTime", j / j3);
                operateWebVideoApiHandler.onEvent(new WebVideoEvents.OnInvokeWebVideoEvent("seekcomplete", jSONObject));
            }
        };
    }

    private final JSONObject addCommonParam(Event event, C2223491BtY c2223491BtY) throws JSONException {
        if (c2223491BtY == null) {
            return event.toJson(new JSONObject());
        }
        JSONObject json = event.toJson(new JSONObject());
        json.put("videoId", c2223491BtY.LIZIZ);
        return json;
    }

    @Override // X.AbstractC2223511Bta
    public void handleApi(final C2223491BtY paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("video_OperateWebVideoApiHandler", apiInvokeInfo.getJsonParams().toString());
        this.mParamParser = paramParser;
        final String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.videoId");
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // java.lang.Runnable
            public final void run() {
                Long l;
                long jLongValue;
                boolean zIsFullScreen;
                VideoFullScreenHelper videoFullScreenHelper;
                try {
                    String str2 = paramParser.LIZJ;
                    long jLongValue2 = 0;
                    switch (str2.hashCode()) {
                        case -1774147663:
                            if (str2.equals("searchCastingDevice")) {
                                C2223491BtY c2223491BtY = paramParser;
                                String str3 = c2223491BtY.LIZLLL;
                                long number2Long = this.parseNumber2Long(c2223491BtY.LJ);
                                long number2Long2 = this.parseNumber2Long(paramParser.LJFF);
                                if (number2Long != number2Long2) {
                                    jLongValue2 = number2Long;
                                }
                                BdpAppContext context = this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "context");
                                WebView currentWebView = ((MiniAppStatusService) context.getService(MiniAppStatusService.class)).getCurrentWebView();
                                if ((currentWebView instanceof NestWebView) && (videoFullScreenHelper = ((NestWebView) currentWebView).getVideoFullScreenHelper()) != null) {
                                    zIsFullScreen = videoFullScreenHelper.isFullScreen();
                                } else {
                                    zIsFullScreen = false;
                                }
                                CastInfo.Builder builder = new CastInfo.Builder();
                                builder.setCastVideoType(-103);
                                builder.setMediaType(0);
                                builder.setIsLocalFile(false);
                                builder.setVideoComponentID(str);
                                builder.setVideoUrl(str3);
                                long j = 1000;
                                builder.setStartCastProgress(jLongValue2 * j);
                                builder.setTotalDuration(number2Long2 * j);
                                final OperateWebVideoApiHandler operateWebVideoApiHandler = this;
                                IOnCastError iOnCastError = new IOnCastError() { // from class: com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler$handleApi$1$onCastError$1
                                    @Override // com.tt.miniapp.cast.IOnCastError
                                    public void onError(int i, int i2, String msg) throws JSONException {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        operateWebVideoApiHandler.onEvent(new WebVideoEvents.OnVideoError(msg));
                                    }
                                };
                                BdpAppContext context2 = this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                final OperateWebVideoApiHandler operateWebVideoApiHandler2 = this;
                                ByteCastSourceManager.showCastDeviceDialog(context2, zIsFullScreen, builder, true, new SimpleCastManagerDialogStateChangedListener() { // from class: com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler.handleApi.1.1
                                    @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
                                    public void onCastDevicesSelected(CastInfo castInfo) {
                                        Intrinsics.checkNotNullParameter(castInfo, "castInfo");
                                        super.onCastDevicesSelected(castInfo);
                                        ByteCastSourceManager.play();
                                    }

                                    @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
                                    public void onDialogDismiss(boolean z) throws JSONException {
                                        if (!z) {
                                            operateWebVideoApiHandler2.onEvent(new WebVideoEvents.OnCloseVideoCastingDeviceList());
                                        }
                                    }
                                }, iOnCastError, this.mCastConnListener);
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler3 = this;
                            String strGenerateIllegalParamExtraInfo = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler3.callbackInternalError(strGenerateIllegalParamExtraInfo);
                            break;
                        case -1246343211:
                            if (str2.equals("updateCastingUrl")) {
                                C2223491BtY c2223491BtY2 = paramParser;
                                String str4 = c2223491BtY2.LIZLLL;
                                Object obj = c2223491BtY2.LJ;
                                Long l2 = null;
                                if (obj instanceof Long) {
                                    l = (Long) obj;
                                } else {
                                    l = null;
                                }
                                Object obj2 = c2223491BtY2.LJFF;
                                if (obj2 instanceof Long) {
                                    l2 = (Long) obj2;
                                }
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    if (l == null) {
                                        jLongValue = 0;
                                    } else {
                                        jLongValue = l.longValue();
                                    }
                                    Long lValueOf = Long.valueOf(jLongValue * 1000);
                                    if (l2 != null) {
                                        jLongValue2 = l2.longValue();
                                    }
                                    ByteCastSourceManager.updateCastUrlAndPlay(str4, lValueOf, Long.valueOf(jLongValue2 * 1000));
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler32 = this;
                            String strGenerateIllegalParamExtraInfo2 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler32.callbackInternalError(strGenerateIllegalParamExtraInfo2);
                            break;
                        case -405069507:
                            if (str2.equals("disconnectCastingDevice")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.exit();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler322 = this;
                            String strGenerateIllegalParamExtraInfo22 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler322.callbackInternalError(strGenerateIllegalParamExtraInfo22);
                            break;
                        case 3443508:
                            if (str2.equals("play")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    if (ByteCastSourceManager.isPause()) {
                                        ByteCastSourceManager.resume();
                                    } else if (ByteCastSourceManager.isStop()) {
                                        ByteCastSourceManager.play(0L);
                                    } else {
                                        ByteCastSourceManager.play(ByteCastSourceManager.getCastPlayingProgress());
                                    }
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler3222 = this;
                            String strGenerateIllegalParamExtraInfo222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler3222.callbackInternalError(strGenerateIllegalParamExtraInfo222);
                            break;
                        case 3526264:
                            if (str2.equals("seek")) {
                                long number2Long3 = this.parseNumber2Long(paramParser.LJ);
                                if (number2Long3 <= -999) {
                                    OperateWebVideoApiHandler operateWebVideoApiHandler4 = this;
                                    String strGenerateIllegalParamExtraInfo3 = ApiCallResultHelper.generateIllegalParamExtraInfo("data");
                                    Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo3, "generateIllegalParamExtr…                        )");
                                    operateWebVideoApiHandler4.callbackInternalError(strGenerateIllegalParamExtraInfo3);
                                    break;
                                } else {
                                    if (ByteCastSourceManager.isCastReady(str)) {
                                        ByteCastSourceManager.seekTo(number2Long3 * 1000);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler32222 = this;
                            String strGenerateIllegalParamExtraInfo2222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler32222.callbackInternalError(strGenerateIllegalParamExtraInfo2222);
                            break;
                        case 3540994:
                            if (str2.equals("stop")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.seekTo(0L);
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler322222 = this;
                            String strGenerateIllegalParamExtraInfo22222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22222, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler322222.callbackInternalError(strGenerateIllegalParamExtraInfo22222);
                            break;
                        case 106440182:
                            if (str2.equals("pause")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.pause();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebVideoApiHandler operateWebVideoApiHandler3222222 = this;
                            String strGenerateIllegalParamExtraInfo222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222222, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler3222222.callbackInternalError(strGenerateIllegalParamExtraInfo222222);
                            break;
                        default:
                            OperateWebVideoApiHandler operateWebVideoApiHandler32222222 = this;
                            String strGenerateIllegalParamExtraInfo2222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222222, "generateIllegalParamExtr…                        )");
                            operateWebVideoApiHandler32222222.callbackInternalError(strGenerateIllegalParamExtraInfo2222222);
                            break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.webcomponent.webVideo.vi.OperateWebVideoApiHandler$handleApi$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    Object[] objArr = new Object[1];
                    String message = e.getMessage();
                    String str5 = "";
                    if (message == null) {
                        message = "";
                    }
                    objArr[0] = message;
                    DebugUtil.logOrThrow("video_OperateWebVideoApiHandler", objArr);
                    OperateWebVideoApiHandler operateWebVideoApiHandler5 = this;
                    String message2 = e.getMessage();
                    if (message2 != null) {
                        str5 = message2;
                    }
                    operateWebVideoApiHandler5.callbackUnknownError(str5);
                }
            }
        });
    }
}
