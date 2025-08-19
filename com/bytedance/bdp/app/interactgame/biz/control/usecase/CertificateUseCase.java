package com.bytedance.bdp.app.interactgame.biz.control.usecase;

import X.AbstractC13457058i;
import X.C0BL2;
import X.C0BL7;
import X.C0BL8;
import X.C0BLB;
import X.C480480Im3;
import X.C480490Im4;
import X.C480650ImK;
import X.C480700ImP;
import X.InterfaceC480660ImL;
import X.InterfaceC480680ImN;
import X.InterfaceC480730ImS;
import X.ViewOnClickListenerC13456058h;
import android.app.Application;
import android.net.Uri;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.bdp.app.interactgame.biz.control.dialog.CertificateGuideDialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ChannelUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CertificateUseCase implements InterfaceC480660ImL {
    public final BdpAppContext LIZ;
    public final InterfaceC480730ImS LIZIZ;
    public final InteractControlViewManager LIZJ;
    public final InterfaceC480680ImN LIZLLL;
    public final Lazy LJ;

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0ImJ] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0Im7] */
    public final void LIZIZ() {
        BdpLogger.i("InteractControl-Certificate", "certificate complete");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        chainCreate.map(new ALambdaS948S0100000_11(this, 11)).start();
        BdpLogger.i("InteractControl-Certificate", "re-request independent start");
        this.LIZLLL.LIZ();
        String appId = this.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final C480480Im3 c480480Im3 = new C480480Im3(appId);
        final ?? r4 = new Object() { // from class: X.0Im7
        };
        final ?? r3 = new RequestCallback<C480490Im4>(this) { // from class: X.0ImJ
            {
                Intrinsics.checkNotNullParameter(this, "instance");
                new WeakReference(this);
            }

            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C480490Im4> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.data != null) {
                    BdpLogger.i("InteractControl-Certificate", "notify complete certificate success");
                } else {
                    ErrorInfo errorInfo = result.errInfo;
                    BdpLogger.i("InteractControl-Certificate", "notify complete certificate fail", ", errCode=", Integer.valueOf(result.errInfo.errCode), ", msg=", errorInfo.msg, ", tr=", errorInfo.tr);
                }
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("notifyUserEvent");
        c480480Im3.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Im2
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C480490Im4> netResult;
                HashMap map;
                String str;
                try {
                    getClass();
                    getHostUrl("notifyUserEvent");
                    getClass();
                    stageStartUp(reqInfoCollect, "https://webcast-open.amemv.com", "/webcast/game_openapi/notify/user_event/");
                    getClass();
                    map = new HashMap();
                    str = ((C480480Im3) c480480Im3).LIZ;
                } finally {
                    try {
                        stageFinish(reqInfoCollect, netResult, "");
                        r3.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                if (str.length() == 0) {
                    throw new ReqParamError("app_id is empty!");
                }
                map.put(Constants.APP_ID, str);
                String str2 = ((C480480Im3) c480480Im3).LIZIZ;
                if (str2.length() == 0) {
                    throw new ReqParamError("user_event is empty!");
                }
                map.put("user_event", str2);
                getClass();
                Uri.Builder builderPath = Uri.parse("https://webcast-open.amemv.com").buildUpon().path("/webcast/game_openapi/notify/user_event/");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.setNeedAddCommonParam(true);
                getClass();
                bdpRequest.setConnectTimeOut(6000L);
                bdpRequest.setWriteTimeOut(6000L);
                bdpRequest.setReadTimeOut(6000L);
                AbstractC480500Im5 abstractC480500Im5 = c480480Im3;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                abstractC480500Im5.getClass();
                stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = doRequest("notifyUserEvent", bdpRequest);
                stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    final JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    Object obj = new Object(jSONObject) { // from class: X.0Im4
                        public static final /* synthetic */ int LIZ = 0;

                        {
                            Intrinsics.checkNotNullParameter(jSONObject, "_rawJson_");
                        }
                    };
                    if (jSONObject.has("data")) {
                        JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                    }
                    AbstractC480500Im5 abstractC480500Im52 = c480480Im3;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    abstractC480500Im52.getClass();
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(obj, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    AbstractC480500Im5 abstractC480500Im53 = c480480Im3;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), abstractC480500Im53.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                stageFinish(reqInfoCollect, netResult, "");
                r3.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = c480480Im3.buildTask("notifyUserEvent");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    @Override // X.InterfaceC480660ImL
    public final void LIZ(C480700ImP info) {
        C0BL8 c0bl8;
        Intrinsics.checkNotNullParameter(info, "info");
        int i = info.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown status=");
                    sb.append(info.LIZ);
                    sb.append(", close app");
                    BdpLogger.i("InteractControl-Certificate", StringBuilderCache.release(sb));
                    if (ChannelUtil.isLocalTest()) {
                        ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
                        Application applicationContext = this.LIZ.getApplicationContext();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Independent start数据无效，status=");
                        sb2.append(info.LIZ);
                        globalInstance.showToast(applicationContext, StringBuilderCache.release(sb2));
                    }
                    this.LIZIZ.closeApp();
                    return;
                }
                InteractControlViewManager interactControlViewManager = this.LIZJ;
                C0BL7 c0bl7 = new C0BL7();
                c0bl7.LIZJ = new ALambdaS948S0100000_11(this, 14);
                interactControlViewManager.LIZIZ(c0bl7);
                return;
            }
            String imgUrl = info.LIZJ.LIZJ;
            boolean zIsLandScape = this.LIZ.getAppInfo().isLandScape();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("need certificate, marketing image url=");
            sb3.append(imgUrl);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", isLandscape=");
            sb4.append(zIsLandScape);
            BdpLogger.i("InteractControl-Certificate", StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
            InteractControlViewManager interactControlViewManager2 = this.LIZJ;
            if (imgUrl != null && imgUrl.length() != 0) {
                InteractControlViewManager.CertificateGuideDialogType certificateGuideDialogType = InteractControlViewManager.CertificateGuideDialogType.WITH_MARKETING;
                Intrinsics.checkNotNullExpressionValue(imgUrl, "imgUrl");
                c0bl8 = new C0BL8(certificateGuideDialogType, zIsLandScape, imgUrl);
            } else {
                c0bl8 = new C0BL8(InteractControlViewManager.CertificateGuideDialogType.DEFAULT, false, "");
            }
            c0bl8.LIZIZ = new ALambdaS948S0100000_11(this, 12);
            c0bl8.LIZJ = new ALambdaS948S0100000_11(this, 13);
            interactControlViewManager2.LIZIZ(c0bl8);
            return;
        }
        BdpLogger.i("InteractControl-Certificate", "has completed certificate, check anti-addiction status");
        AntiAddictionUseCase antiAddictionUseCase = (AntiAddictionUseCase) this.LJ.getValue();
        antiAddictionUseCase.getClass();
        int i2 = info.LIZJ.LIZIZ;
        if (i2 != 2) {
            if (i2 != 3) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("unknown status=");
                sb5.append(info.LIZJ.LIZIZ);
                BdpLogger.i("InteractControlAntiAddiction", StringBuilderCache.release(sb5));
                return;
            }
            BdpLogger.i("InteractControlAntiAddiction", "user is adult");
            return;
        }
        BdpLogger.i("InteractControlAntiAddiction", "user is under age, ready to request anti-addiction info");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.map(new ALambdaS948S0100000_11(antiAddictionUseCase, 9)).start();
    }

    public final void LIZJ(CertificateGuideDialog certificateGuideDialog, boolean z) {
        String str;
        String str2;
        AbstractC13457058i abstractC13457058i = certificateGuideDialog.LIZIZ;
        AbstractC13457058i abstractC13457058i2 = null;
        if (abstractC13457058i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            abstractC13457058i = null;
        }
        String str3 = "cancel";
        if (abstractC13457058i instanceof ViewOnClickListenerC13456058h) {
            if (!z) {
                str3 = "go_to_confirm";
            }
            C480650ImK.LIZ(this.LIZ.getAppInfo(), this.LIZ.getAppInfo().isLandScape(), str3, "original");
            return;
        }
        AbstractC13457058i abstractC13457058i3 = certificateGuideDialog.LIZIZ;
        if (abstractC13457058i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            abstractC13457058i3 = null;
        }
        if (!(abstractC13457058i3 instanceof ViewOnClickListenerC13456058h)) {
            AbstractC13457058i abstractC13457058i4 = certificateGuideDialog.LIZIZ;
            if (abstractC13457058i4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            } else {
                abstractC13457058i2 = abstractC13457058i4;
            }
            if (((C0BLB) abstractC13457058i2).h != 0) {
                if (z) {
                    str = "close";
                } else {
                    str = "authorization";
                }
                IAppInfo appInfo = this.LIZ.getAppInfo();
                boolean zIsLandScape = this.LIZ.getAppInfo().isLandScape();
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_interact_game_certification_second_selection", appInfo);
                if (zIsLandScape) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                builder.kv("if_screen_horizontal", str2);
                builder.kv("button_clicked", str);
                builder.build().flush();
                return;
            }
        }
        if (!z) {
            str3 = "go_to_confirm";
        }
        C480650ImK.LIZ(this.LIZ.getAppInfo(), this.LIZ.getAppInfo().isLandScape(), str3, "with_gift");
    }

    public CertificateUseCase(BdpAppContext appContext, InteractControlServiceImpl controlManager, C0BL2 viewManager, InteractIndependentStartUseCase independentStart) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controlManager, "controlManager");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        Intrinsics.checkNotNullParameter(independentStart, "independentStart");
        this.LIZ = appContext;
        this.LIZIZ = controlManager;
        this.LIZJ = viewManager;
        this.LIZLLL = independentStart;
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(this, 8));
    }
}
