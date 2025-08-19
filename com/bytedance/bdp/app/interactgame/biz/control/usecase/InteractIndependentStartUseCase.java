package com.bytedance.bdp.app.interactgame.biz.control.usecase;

import X.C0BL2;
import X.C480760ImV;
import X.C480770ImW;
import X.C480800ImZ;
import X.C480810Ima;
import X.C480820Imb;
import X.InterfaceC472570IYi;
import X.InterfaceC480660ImL;
import X.InterfaceC480680ImN;
import X.InterfaceC480730ImS;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.launchcache.meta.GameExtra;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ChannelUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractIndependentStartUseCase implements InterfaceC480680ImN, InterfaceC472570IYi {
    public static final /* synthetic */ int i = 0;
    public final BdpAppContext a;
    public final InterfaceC480730ImS b;
    public final InteractControlViewManager c;
    public final /* synthetic */ C480800ImZ d;
    public volatile boolean e;
    public volatile boolean f;
    public final List<InterfaceC480660ImL> g;
    public final C480760ImV h;

    @Override // X.InterfaceC472570IYi
    public final void onAppExit(int i2) {
        getClass();
    }

    @Override // X.InterfaceC472570IYi
    public final void onLaunchSuccess() {
        getClass();
    }

    public static final class LoginCallback implements HostService.HostAppLoginListener {
        public final WeakReference<InteractIndependentStartUseCase> LIZ;

        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
        public final void onLoginUnSupport() {
            InterfaceC480730ImS interfaceC480730ImS;
            BdpLogger.i("InteractControl-IndependentStart", "login unsupported, close app");
            InteractIndependentStartUseCase interactIndependentStartUseCaseLIZ = C480770ImW.LIZ(this.LIZ);
            if (interactIndependentStartUseCaseLIZ != null && (interfaceC480730ImS = interactIndependentStartUseCaseLIZ.b) != null) {
                interfaceC480730ImS.closeApp();
            }
        }

        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
        public final void onLoginWhenBackground() {
            BdpLogger.i("InteractControl-IndependentStart", "login when background");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            chainCreate.map(new ALambdaS948S0100000_11(this, 17)).start();
        }

        public LoginCallback(InteractIndependentStartUseCase instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            this.LIZ = new WeakReference<>(instance);
        }

        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
        public final void onLoginFail(String failReason) {
            InterfaceC480730ImS interfaceC480730ImS;
            Intrinsics.checkNotNullParameter(failReason, "failReason");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("login fail, reason=");
            sb.append(failReason);
            sb.append(", close app");
            BdpLogger.i("InteractControl-IndependentStart", StringBuilderCache.release(sb));
            InteractIndependentStartUseCase interactIndependentStartUseCaseLIZ = C480770ImW.LIZ(this.LIZ);
            if (interactIndependentStartUseCaseLIZ != null && (interfaceC480730ImS = interactIndependentStartUseCaseLIZ.b) != null) {
                interfaceC480730ImS.closeApp();
            }
        }

        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
        public final void onLoginSuccess(BdpUserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            BdpLogger.i("InteractControl-IndependentStart", "login success");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            chainCreate.map(new ALambdaS948S0100000_11(this, 16)).start();
        }
    }

    @Override // X.InterfaceC472570IYi
    public final void onFirstPaint() {
        BdpLogger.i("InteractControl-IndependentStart", "first paint");
        this.f = true;
        LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ImT] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Ime] */
    @Override // X.InterfaceC480680ImN
    public final void LIZ() {
        String appId = this.a.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final C480810Ima c480810Ima = new C480810Ima(appId);
        final ?? r4 = new Object() { // from class: X.0Ime
        };
        final ?? r3 = new RequestCallback<C480820Imb>(this) { // from class: X.0ImT
            public final WeakReference<InteractIndependentStartUseCase> LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "instance");
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C480820Imb> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                InteractIndependentStartUseCase interactIndependentStartUseCaseLIZ = C480770ImW.LIZ(this.LIZ);
                if (interactIndependentStartUseCaseLIZ != null) {
                    C480820Imb c480820Imb = result.data;
                    if (c480820Imb != null) {
                        Intrinsics.checkNotNull(c480820Imb);
                        JSONObject jSONObject = c480820Imb.LIZ;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        C480700ImP c480700ImP = new C480700ImP(jSONObject);
                        BdpLogger.i("InteractControl-IndependentStart", "request independent start success, info=", c480700ImP);
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.runOnMain();
                        chainCreate.map(new ALambdaS587S0200000_11(interactIndependentStartUseCaseLIZ, c480700ImP, 6)).start();
                        return;
                    }
                    ErrorInfo errorInfo = result.errInfo;
                    BdpLogger.i("InteractControl-IndependentStart", "request independent start fail", ", errCode=", Integer.valueOf(result.errInfo.errCode), ", msg=", errorInfo.msg, ", tr=", errorInfo.tr);
                    if (ChannelUtil.isLocalTest()) {
                        Chain<Object> chainCreate2 = Chain.Companion.create();
                        chainCreate2.runOnMain();
                        chainCreate2.map(new ALambdaS948S0100000_11(interactIndependentStartUseCaseLIZ, 15)).start();
                    }
                    interactIndependentStartUseCaseLIZ.b.closeApp();
                }
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("independentStart");
        c480810Ima.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0ImU
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C480820Imb> netResult;
                HashMap map;
                String str;
                JSONObject jSONObject;
                try {
                    getClass();
                    getHostUrl("independentStart");
                    getClass();
                    stageStartUp(reqInfoCollect, "https://webcast-open.amemv.com", "/webcast/game_openapi/app/independent_start/");
                    getClass();
                    map = new HashMap();
                    str = ((C480810Ima) c480810Ima).LIZ;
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
                Uri.Builder builderPath = Uri.parse("https://webcast-open.amemv.com").buildUpon().path("/webcast/game_openapi/app/independent_start/");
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
                AbstractC480830Imc abstractC480830Imc = c480810Ima;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                abstractC480830Imc.getClass();
                stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = doRequest("independentStart", bdpRequest);
                stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                    C480820Imb c480820Imb = new C480820Imb(jSONObject2);
                    if (jSONObject2.has("data")) {
                        jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    } else {
                        jSONObject = null;
                    }
                    c480820Imb.LIZ = jSONObject;
                    AbstractC480830Imc abstractC480830Imc2 = c480810Ima;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    abstractC480830Imc2.getClass();
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c480820Imb, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    AbstractC480830Imc abstractC480830Imc3 = c480810Ima;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), abstractC480830Imc3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                stageFinish(reqInfoCollect, netResult, "");
                r3.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = c480810Ima.buildTask("independentStart");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void LIZIZ() {
        String str;
        GameExtra gameExtra;
        if (this.e && this.f) {
            MetaInfo metaInfo = this.a.getAppInfo().getMetaInfo();
            if (metaInfo != null && metaInfo.gameExtra.getInteractType() == 2) {
                if (((HostInfoService) this.a.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
                    BdpLogger.i("InteractControl-IndependentStart", "user is logged in, ready to request independent start");
                    LIZ();
                    return;
                } else {
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnMain();
                    chainCreate.map(new ALambdaS948S0100000_11(this, 20)).start();
                    return;
                }
            }
            Object[] objArr = new Object[4];
            objArr[0] = "meta is ";
            Object obj = "null";
            if (metaInfo == null) {
                str = "null";
            } else {
                str = "non-null";
            }
            objArr[1] = str;
            objArr[2] = ", gameExtra=";
            if (metaInfo != null && (gameExtra = metaInfo.gameExtra) != null) {
                obj = gameExtra;
            }
            objArr[3] = obj;
            BdpLogger.i("InteractControl-IndependentStart", objArr);
        }
    }

    @Override // X.InterfaceC472570IYi
    public final void onAppConfigReady(AppConfig appConfig) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        getClass();
    }

    @Override // X.InterfaceC472570IYi
    public final void onMetaReady(MetaInfo meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        BdpLogger.i("InteractControl-IndependentStart", "meta ready");
        this.e = true;
        LIZIZ();
    }

    @Override // X.InterfaceC472570IYi
    public final void onLaunchError(int i2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        getClass();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ImZ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ImV] */
    public InteractIndependentStartUseCase(BdpAppContext appContext, InteractControlServiceImpl controlManager, C0BL2 viewManager) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controlManager, "controlManager");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        this.a = appContext;
        this.b = controlManager;
        this.c = viewManager;
        this.d = new InterfaceC472570IYi() { // from class: X.0ImZ
            @Override // X.InterfaceC472570IYi
            public final void onAppConfigReady(AppConfig appConfig) {
                Intrinsics.checkNotNullParameter(appConfig, "appConfig");
            }

            @Override // X.InterfaceC472570IYi
            public final void onAppExit(int i2) {
            }

            @Override // X.InterfaceC472570IYi
            public final void onFirstPaint() {
            }

            @Override // X.InterfaceC472570IYi
            public final void onLaunchError(int i2, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC472570IYi
            public final void onLaunchSuccess() {
            }

            @Override // X.InterfaceC472570IYi
            public final void onMetaReady(MetaInfo meta) {
                Intrinsics.checkNotNullParameter(meta, "meta");
            }
        };
        this.g = new ArrayList();
        this.h = new ILifecycleObserver() { // from class: X.0ImV
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    InteractIndependentStartUseCase interactIndependentStartUseCase = this.a;
                    interactIndependentStartUseCase.getClass();
                    BdpLogger.i("InteractControl-IndependentStart", "destroy");
                    interactIndependentStartUseCase.e = false;
                    interactIndependentStartUseCase.f = false;
                    ((ArrayList) interactIndependentStartUseCase.g).clear();
                    ((InteractLaunchSchedulerService) interactIndependentStartUseCase.a.getService(InteractLaunchSchedulerService.class)).unRegisterLaunchStatusListener(interactIndependentStartUseCase);
                    interactIndependentStartUseCase.a.removeLifeObserver(interactIndependentStartUseCase.h);
                }
            }
        };
    }
}
