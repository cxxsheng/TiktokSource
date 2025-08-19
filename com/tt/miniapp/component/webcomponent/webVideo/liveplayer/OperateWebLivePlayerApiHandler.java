package com.tt.miniapp.component.webcomponent.webVideo.liveplayer;

import X.AbstractC2223501BtZ;
import X.C2223481BtX;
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
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OperateWebLivePlayerApiHandler extends AbstractC2223501BtZ {
    public final OperateWebLivePlayerApiHandler$mCastConnListener$1 mCastConnListener;
    public final OperateWebLivePlayerApiHandler$mCastError$1 mCastError;
    public C2223481BtX mParamParser;

    public final void onPlayError(String str) throws JSONException {
        onEvent(new WebVideoEvents.OnLivePlayerError(str));
    }

    public final void onStateChangeEvent(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        onEvent(new WebVideoEvents.OnInvokeWebLivePlayerEvent(jSONObject));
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

    public final void onEvent(Event event) throws JSONException {
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        WebVideoEventPublisher webVideoEventPublisher = new WebVideoEventPublisher(context);
        JSONObject jSONObjectAddCommonParam = addCommonParam(event, this.mParamParser);
        if ((event instanceof WebVideoEvents.OnLivePlayerError) || (event instanceof WebVideoEvents.OnInvokeWebLivePlayerEvent) || (event instanceof WebVideoEvents.OnLivePlayerCastingStateChange) || (event instanceof WebVideoEvents.OnCloseLivePlayerCastingDeviceList)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent -------->>>>>>>> event.name = ");
            sb.append(event.getName());
            sb.append(", param = ");
            sb.append(jSONObjectAddCommonParam);
            BdpLogger.d("video_OperateWebLivePlayerApiHandler", StringBuilderCache.release(sb));
            String name = event.getName();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAddCommonParam);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "paramJson.toString()");
            webVideoEventPublisher.publishEventToWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler$mCastError$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler$mCastConnListener$1] */
    public OperateWebLivePlayerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.mCastError = new IOnCastError() { // from class: com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler$mCastError$1
            @Override // com.tt.miniapp.cast.IOnCastError
            public void onError(int i, int i2, String msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.this$0.onPlayError(msg);
            }
        };
        this.mCastConnListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler$mCastConnListener$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCompletion() throws JSONException {
                this.this$0.onStateChangeEvent(2006);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onLoading() throws JSONException {
                this.this$0.onStateChangeEvent(2007);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() throws JSONException {
                this.this$0.onStateChangeEvent(2004);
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
                this.this$0.onEvent(new WebVideoEvents.OnLivePlayerCastingStateChange(str, ByteCastSourceManager.getCastPlayingProgress() / 1000, ByteCastSourceManager.getCastPlayingDeviceName()));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) throws JSONException {
                this.this$0.onStateChangeEvent(2005);
            }
        };
    }

    private final JSONObject addCommonParam(Event event, C2223481BtX c2223481BtX) throws JSONException {
        if (c2223481BtX == null) {
            return event.toJson(new JSONObject());
        }
        JSONObject json = event.toJson(new JSONObject());
        json.put("livePlayerId", c2223481BtX.LIZIZ);
        return json;
    }

    @Override // X.AbstractC2223501BtZ
    public void handleApi(final C2223481BtX paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("video_OperateWebLivePlayerApiHandler", apiInvokeInfo.getJsonParams().toString());
        this.mParamParser = paramParser;
        final String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.livePlayerId");
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // java.lang.Runnable
            public final void run() {
                Long l;
                long jLongValue;
                Float f;
                float fFloatValue;
                boolean zIsFullScreen;
                VideoFullScreenHelper videoFullScreenHelper;
                Float f2;
                try {
                    String str2 = paramParser.LIZJ;
                    Long l2 = null;
                    switch (str2.hashCode()) {
                        case -1774147663:
                            if (str2.equals("searchCastingDevice")) {
                                C2223481BtX c2223481BtX = paramParser;
                                String str3 = c2223481BtX.LIZLLL;
                                Object obj = c2223481BtX.LJ;
                                if (obj instanceof Float) {
                                    f = (Float) obj;
                                } else {
                                    f = null;
                                }
                                float fFloatValue2 = 0.0f;
                                if (f == null) {
                                    fFloatValue = 0.0f;
                                } else {
                                    fFloatValue = f.floatValue();
                                }
                                Object obj2 = paramParser.LJFF;
                                if ((obj2 instanceof Float) && (f2 = (Float) obj2) != null) {
                                    fFloatValue2 = f2.floatValue();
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
                                builder.setCastVideoType(-104);
                                builder.setMediaType(0);
                                builder.setIsLocalFile(false);
                                builder.setVideoComponentID(str);
                                builder.setVideoUrl(str3);
                                float f3 = 1000;
                                builder.setStartCastProgress(MathKt__MathJVMKt.roundToLong(fFloatValue * f3));
                                builder.setTotalDuration(MathKt__MathJVMKt.roundToLong(fFloatValue2 * f3));
                                final OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler = this;
                                SimpleCastManagerDialogStateChangedListener simpleCastManagerDialogStateChangedListener = new SimpleCastManagerDialogStateChangedListener() { // from class: com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler.handleApi.1.1
                                    @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
                                    public void onCastDevicesSelected(CastInfo castInfo) {
                                        Intrinsics.checkNotNullParameter(castInfo, "castInfo");
                                        ByteCastSourceManager.play();
                                    }

                                    @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
                                    public void onDialogDismiss(boolean z) throws JSONException {
                                        if (!z) {
                                            operateWebLivePlayerApiHandler.onEvent(new WebVideoEvents.OnCloseLivePlayerCastingDeviceList());
                                        }
                                    }
                                };
                                OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler2 = this;
                                ByteCastSourceManager.showCastDeviceDialog(context, zIsFullScreen, builder, true, simpleCastManagerDialogStateChangedListener, operateWebLivePlayerApiHandler2.mCastError, operateWebLivePlayerApiHandler2.mCastConnListener);
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler3 = this;
                            String strGenerateIllegalParamExtraInfo = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler3.callbackInternalError(strGenerateIllegalParamExtraInfo);
                            break;
                        case -1246343211:
                            if (str2.equals("updateCastingUrl")) {
                                C2223481BtX c2223481BtX2 = paramParser;
                                String str4 = c2223481BtX2.LIZLLL;
                                Object obj3 = c2223481BtX2.LJ;
                                if (obj3 instanceof Long) {
                                    l = (Long) obj3;
                                } else {
                                    l = null;
                                }
                                Object obj4 = c2223481BtX2.LJFF;
                                if (obj4 instanceof Long) {
                                    l2 = (Long) obj4;
                                }
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    long jLongValue2 = 0;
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
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler32 = this;
                            String strGenerateIllegalParamExtraInfo2 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler32.callbackInternalError(strGenerateIllegalParamExtraInfo2);
                            break;
                        case -934426579:
                            if (str2.equals("resume")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.resume();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler322 = this;
                            String strGenerateIllegalParamExtraInfo22 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler322.callbackInternalError(strGenerateIllegalParamExtraInfo22);
                            break;
                        case -405069507:
                            if (str2.equals("disconnectCastingDevice")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.exit();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler3222 = this;
                            String strGenerateIllegalParamExtraInfo222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler3222.callbackInternalError(strGenerateIllegalParamExtraInfo222);
                            break;
                        case 3443508:
                            if (str2.equals("play")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.play();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler32222 = this;
                            String strGenerateIllegalParamExtraInfo2222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler32222.callbackInternalError(strGenerateIllegalParamExtraInfo2222);
                            break;
                        case 3526264:
                            if (str2.equals("seek")) {
                                long number2Long = this.parseNumber2Long(paramParser.LJ);
                                if (number2Long <= -999) {
                                    OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler4 = this;
                                    String strGenerateIllegalParamExtraInfo3 = ApiCallResultHelper.generateIllegalParamExtraInfo("data");
                                    Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo3, "generateIllegalParamExtr…                        )");
                                    operateWebLivePlayerApiHandler4.callbackInternalError(strGenerateIllegalParamExtraInfo3);
                                    break;
                                } else {
                                    if (ByteCastSourceManager.isCastReady(str)) {
                                        ByteCastSourceManager.seekTo(number2Long);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler322222 = this;
                            String strGenerateIllegalParamExtraInfo22222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler322222.callbackInternalError(strGenerateIllegalParamExtraInfo22222);
                            break;
                        case 3540994:
                            if (str2.equals("stop")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.pause();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler3222222 = this;
                            String strGenerateIllegalParamExtraInfo222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo222222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler3222222.callbackInternalError(strGenerateIllegalParamExtraInfo222222);
                            break;
                        case 106440182:
                            if (str2.equals("pause")) {
                                if (ByteCastSourceManager.isCastReady(str)) {
                                    ByteCastSourceManager.pause();
                                }
                                this.callbackOk();
                                break;
                            }
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler32222222 = this;
                            String strGenerateIllegalParamExtraInfo2222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo2222222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler32222222.callbackInternalError(strGenerateIllegalParamExtraInfo2222222);
                            break;
                        default:
                            OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler322222222 = this;
                            String strGenerateIllegalParamExtraInfo22222222 = ApiCallResultHelper.generateIllegalParamExtraInfo("type");
                            Intrinsics.checkNotNullExpressionValue(strGenerateIllegalParamExtraInfo22222222, "generateIllegalParamExtr…                        )");
                            operateWebLivePlayerApiHandler322222222.callbackInternalError(strGenerateIllegalParamExtraInfo22222222);
                            break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.webcomponent.webVideo.liv16.OperateWebLivePlayerApiHandler$handleApi$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    Object[] objArr = new Object[1];
                    String message = e.getMessage();
                    String str5 = "";
                    if (message == null) {
                        message = "";
                    }
                    objArr[0] = message;
                    DebugUtil.logOrThrow("video_OperateWebLivePlayerApiHandler", objArr);
                    OperateWebLivePlayerApiHandler operateWebLivePlayerApiHandler5 = this;
                    String message2 = e.getMessage();
                    if (message2 != null) {
                        str5 = message2;
                    }
                    operateWebLivePlayerApiHandler5.callbackUnknownError(str5);
                }
            }
        });
    }
}
