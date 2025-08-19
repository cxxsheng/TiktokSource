package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.AnonymousClass1291;
import X.C122K;
import X.C123Y;
import X.C124N;
import X.C124T;
import X.C124V;
import X.C127O;
import X.C127V;
import X.C129D;
import X.C129P;
import X.C12A2;
import X.C197407125i;
import X.C197412125n;
import X.C19758012Bz;
import X.C847040X4p;
import X.InterfaceC197468127r;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.utils.PreCheckUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGInitProvider extends C123Y implements C129P, InterfaceC197468127r {
    public volatile WeakReference<C12A2> d;
    public volatile boolean e;
    public long f;
    public boolean g;
    public AnonymousClass1291 h;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(255));
    public volatile RequestType c = RequestType.IDLE;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 349));

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        AnonymousClass1291 anonymousClass1291 = this.h;
        if (anonymousClass1291 != null) {
            anonymousClass1291.onRemove();
        }
        this.h = null;
        this.e = true;
        this.d = null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.g = false;
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.g = false;
    }

    public final void LJJJLIIL(RequestType requestType) {
        this.c = requestType;
        if (requestType != RequestType.IDLE) {
            this.f = System.currentTimeMillis();
        }
    }

    public final void LJJJJZI(C12A2 aheadContainer) {
        C12A2 c12a2;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C127V c127vLIZ;
        Intrinsics.checkNotNullParameter(aheadContainer, "aheadContainer");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProviderDispatcher = c19758012Bz.LIZJ) != null && (c127vLIZ = cGRuntimeProviderDispatcher.LIZ()) != null) {
            c127vLIZ.LJIILJJIL(aheadContainer.getContext());
        }
        if (C129D.LIZ.getValue().LJFF()) {
            WeakReference<C12A2> weakReference = this.d;
            if (weakReference != null) {
                c12a2 = weakReference.get();
            } else {
                c12a2 = null;
            }
            if (Intrinsics.areEqual(c12a2, aheadContainer)) {
                this.d = null;
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
        Boolean boolValueOf;
        boolean z;
        CGMapPlayProvider cGMapPlayProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null) {
            boolValueOf = Boolean.valueOf(cGMapPlayProvider.e);
        } else {
            boolValueOf = null;
        }
        if (i != 2099 && i != 2027) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            if (i != -99 && !z && ((C124T) PreCheckUtils.LIZ.getValue()).LIZIZ()) {
                PreCheckUtils.LIZIZ = 0L;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.1247] */
    public final void LJJJLL(C127O initConfig, AnonymousClass1291 listener) {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        CGCoreProvider cGCoreProvider;
        CGCoreProvider cGCoreProvider2;
        CGRuntimeContextProvider cGRuntimeContextProvider2;
        C124V c124vLJJJLIIL;
        CGQueueProvider cGQueueProvider;
        CGCoreProvider cGCoreProvider3;
        IXPlayApiForLive iXPlayApiForLive;
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider3 = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider3.c) != null) {
            iXPlayApiForLive.stop(true);
        }
        this.g = false;
        this.h = null;
        LJJJLIIL(RequestType.IDLE);
        this.e = false;
        this.h = listener;
        listener.LIZJ();
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            Pair pairLIZ = C847040X4p.LIZ(initConfig.LIZ, cloudGameStartParam.LJIIL);
            int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
            LJJJLIIL(RequestType.INIT_REQUEST);
            C19758012Bz c19758012Bz3 = this.a;
            if (c19758012Bz3 != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                cGQueueProvider.b = false;
            }
            C19758012Bz c19758012Bz4 = this.a;
            if (c19758012Bz4 != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider2.LJJJLIIL()) != null) {
                c124vLJJJLIIL.LIZJ(LiveCloudGameState.INIT);
            }
            C197407125i c197407125iLIZ = C124N.LIZ(this);
            if (c197407125iLIZ != null) {
                c197407125iLIZ.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.START_INIT_REQ);
            }
            C19758012Bz c19758012Bz5 = this.a;
            if (c19758012Bz5 != null && (cGCoreProvider2 = (CGCoreProvider) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                cGCoreProvider2.LJJL(initConfig.LIZ, initConfig.LIZIZ, iIntValue, iIntValue2, ((C197412125n) this.i.getValue()).LIZ(), initConfig.LIZLLL);
            }
            C19758012Bz c19758012Bz6 = this.a;
            if (c19758012Bz6 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz6.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                ?? r1 = new IXPlayApiForLive.PlayerListener() { // from class: X.1247
                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onCommonNotify(Map<String, ? extends Object> map) {
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onInitFail(int i, String str) {
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onInitReqSuccess() {
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onInitSuccess() {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onLogin() {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onPlaySuccess() {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onReceiveExitGameRequest() {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayEvent(this, playerEvent);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onReceivePodInfo(JSONObject jSONObject) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onReceiveCustomMsg(String str) {
                        JSONObject jSONObject;
                        String strOptString;
                        Object objCreateFailure;
                        Object objCreateFailure2;
                        String str2;
                        Object obj;
                        String str3;
                        Object objCreateFailure3;
                        C124W c124w;
                        Object objCreateFailure4;
                        C124W c124w2;
                        C19758012Bz c19758012Bz7;
                        C124W c124w3;
                        if (str != null) {
                            CGInitProvider cGInitProvider = this.a;
                            try {
                                jSONObject = new JSONObject(str);
                                strOptString = jSONObject.optString("action", "");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                            if (Intrinsics.areEqual(strOptString, "gamecp_custom")) {
                                try {
                                    objCreateFailure = (C124B) C19776212Iz.LIZJ.fromJson(jSONObject.optString("body"), C124B.class);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Object obj2 = null;
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                C124B c124b = (C124B) objCreateFailure;
                                if (c124b != null && Intrinsics.areEqual(c124b.LIZIZ(), "internal_sdk_event")) {
                                    try {
                                        objCreateFailure2 = (C412501cG) GsonHelper.get().fromJson(c124b.LIZ(), C412501cG.class);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure2 = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                        objCreateFailure2 = null;
                                    }
                                    C412501cG c412501cG = (C412501cG) objCreateFailure2;
                                    StringBuilder sb = new StringBuilder("receive osdk event: ");
                                    if (c412501cG == null) {
                                        str2 = null;
                                    } else {
                                        str2 = c412501cG.LIZ;
                                    }
                                    sb.append(str2);
                                    sb.append(", params: ");
                                    if (c412501cG == null) {
                                        obj = null;
                                    } else {
                                        obj = c412501cG.LIZIZ;
                                    }
                                    sb.append(obj);
                                    C197347123a.LIZJ(sb.toString());
                                    Gson gson = GsonHelper.get();
                                    if (c412501cG != null) {
                                        str3 = c412501cG.LIZ;
                                    } else {
                                        str3 = null;
                                    }
                                    if (Intrinsics.areEqual(str3, "cg_gp_login_result")) {
                                        try {
                                            objCreateFailure3 = (AnonymousClass1248) gson.fromJson(gson.toJsonTree(c412501cG.LIZIZ), AnonymousClass1248.class);
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure3 = ResultKt.createFailure(th3);
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        }
                                        if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                                            obj2 = objCreateFailure3;
                                        }
                                        AnonymousClass1248 anonymousClass1248 = (AnonymousClass1248) obj2;
                                        C19758012Bz c19758012Bz8 = cGInitProvider.a;
                                        if (c19758012Bz8 != null && (c124w = (C124W) c19758012Bz8.LIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                                            c124w.LJJJLIIL(anonymousClass1248);
                                            return;
                                        }
                                        return;
                                    }
                                    if (Intrinsics.areEqual(str3, "cg_osdk_login_result")) {
                                        try {
                                            objCreateFailure4 = (AnonymousClass1249) gson.fromJson(gson.toJsonTree(c412501cG.LIZIZ), AnonymousClass1249.class);
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure4 = ResultKt.createFailure(th4);
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        }
                                        if (!Result.m1872isFailureimpl(objCreateFailure4)) {
                                            obj2 = objCreateFailure4;
                                        }
                                        AnonymousClass1249 anonymousClass1249 = (AnonymousClass1249) obj2;
                                        C19758012Bz c19758012Bz9 = cGInitProvider.a;
                                        if (c19758012Bz9 != null && (c124w2 = (C124W) c19758012Bz9.LIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                                            c124w2.LJJJLL(anonymousClass1249);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                    CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.lau.CGInitProvider$setInitAndLoginListener$1", "orec1cusms", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                                return;
                            }
                            if (Intrinsics.areEqual(strOptString, "init_from_gameCPSDK") && (c19758012Bz7 = cGInitProvider.a) != null && (c124w3 = (C124W) c19758012Bz7.LIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                                c124w3.LJJLIIJ();
                            }
                        }
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public void onCommonBizEvent(int i, Map<String, String> map) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onCommonBizEvent(this, i, map);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onError(String str, String str2) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onPlayFail(int i, String str) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onReceiveLoginResult(int i, String str) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onSwitchResolution(Integer num, String str) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void LJJIFFI(String action, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onFirstFrameCancel(int i, String error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void showShareImageDialog(String imagePath, boolean z) {
                        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
                    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
                        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
                    }
                };
                IXPlayApiForLive iXPlayApiForLive2 = cGCoreProvider.c;
                if (iXPlayApiForLive2 != 0) {
                    iXPlayApiForLive2.LJIILIIL(r1);
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
