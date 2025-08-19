package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AbstractC1418470muI;
import X.AbstractC197518129p;
import X.AnonymousClass1208;
import X.AnonymousClass1267;
import X.AnonymousClass1268;
import X.AnonymousClass1276;
import X.AnonymousClass1292;
import X.C0X5S;
import X.C122K;
import X.C123Y;
import X.C126C;
import X.C126Z;
import X.C127J;
import X.C127U;
import X.C127V;
import X.C129D;
import X.C129P;
import X.C12A3;
import X.C1753206n1;
import X.C197347123a;
import X.C197415125q;
import X.C197431126g;
import X.C197432126h;
import X.C197439126o;
import X.C197440126p;
import X.C197442126r;
import X.C19758012Bz;
import X.C786300Um9;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.android.gamecp.host_api.cloudgame.VideoRecord;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.base.CgBackendQueueResultModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugUtil;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGExceptionType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGForceStopType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGGameContainerLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDismissReason;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGRemoteMessageType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGXplayLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CgLynxLayoutGravity;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgCloseGameResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgDestroyLynxPageResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgDownloadMediaToAlbumResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgGetLynxPageVisibleResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgGetMapPlayDataResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgGetXplayDebugInfoResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgHideKeyboardResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgLynxToastEventResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgLynxToastEventType;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgMapUploadLocalMediaResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgMuteResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgPauseResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgQueryEnjoyCardInfoResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgRestartGameResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgResumeResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgSetLynxPageVisibleResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgSetXplayDebugInfoResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgWatchExcitingVideoResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayCommonParamResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.utils.JsbRegisterRecordType;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGAlbumSaveProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.ExciteVideoEvent;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.QueueEventType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.UnlimitedPlayType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.AdPageStatus;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGInitProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.EnjoyCardPayStatus;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameToastDialog;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGLynxProvider extends C123Y implements C0X5S, InterfaceC197468127r, C129P, C127V {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 333));
    public C126C c;
    public final BehaviorSubject<Boolean> d;

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    public final AnonymousClass1268 LJJJLL() {
        return (AnonymousClass1268) this.b.getValue();
    }

    public CGLynxProvider() {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.d = behaviorSubjectCreateDefault;
    }

    @Override // X.C0X5S
    public final void LIZJ() {
        LJJJLL().LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_BACK_PRESSED.getValue(), null, false);
    }

    @Override // X.C0X5S
    public final void LJ() {
        LJJJLL().LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_DID_APPEAR.getValue(), null, false);
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
        LJJJLL().LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.CREATE.getValue(), null, false);
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
        LJJJLL().LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_DID_DISAPPEAR.getValue(), null, false);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
        LJJJLL().LJ("cg.onReceiveExitRequested", new JSONObject());
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        Context context;
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            context = interfaceC197466127p.getContext();
        } else {
            context = null;
        }
        LJJJLL().LIZ(context);
        LJJJLL().LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_DESTROY.getValue(), null, false);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        int value = CGXplayLifeCycle.ENGINE_INIT.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("success", true));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oinsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, false);
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        int iHashCode;
        LJJJLL().LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.DESTROY.getValue(), null, false);
        LJJJLL().LIZ(null);
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null) {
            iHashCode = c19758012Bz.hashCode();
        } else {
            iHashCode = 0;
        }
        C786300Um9.LIZLLL(String.valueOf(iHashCode), JsbRegisterRecordType.RUNTIME);
        this.d.onComplete();
        this.a = null;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C127V
    public final void LJJJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C127V
    public final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJJJLL().LIZ(context);
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        LJJJLL().LJFF("cg.onGameContainerLifeCycle", CGGameContainerLifeCycle.CONTAINER_CREATE.getValue(), null, false);
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
        String businessExtra;
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        int value = CGXplayLifeCycle.INIT.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("initResult", true);
            if (cloudGameState != null) {
                businessExtra = cloudGameState.getBusinessExtra();
            } else {
                businessExtra = null;
            }
            Result.m1866constructorimpl(jSONObject.put("businessExtra", businessExtra));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oinresu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, true);
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJJJLL().LJFF("cg.onGameInstanceLifeCycle", CGXplayLifeCycle.DESTROY.getValue(), null, false);
        if (C129D.LIZ.getValue().LJI()) {
            LJJJLL().LJIILIIL(CGXplayLifeCycle.INIT.getValue());
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJJJLIIL(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(this.d.getValue(), Boolean.TRUE)) {
            C197347123a.LIZLLL("CGLynxContainerProvider", "jsb is already registered");
            action.invoke();
        } else {
            C197347123a.LIZLLL("CGLynxContainerProvider", "jsb is not registered, wait for registration");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = AnonymousClass1208.LIZJ(this.d, new ALambdaS492S0200000_19(action, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 9));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", CGRemoteMessageType.GAME_SDK.getValue());
            Result.m1866constructorimpl(jSONObject.put("message", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJ("cg.onRemoteMessageReceived", jSONObject);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
        Object objLIZ;
        Object obj = null;
        if (map == null) {
            objLIZ = null;
        } else {
            try {
                objLIZ = C1753206n1.LIZ(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "ocomno", "java/lang/Throwable", ProfileManager.VERSION);
                objLIZ = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objLIZ);
            }
        }
        Result.m1866constructorimpl(objLIZ);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZ);
        if (thM1869exceptionOrNullimpl == null) {
            obj = objLIZ;
        } else {
            C197347123a.LIZIZ("CGLynxContainerProvider", "fail to parse common notify message", thM1869exceptionOrNullimpl);
        }
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", CGRemoteMessageType.SERVER_PUSH.getValue());
            Result.m1866constructorimpl(jSONObject.put("message", obj));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.cg", "ocomno", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        anonymousClass1268LJJJLL.LJ("cg.onRemoteMessageReceived", jSONObject);
    }

    @Override // X.C123Y, X.C123Z
    public final void LIZIZ(C19758012Bz runtime) throws IllegalAccessException, JSONException, NoSuchMethodException, Resources.NotFoundException, InstantiationException, SecurityException {
        int iHashCode;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        super.LIZIZ(runtime);
        JsbRegisterRecordType jsbRegisterRecordType = JsbRegisterRecordType.RUNTIME;
        C786300Um9.LIZJ(jsbRegisterRecordType);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        AnonymousClass1208.LIZ(HostProxy.getHostService().getBrowserService().LJLJL(new AbstractC1418470muI() { // from class: X.128F
            @Override // X.AbstractC1418470muI
            public final Map LIZ(C1418110mti manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final WeakReference weakReference = new WeakReference(this.LIZ.a);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cg.setLynxPageVisible", new BaseStatefulMethod.Provider() { // from class: X.128J
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412730ml2<C197452127b, CgSetLynxPageVisibleResultModel>(weakReference) { // from class: X.1269
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                AnonymousClass1268 anonymousClass1268LJJJLL;
                                Object objCreateFailure;
                                Integer numValueOf;
                                Object objCreateFailure2;
                                Integer numValueOf2;
                                Object objCreateFailure3;
                                Integer numValueOf3;
                                Object objCreateFailure4;
                                Integer numValueOf4;
                                Object objCreateFailure5;
                                Integer numValueOf5;
                                Object objCreateFailure6;
                                Integer numValueOf6;
                                Object objCreateFailure7;
                                Object objCreateFailure8;
                                CGLynxProvider cGLynxProvider;
                                C197452127b params = (C197452127b) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZ = params.LIZ();
                                Boolean boolLIZJ = params.LIZJ();
                                C19758012Bz c19758012Bz = this.a.get();
                                C126H c126h = null;
                                if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
                                    anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL();
                                } else {
                                    anonymousClass1268LJJJLL = null;
                                }
                                if (strLIZ != null && boolLIZJ != null && anonymousClass1268LJJJLL != null) {
                                    boolean zBooleanValue = boolLIZJ.booleanValue();
                                    JsonObject jsonObjectLIZIZ = params.LIZIZ();
                                    if (jsonObjectLIZIZ != null) {
                                        try {
                                            JsonElement jsonElement = jsonObjectLIZIZ.get("width");
                                            if (jsonElement != null) {
                                                objCreateFailure = Float.valueOf(jsonElement.getAsFloat());
                                            } else {
                                                objCreateFailure = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                                            objCreateFailure = null;
                                        }
                                        Float f = (Float) objCreateFailure;
                                        if (f != null) {
                                            numValueOf = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f.floatValue()));
                                        } else {
                                            numValueOf = null;
                                        }
                                        try {
                                            JsonElement jsonElement2 = jsonObjectLIZIZ.get("height");
                                            if (jsonElement2 != null) {
                                                objCreateFailure2 = Float.valueOf(jsonElement2.getAsFloat());
                                            } else {
                                                objCreateFailure2 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure2 = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                            objCreateFailure2 = null;
                                        }
                                        Float f2 = (Float) objCreateFailure2;
                                        if (f2 != null) {
                                            numValueOf2 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f2.floatValue()));
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        try {
                                            JsonElement jsonElement3 = jsonObjectLIZIZ.get("marginTop");
                                            if (jsonElement3 != null) {
                                                objCreateFailure3 = Float.valueOf(jsonElement3.getAsFloat());
                                            } else {
                                                objCreateFailure3 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure3 = ResultKt.createFailure(th3);
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                                            objCreateFailure3 = null;
                                        }
                                        Float f3 = (Float) objCreateFailure3;
                                        if (f3 != null) {
                                            numValueOf3 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f3.floatValue()));
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        try {
                                            JsonElement jsonElement4 = jsonObjectLIZIZ.get("marginBottom");
                                            if (jsonElement4 != null) {
                                                objCreateFailure4 = Float.valueOf(jsonElement4.getAsFloat());
                                            } else {
                                                objCreateFailure4 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure4 = ResultKt.createFailure(th4);
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure4)) {
                                            objCreateFailure4 = null;
                                        }
                                        Float f4 = (Float) objCreateFailure4;
                                        if (f4 != null) {
                                            numValueOf4 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f4.floatValue()));
                                        } else {
                                            numValueOf4 = null;
                                        }
                                        try {
                                            JsonElement jsonElement5 = jsonObjectLIZIZ.get("marginLeft");
                                            if (jsonElement5 != null) {
                                                objCreateFailure5 = Float.valueOf(jsonElement5.getAsFloat());
                                            } else {
                                                objCreateFailure5 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure5);
                                        } catch (Throwable th5) {
                                            CatcherTrace.reportThrowable(th5, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure5 = ResultKt.createFailure(th5);
                                            Result.m1866constructorimpl(objCreateFailure5);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure5)) {
                                            objCreateFailure5 = null;
                                        }
                                        Float f5 = (Float) objCreateFailure5;
                                        if (f5 != null) {
                                            numValueOf5 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f5.floatValue()));
                                        } else {
                                            numValueOf5 = null;
                                        }
                                        try {
                                            JsonElement jsonElement6 = jsonObjectLIZIZ.get("marginRight");
                                            if (jsonElement6 != null) {
                                                objCreateFailure6 = Float.valueOf(jsonElement6.getAsFloat());
                                            } else {
                                                objCreateFailure6 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure6);
                                        } catch (Throwable th6) {
                                            CatcherTrace.reportThrowable(th6, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure6 = ResultKt.createFailure(th6);
                                            Result.m1866constructorimpl(objCreateFailure6);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure6)) {
                                            objCreateFailure6 = null;
                                        }
                                        Float f6 = (Float) objCreateFailure6;
                                        if (f6 != null) {
                                            numValueOf6 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f6.floatValue()));
                                        } else {
                                            numValueOf6 = null;
                                        }
                                        C127C c127c = CgLynxLayoutGravity.Companion;
                                        try {
                                            JsonElement jsonElement7 = jsonObjectLIZIZ.get("horizontalGravity");
                                            if (jsonElement7 != null) {
                                                objCreateFailure7 = jsonElement7.getAsString();
                                            } else {
                                                objCreateFailure7 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure7);
                                        } catch (Throwable th7) {
                                            CatcherTrace.reportThrowable(th7, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure7 = ResultKt.createFailure(th7);
                                            Result.m1866constructorimpl(objCreateFailure7);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure7)) {
                                            objCreateFailure7 = null;
                                        }
                                        c127c.getClass();
                                        CgLynxLayoutGravity cgLynxLayoutGravityLIZ = C127C.LIZ((String) objCreateFailure7);
                                        C127C c127c2 = CgLynxLayoutGravity.Companion;
                                        try {
                                            JsonElement jsonElement8 = jsonObjectLIZIZ.get("verticalGravity");
                                            if (jsonElement8 != null) {
                                                objCreateFailure8 = jsonElement8.getAsString();
                                            } else {
                                                objCreateFailure8 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure8);
                                        } catch (Throwable th8) {
                                            CatcherTrace.reportThrowable(th8, "c.b.g.cl.js.CgSetLynxPageVisibleMethod", "getCgLynxLayoutParams", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure8 = ResultKt.createFailure(th8);
                                            Result.m1866constructorimpl(objCreateFailure8);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure8)) {
                                            objCreateFailure8 = null;
                                        }
                                        c127c2.getClass();
                                        c126h = new C126H(numValueOf, numValueOf2, numValueOf5, numValueOf6, numValueOf3, numValueOf4, cgLynxLayoutGravityLIZ, C127C.LIZ((String) objCreateFailure8));
                                    }
                                    C126C c126cLJIIIIZZ = anonymousClass1268LJJJLL.LJIIIIZZ(strLIZ);
                                    if (c126cLJIIIIZZ == null) {
                                        C197347123a.LIZLLL("CGLynxCardController", "fail to setCGLynxPageVisible, lynxCard is null");
                                    } else {
                                        Boolean boolLJII = anonymousClass1268LJJJLL.LJII(strLIZ);
                                        if (boolLJII == null) {
                                            C197347123a.LIZLLL("CGLynxCardController", "cancel setCGLynxPageVisible, fail to getCurrentPage Visibility");
                                        } else if (Intrinsics.areEqual(boolLJII, Boolean.valueOf(zBooleanValue))) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("cancel setCGLynxPageVisible, current page visibility: ");
                                            sb.append(boolLJII);
                                            sb.append(", target visibility: ");
                                            sb.append(zBooleanValue);
                                            C197347123a.LIZLLL("CGLynxCardController", StringBuilderCache.release(sb));
                                            CGLynxContainerLevel cGLynxContainerLevel = c126cLJIIIIZZ.getCgLynxConfig().LJ;
                                            CGLynxContainerLevel cGLynxContainerLevel2 = CGLynxContainerLevel.GAME_PLAY_LAYER;
                                            if (cGLynxContainerLevel == cGLynxContainerLevel2 && zBooleanValue && c126h != null) {
                                                C197347123a.LIZLLL("CGLynxCardController", "update player lynx view layoutParams");
                                                ViewGroup.LayoutParams layoutParamsLJIIJJI = AnonymousClass1268.LJIIJJI(cGLynxContainerLevel2, c126h);
                                                if (layoutParamsLJIIJJI != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c126cLJIIIIZZ, layoutParamsLJIIJJI);
                                                }
                                            }
                                        } else {
                                            int i = C126E.LIZ[AnonymousClass1268.LJIIL(c126cLJIIIIZZ.getCgLynxConfig()).ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                } else {
                                                    GameViewContainer gameViewContainerLJIIJ = anonymousClass1268LJJJLL.LJIIJ(c126cLJIIIIZZ.getCgLynxConfig());
                                                    if (gameViewContainerLJIIJ == null) {
                                                        C197347123a.LIZLLL("CGLynxCardController", "fail to setCGLynxPageVisible, viewContainer is null");
                                                    } else if (zBooleanValue) {
                                                        c126cLJIIIIZZ.LIZ(new C126G(anonymousClass1268LJJJLL, c126cLJIIIIZZ, c126h, gameViewContainerLJIIJ));
                                                    } else {
                                                        c126cLJIIIIZZ.LIZJ(gameViewContainerLJIIJ);
                                                        if (!c126cLJIIIIZZ.getCgLynxConfig().LJII) {
                                                            anonymousClass1268LJJJLL.LJIILJJIL(c126cLJIIIIZZ, true);
                                                        }
                                                    }
                                                }
                                            } else if (zBooleanValue) {
                                                CGLynxDialog cGLynxDialog = anonymousClass1268LJJJLL.LIZLLL.get(c126cLJIIIIZZ.getCgLynxId());
                                                if (cGLynxDialog == null) {
                                                    Context contextLJIIIZ = anonymousClass1268LJJJLL.LJIIIZ(c126cLJIIIIZZ.getCgLynxConfig());
                                                    if (contextLJIIIZ != null) {
                                                        C122J.LIZJ(anonymousClass1268LJJJLL.LIZLLL(contextLJIIIZ, c126cLJIIIIZZ));
                                                    }
                                                } else {
                                                    C122J.LIZJ(cGLynxDialog);
                                                }
                                            } else {
                                                CGLynxDialog cGLynxDialog2 = anonymousClass1268LJJJLL.LIZLLL.get(c126cLJIIIIZZ.getCgLynxId());
                                                if (cGLynxDialog2 != null) {
                                                    cGLynxDialog2.dismissCGLynxDialog(CGLynxDismissReason.DEFAULT);
                                                }
                                            }
                                        }
                                    }
                                    CgSetLynxPageVisibleResultModel cgSetLynxPageVisibleResultModel = new CgSetLynxPageVisibleResultModel();
                                    cgSetLynxPageVisibleResultModel.LIZ(CgSetLynxPageVisibleResultModel.Code.Success);
                                    finishWithResult(cgSetLynxPageVisibleResultModel);
                                    return;
                                }
                                CgSetLynxPageVisibleResultModel cgSetLynxPageVisibleResultModel2 = new CgSetLynxPageVisibleResultModel();
                                cgSetLynxPageVisibleResultModel2.LIZ(CgSetLynxPageVisibleResultModel.Code.Failed);
                                finishWithResult(cgSetLynxPageVisibleResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.getLynxPageVisible", new BaseStatefulMethod.Provider() { // from class: X.0PI2
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667510Q0c<C0PI3, CgGetLynxPageVisibleResultModel>(weakReference) { // from class: X.0PI1
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v3, types: [X.0PI4] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                AnonymousClass1268 anonymousClass1268LJJJLL;
                                CGLynxProvider cGLynxProvider;
                                C0PI3 params = (C0PI3) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZ = params.LIZ();
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
                                    anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL();
                                } else {
                                    anonymousClass1268LJJJLL = null;
                                }
                                if (strLIZ != null && anonymousClass1268LJJJLL != null) {
                                    CgGetLynxPageVisibleResultModel cgGetLynxPageVisibleResultModel = new CgGetLynxPageVisibleResultModel();
                                    cgGetLynxPageVisibleResultModel.LIZ(CgGetLynxPageVisibleResultModel.Code.Success);
                                    ?? r1 = new Object() { // from class: X.0PI4

                                        @SerializedName("isVisible")
                                        public Boolean LIZ;

                                        public final void LIZ(Boolean bool) {
                                            this.LIZ = bool;
                                        }
                                    };
                                    r1.LIZ(anonymousClass1268LJJJLL.LJII(strLIZ));
                                    cgGetLynxPageVisibleResultModel.LIZIZ(r1);
                                    finishWithResult(cgGetLynxPageVisibleResultModel);
                                    return;
                                }
                                CgGetLynxPageVisibleResultModel cgGetLynxPageVisibleResultModel2 = new CgGetLynxPageVisibleResultModel();
                                cgGetLynxPageVisibleResultModel2.LIZ(CgGetLynxPageVisibleResultModel.Code.Failed);
                                finishWithResult(cgGetLynxPageVisibleResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.destroyLynxPage", new BaseStatefulMethod.Provider() { // from class: X.128K
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412670mkw<C0PML, CgDestroyLynxPageResultModel>(weakReference) { // from class: X.126A
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                CGLynxProvider cGLynxProvider;
                                AnonymousClass1268 anonymousClass1268LJJJLL;
                                Activity activityLIZ;
                                C0PML params = (C0PML) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZ = params.LIZ();
                                if (strLIZ == null) {
                                    CgDestroyLynxPageResultModel cgDestroyLynxPageResultModel = new CgDestroyLynxPageResultModel();
                                    cgDestroyLynxPageResultModel.LIZ(CgDestroyLynxPageResultModel.Code.Failed);
                                    finishWithResult(cgDestroyLynxPageResultModel);
                                    return;
                                }
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGLynxProvider = (CGLynxProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null && (anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL()) != null) {
                                    C126C c126cLJIIIIZZ = anonymousClass1268LJJJLL.LJIIIIZZ(strLIZ);
                                    if (c126cLJIIIIZZ == null) {
                                        C197347123a.LIZLLL("CGLynxCardController", "fail to destroy, lynxCard is null");
                                    } else {
                                        if (c126cLJIIIIZZ.getCgLynxConfig().LJFF == CGLynxContainerType.FULL_SCREEN_CONTAINER && (activityLIZ = C0PLD.LIZ(c126cLJIIIIZZ.getContext())) != null) {
                                            activityLIZ.finish();
                                        }
                                        CGLynxDialog cGLynxDialog = anonymousClass1268LJJJLL.LIZLLL.get(strLIZ);
                                        if (cGLynxDialog != null) {
                                            cGLynxDialog.dismissCGLynxDialog(CGLynxDismissReason.DEFAULT);
                                        }
                                        c126cLJIIIIZZ.LIZJ(null);
                                        anonymousClass1268LJJJLL.LJIILJJIL(c126cLJIIIIZZ, true);
                                    }
                                }
                                CgDestroyLynxPageResultModel cgDestroyLynxPageResultModel2 = new CgDestroyLynxPageResultModel();
                                cgDestroyLynxPageResultModel2.LIZ(CgDestroyLynxPageResultModel.Code.Success);
                                finishWithResult(cgDestroyLynxPageResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.closeGame", new BaseStatefulMethod.Provider() { // from class: X.128L
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412650mku<C197453127c, CgCloseGameResultModel>(weakReference) { // from class: X.125a
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void invoke(java.lang.Object r11, com.bytedance.ies.web.jsbridge2.CallContext r12) {
                                /*
                                    Method dump skipped, instructions count: 492
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C197399125a.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                            }
                        };
                    }
                }), TuplesKt.to("cg.mute", new BaseStatefulMethod.Provider() { // from class: X.0PHh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667530Q0e<C646550PHm, CgMuteResultModel>(weakReference) { // from class: X.0PHd
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                IXPlayApiForLive iXPlayApiForLive;
                                CGCoreProvider cGCoreProvider;
                                C646550PHm params = (C646550PHm) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Boolean boolLIZ = params.LIZ();
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                                    iXPlayApiForLive = cGCoreProvider.c;
                                } else {
                                    iXPlayApiForLive = null;
                                }
                                if (boolLIZ != null && iXPlayApiForLive != null) {
                                    iXPlayApiForLive.enableAudio(!boolLIZ.booleanValue());
                                    CgMuteResultModel cgMuteResultModel = new CgMuteResultModel();
                                    cgMuteResultModel.LIZ(CgMuteResultModel.Code.Success);
                                    finishWithResult(cgMuteResultModel);
                                    return;
                                }
                                CgMuteResultModel cgMuteResultModel2 = new CgMuteResultModel();
                                cgMuteResultModel2.LIZ(CgMuteResultModel.Code.Failed);
                                finishWithResult(cgMuteResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.resume", new BaseStatefulMethod.Provider() { // from class: X.0PHi
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667550Q0g<JsonObject, CgResumeResultModel>(weakReference) { // from class: X.0PHf
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                CGCoreProvider cGCoreProvider;
                                IXPlayApiForLive iXPlayApiForLive;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
                                    iXPlayApiForLive.resumePlay();
                                    CgResumeResultModel cgResumeResultModel = new CgResumeResultModel();
                                    cgResumeResultModel.LIZ(CgResumeResultModel.Code.Success);
                                    finishWithResult(cgResumeResultModel);
                                    return;
                                }
                                CgResumeResultModel cgResumeResultModel2 = new CgResumeResultModel();
                                cgResumeResultModel2.LIZ(CgResumeResultModel.Code.Failed);
                                finishWithResult(cgResumeResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.pause", new BaseStatefulMethod.Provider() { // from class: X.0PHj
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667540Q0f<JsonObject, CgPauseResultModel>(weakReference) { // from class: X.0PHe
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                CGCoreProvider cGCoreProvider;
                                IXPlayApiForLive iXPlayApiForLive;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
                                    iXPlayApiForLive.pausePlay();
                                    CgPauseResultModel cgPauseResultModel = new CgPauseResultModel();
                                    cgPauseResultModel.LIZ(CgPauseResultModel.Code.Success);
                                    finishWithResult(cgPauseResultModel);
                                    return;
                                }
                                CgPauseResultModel cgPauseResultModel2 = new CgPauseResultModel();
                                cgPauseResultModel2.LIZ(CgPauseResultModel.Code.Failed);
                                finishWithResult(cgPauseResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.lynxToastEvent", new BaseStatefulMethod.Provider() { // from class: X.128q
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final WeakReference<C19758012Bz> weakReference2 = weakReference;
                        return new AbstractC1412700mkz<C197498128v, CgLynxToastEventResultModel>(weakReference2) { // from class: X.128r
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(weakReference2, "runtime");
                                this.a = weakReference2;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                CloudGameToastController cloudGameToastController;
                                CgLynxToastEventType next;
                                Object objCreateFailure;
                                Integer numValueOf;
                                Object objCreateFailure2;
                                Integer numValueOf2;
                                Object objCreateFailure3;
                                Object objCreateFailure4;
                                long jLongValue;
                                boolean zBooleanValue;
                                JsonElement jsonElement;
                                JsonElement jsonElement2;
                                JsonElement jsonElement3;
                                JsonElement jsonElement4;
                                CloudGameToastDialog cloudGameToastDialog;
                                CGRuntimeProvider cGRuntimeProvider;
                                C197498128v params = (C197498128v) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                Object obj2 = null;
                                if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                                    cloudGameToastController = cGRuntimeProvider.LJJIJL().LJIJJLI;
                                } else {
                                    cloudGameToastController = null;
                                }
                                C12A8 c12a8 = CgLynxToastEventType.Companion;
                                Integer numLIZIZ = params.LIZIZ();
                                c12a8.getClass();
                                Iterator<CgLynxToastEventType> it = CgLynxToastEventType.getEntries().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        int value = next.getValue();
                                        if (numLIZIZ != null && value == numLIZIZ.intValue()) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                CgLynxToastEventType cgLynxToastEventType = next;
                                if (cgLynxToastEventType != null && cloudGameToastController != null) {
                                    int i = C197497128u.LIZ[cgLynxToastEventType.ordinal()];
                                    if (i != 1) {
                                        if (i == 2) {
                                            WeakReference<CloudGameToastDialog> weakReference3 = cloudGameToastController.c;
                                            if (weakReference3 != null && (cloudGameToastDialog = weakReference3.get()) != null && cloudGameToastDialog.isLynx()) {
                                                cloudGameToastController.LJIIJ();
                                            }
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        try {
                                            JsonObject jsonObjectLIZ = params.LIZ();
                                            if (jsonObjectLIZ != null && (jsonElement4 = jsonObjectLIZ.get("containerWidth")) != null) {
                                                objCreateFailure = Float.valueOf(jsonElement4.getAsFloat());
                                            } else {
                                                objCreateFailure = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.g.cl.js.CgLynxToastEventMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                                            objCreateFailure = null;
                                        }
                                        Float f = (Float) objCreateFailure;
                                        if (f != null) {
                                            numValueOf = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f.floatValue()));
                                        } else {
                                            numValueOf = null;
                                        }
                                        try {
                                            JsonObject jsonObjectLIZ2 = params.LIZ();
                                            if (jsonObjectLIZ2 != null && (jsonElement3 = jsonObjectLIZ2.get("containerHeight")) != null) {
                                                objCreateFailure2 = Float.valueOf(jsonElement3.getAsFloat());
                                            } else {
                                                objCreateFailure2 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.g.cl.js.CgLynxToastEventMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure2 = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure2);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                            objCreateFailure2 = null;
                                        }
                                        Float f2 = (Float) objCreateFailure2;
                                        if (f2 != null) {
                                            numValueOf2 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f2.floatValue()));
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        try {
                                            JsonObject jsonObjectLIZ3 = params.LIZ();
                                            if (jsonObjectLIZ3 != null && (jsonElement2 = jsonObjectLIZ3.get("isTouchAble")) != null) {
                                                objCreateFailure3 = Boolean.valueOf(jsonElement2.getAsBoolean());
                                            } else {
                                                objCreateFailure3 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.g.cl.js.CgLynxToastEventMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure3 = ResultKt.createFailure(th3);
                                            Result.m1866constructorimpl(objCreateFailure3);
                                        }
                                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                                            objCreateFailure3 = null;
                                        }
                                        Boolean bool = (Boolean) objCreateFailure3;
                                        try {
                                            JsonObject jsonObjectLIZ4 = params.LIZ();
                                            if (jsonObjectLIZ4 != null && (jsonElement = jsonObjectLIZ4.get("duration")) != null) {
                                                objCreateFailure4 = Long.valueOf(jsonElement.getAsLong());
                                            } else {
                                                objCreateFailure4 = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.g.cl.js.CgLynxToastEventMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure4 = ResultKt.createFailure(th4);
                                            Result.m1866constructorimpl(objCreateFailure4);
                                        }
                                        if (!Result.m1872isFailureimpl(objCreateFailure4)) {
                                            obj2 = objCreateFailure4;
                                        }
                                        Long l = (Long) obj2;
                                        if (l != null && l.longValue() > 0) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = PageSessionHandleDelay.DEFAULT;
                                        }
                                        if (numValueOf != null && numValueOf2 != null) {
                                            int iIntValue = numValueOf.intValue();
                                            int iIntValue2 = numValueOf2.intValue();
                                            if (bool != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                zBooleanValue = false;
                                            }
                                            cloudGameToastController.LJIIJJI(iIntValue, iIntValue2, jLongValue, zBooleanValue);
                                        } else {
                                            C197347123a.LIZJ("fail to show lynx toast, width or height is null");
                                            CgLynxToastEventResultModel cgLynxToastEventResultModel = new CgLynxToastEventResultModel();
                                            cgLynxToastEventResultModel.LIZ(CgLynxToastEventResultModel.Code.Failed);
                                            finishWithResult(cgLynxToastEventResultModel);
                                            return;
                                        }
                                    }
                                    CgLynxToastEventResultModel cgLynxToastEventResultModel2 = new CgLynxToastEventResultModel();
                                    cgLynxToastEventResultModel2.LIZ(CgLynxToastEventResultModel.Code.Success);
                                    finishWithResult(cgLynxToastEventResultModel2);
                                    return;
                                }
                                C197347123a.LIZJ("fail to show lynx toast, type or controller is null");
                                CgLynxToastEventResultModel cgLynxToastEventResultModel3 = new CgLynxToastEventResultModel();
                                cgLynxToastEventResultModel3.LIZ(CgLynxToastEventResultModel.Code.Failed);
                                finishWithResult(cgLynxToastEventResultModel3);
                            }
                        };
                    }
                }), TuplesKt.to("cg.queryEnjoyCardInfo", new BaseStatefulMethod.Provider() { // from class: X.122W
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412710ml0<C122V, CgQueryEnjoyCardInfoResultModel>(weakReference) { // from class: X.122U
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                CGEnjoyPlayProvider cGEnjoyPlayProvider;
                                EnjoyCardPayStatus next;
                                C122V params = (C122V) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGEnjoyPlayProvider = (CGEnjoyPlayProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGEnjoyPlayProvider.class))) != null) {
                                    String strLIZ = params.LIZ();
                                    C774830UKw c774830UKw = EnjoyCardPayStatus.Companion;
                                    String strLIZIZ = params.LIZIZ();
                                    c774830UKw.getClass();
                                    Iterator<EnjoyCardPayStatus> it = EnjoyCardPayStatus.getEntries().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(next.getValue(), strLIZIZ)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    cGEnjoyPlayProvider.LJJJLZIJ(strLIZ, next, 3, new ALambdaS976S0100000_39(this, 42));
                                }
                            }
                        };
                    }
                }), TuplesKt.to("cg.watchExcitingVideo", new BaseStatefulMethod.Provider() { // from class: X.128Q
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412750ml4<C1410930mi8, CgWatchExcitingVideoResultModel>(weakReference) { // from class: X.126a
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            /* JADX WARN: Type inference failed for: r8v0, types: [X.125e] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                final CGEnjoyPlayProvider cGEnjoyPlayProvider;
                                C129K c129k;
                                InterfaceC197466127p interfaceC197466127p;
                                FragmentActivity activity;
                                Long lValueOf;
                                CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
                                C127V c127vLIZ;
                                C1410930mi8 params = (C1410930mi8) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("CgWatchExcitingVideoMethod invoke, source=");
                                sb.append(params.LIZ());
                                C197347123a.LIZLLL("CgWatchExcitingVideoMethod", StringBuilderCache.release(sb));
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGEnjoyPlayProvider = (CGEnjoyPlayProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGEnjoyPlayProvider.class))) != null) {
                                    if (cGEnjoyPlayProvider.c) {
                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", "watchExcitingVideo, isRequestingAdShow true");
                                    } else {
                                        C126Z c126zLJJJJZI = cGEnjoyPlayProvider.LJJJJZI();
                                        if (c126zLJJJJZI != null && (c129k = c126zLJJJJZI.LJIIJ) != null) {
                                            C19758012Bz c19758012Bz2 = cGEnjoyPlayProvider.a;
                                            if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
                                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                                cGEnjoyPlayProvider.c = true;
                                                ?? r8 = new C12CV() { // from class: X.125e
                                                    @Override // X.C12CV
                                                    public final void loadSuccess() {
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", "ad loadSuccess");
                                                    }

                                                    @Override // X.C12CV
                                                    public final void LJJJIL() {
                                                        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher2;
                                                        C127V c127vLIZ2;
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", "ad showSuccess");
                                                        Handler handlerLIZ = ThreadUtils.LIZ();
                                                        final CGEnjoyPlayProvider cGEnjoyPlayProvider2 = cGEnjoyPlayProvider;
                                                        handlerLIZ.postDelayed(new Runnable() { // from class: X.129X
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                cGEnjoyPlayProvider2.c = false;
                                                            }
                                                        }, ((AnonymousClass1274) cGEnjoyPlayProvider2.b.getValue()).LIZIZ());
                                                        cGEnjoyPlayProvider.d = AdPageStatus.PLAYING;
                                                        C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider.a;
                                                        if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher2 = c19758012Bz3.LIZJ) != null && (c127vLIZ2 = cGRuntimeProviderDispatcher2.LIZ()) != null) {
                                                            c127vLIZ2.onExciteVideoEvent(ExciteVideoEvent.PAGE_OPEN_SUC, null);
                                                        }
                                                    }

                                                    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
                                                    @Override // X.C12CV
                                                    public final void onClose() {
                                                        AnonymousClass1285 anonymousClass1285;
                                                        C19758012Bz c19758012Bz3;
                                                        CGQueueProvider cGQueueProvider;
                                                        CGQueueProvider cGQueueProvider2;
                                                        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher2;
                                                        C127V c127vLIZ2;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("ad close: watchComplete=");
                                                        sb2.append(booleanRef.element);
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
                                                        cGEnjoyPlayProvider.d = AdPageStatus.CLOSE;
                                                        C19758012Bz c19758012Bz4 = cGEnjoyPlayProvider.a;
                                                        if (c19758012Bz4 != null && (cGRuntimeProviderDispatcher2 = c19758012Bz4.LIZJ) != null && (c127vLIZ2 = cGRuntimeProviderDispatcher2.LIZ()) != null) {
                                                            c127vLIZ2.onExciteVideoEvent(ExciteVideoEvent.CLOSE_PAGE, new C127J(booleanRef.element));
                                                        }
                                                        ?? r6 = booleanRef.element;
                                                        if (r6 >= 1) {
                                                            CGEnjoyPlayProvider cGEnjoyPlayProvider2 = cGEnjoyPlayProvider;
                                                            cGEnjoyPlayProvider2.getClass();
                                                            String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
                                                            String string = UUID.randomUUID().toString();
                                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                            String strValueOf = String.valueOf(System.currentTimeMillis());
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("gcp_xplay_");
                                                            sb3.append(curUserId);
                                                            sb3.append('_');
                                                            sb3.append(string);
                                                            sb3.append('_');
                                                            sb3.append(strValueOf);
                                                            cGEnjoyPlayProvider2.LJJL(r6 == true ? 1 : 0, 3, StringBuilderCache.release(sb3));
                                                        }
                                                        C19758012Bz c19758012Bz5 = cGEnjoyPlayProvider.a;
                                                        if (c19758012Bz5 != null && (cGQueueProvider2 = (CGQueueProvider) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                                                            anonymousClass1285 = cGQueueProvider2.c;
                                                        } else {
                                                            anonymousClass1285 = null;
                                                        }
                                                        if ((anonymousClass1285 instanceof C127L) && (c19758012Bz3 = cGEnjoyPlayProvider.a) != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                                                            cGQueueProvider.LJJJLIIL();
                                                        }
                                                    }

                                                    @Override // X.C12CV
                                                    public final void LIZ(int i, String str) {
                                                        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher2;
                                                        C127V c127vLIZ2;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("ad showError: code=");
                                                        sb2.append(i);
                                                        sb2.append(", msg=");
                                                        sb2.append(str);
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
                                                        CGEnjoyPlayProvider cGEnjoyPlayProvider2 = cGEnjoyPlayProvider;
                                                        cGEnjoyPlayProvider2.c = false;
                                                        C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider2.a;
                                                        if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher2 = c19758012Bz3.LIZJ) != null && (c127vLIZ2 = cGRuntimeProviderDispatcher2.LIZ()) != null) {
                                                            c127vLIZ2.onExciteVideoEvent(ExciteVideoEvent.PAGE_OPEN_FAIL, new AnonymousClass1276(i, str));
                                                        }
                                                    }

                                                    @Override // X.C12CV
                                                    public final void LIZIZ(int i, String str) {
                                                        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher2;
                                                        C127V c127vLIZ2;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("ad loadError: code=");
                                                        sb2.append(i);
                                                        sb2.append(", msg=");
                                                        sb2.append(str);
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
                                                        CGEnjoyPlayProvider cGEnjoyPlayProvider2 = cGEnjoyPlayProvider;
                                                        cGEnjoyPlayProvider2.c = false;
                                                        C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider2.a;
                                                        if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher2 = c19758012Bz3.LIZJ) != null && (c127vLIZ2 = cGRuntimeProviderDispatcher2.LIZ()) != null) {
                                                            c127vLIZ2.onExciteVideoEvent(ExciteVideoEvent.PAGE_OPEN_FAIL, new AnonymousClass1276(i, str));
                                                        }
                                                    }

                                                    @Override // X.C12CV
                                                    public final void LIZJ(int i, int i2) {
                                                        CGQueueProvider cGQueueProvider;
                                                        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher2;
                                                        C127V c127vLIZ2;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("ad onComplete: watchTime=");
                                                        sb2.append(i);
                                                        sb2.append(", inspireTime=");
                                                        sb2.append(i2);
                                                        C197347123a.LIZLLL("CGEnjoyPlayProvider", StringBuilderCache.release(sb2));
                                                        if (i >= i2) {
                                                            booleanRef.element = true;
                                                            C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider.a;
                                                            if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher2 = c19758012Bz3.LIZJ) != null && (c127vLIZ2 = cGRuntimeProviderDispatcher2.LIZ()) != null) {
                                                                c127vLIZ2.onExciteVideoEvent(ExciteVideoEvent.COUNT_DOWN_END, null);
                                                            }
                                                            C19758012Bz c19758012Bz4 = cGEnjoyPlayProvider.a;
                                                            if (c19758012Bz4 != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null && (cGQueueProvider.c instanceof C127L)) {
                                                                cGQueueProvider.LJJJLZIJ(true, false);
                                                            }
                                                            cGEnjoyPlayProvider.d = AdPageStatus.PLAYING_COUNT_DOWN;
                                                        }
                                                    }
                                                };
                                                C126Z c126zLJJJJZI2 = cGEnjoyPlayProvider.LJJJJZI();
                                                if (c126zLJJJJZI2 != null) {
                                                    lValueOf = Long.valueOf(c126zLJJJJZI2.LJIIJJI);
                                                } else {
                                                    lValueOf = null;
                                                }
                                                String str = c129k.LIZ;
                                                String str2 = "";
                                                if (str == null) {
                                                    str = "";
                                                }
                                                int i = c129k.LIZJ;
                                                String str3 = c129k.LIZIZ;
                                                if (str3 != null) {
                                                    str2 = str3;
                                                }
                                                long j = c129k.LIZLLL;
                                                AnonymousClass1282 anonymousClass1282 = new AnonymousClass1282();
                                                anonymousClass1282.LIZ = Boolean.FALSE;
                                                anonymousClass1282.LIZIZ = "{{countdown}}秒后可获得时长";
                                                anonymousClass1282.LIZJ = "领取成功";
                                                anonymousClass1282.LIZLLL = "再看{{countdown}}秒";
                                                anonymousClass1282.LJ = ((AnonymousClass1274) cGEnjoyPlayProvider.b.getValue()).LIZ();
                                                if (lValueOf != null) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("可领取");
                                                    sb2.append((long) Math.ceil(lValueOf.longValue() / 60.0d));
                                                    sb2.append("分钟免费时长");
                                                    anonymousClass1282.LJFF = StringBuilderCache.release(sb2);
                                                }
                                                C12CS c12cs = new C12CS(str, i, str2, j, anonymousClass1282, r8);
                                                C19758012Bz c19758012Bz3 = cGEnjoyPlayProvider.a;
                                                if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher = c19758012Bz3.LIZJ) != null && (c127vLIZ = cGRuntimeProviderDispatcher.LIZ()) != null) {
                                                    c127vLIZ.onExciteVideoEvent(ExciteVideoEvent.START_REQ_AD, null);
                                                }
                                                HostProxy.getHostService().getCloudGameService().LLIIL(activity, c12cs);
                                            } else {
                                                C197347123a.LIZLLL("CGEnjoyPlayProvider", "watchExicitingVideo, but activity is null");
                                            }
                                        } else {
                                            C197347123a.LIZLLL("CGEnjoyPlayProvider", "watchExcitingVideo, but excitingVideoModel is null");
                                        }
                                    }
                                }
                                CgWatchExcitingVideoResultModel cgWatchExcitingVideoResultModel = new CgWatchExcitingVideoResultModel();
                                cgWatchExcitingVideoResultModel.LIZ(CgWatchExcitingVideoResultModel.Code.Success);
                                finishWithResult(cgWatchExcitingVideoResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("getXplayCommonParam", new BaseStatefulMethod.Provider() { // from class: X.128b
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final WeakReference<C19758012Bz> weakReference2 = weakReference;
                        return new AbstractC1415070moo<JsonObject, GetXplayCommonParamResultModel>(weakReference2) { // from class: X.128f
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(weakReference2, "runtime");
                                this.a = weakReference2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v10, types: [X.128p] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                C124W c124w;
                                CGMapPlayProvider cGMapPlayProvider;
                                String str;
                                CGRuntimeContextProvider cGRuntimeContextProvider2;
                                CloudGameStartParam cloudGameStartParam;
                                JSONObject jSONObject;
                                String strOptString;
                                CGRuntimeProvider cGRuntimeProvider;
                                CloudGameFloatViewHelper cloudGameFloatViewHelper;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                try {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    C19758012Bz c19758012Bz = this.a.get();
                                    if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cloudGameFloatViewHelper = cGRuntimeProvider.LJJIJL().LIZJ) != null) {
                                        linkedHashMap.put("definition", cloudGameFloatViewHelper.LJIILL());
                                    }
                                    C19758012Bz c19758012Bz2 = this.a.get();
                                    String str2 = "";
                                    if (c19758012Bz2 != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider2.b) != null && (jSONObject = cloudGameStartParam.LJJIJIIJIL) != null && (strOptString = jSONObject.optString("source_name", "")) != null) {
                                        str2 = strOptString;
                                    }
                                    linkedHashMap.put("source_name", str2);
                                    C19758012Bz c19758012Bz3 = this.a.get();
                                    if (c19758012Bz3 != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null && ((str = cGMapPlayProvider.d) != null || (str = cGMapPlayProvider.c) != null)) {
                                        linkedHashMap.put("target_gift_package_id", str);
                                    }
                                    C19758012Bz c19758012Bz4 = this.a.get();
                                    if (c19758012Bz4 != null && (c124w = (C124W) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                                        linkedHashMap.putAll(c124w.LJJJJZI());
                                    }
                                    String json = C19776212Iz.LIZ.create().toJson(linkedHashMap);
                                    GetXplayCommonParamResultModel getXplayCommonParamResultModel = new GetXplayCommonParamResultModel();
                                    getXplayCommonParamResultModel.LIZ(GetXplayCommonParamResultModel.Code.Success);
                                    ?? r1 = new Object() { // from class: X.128p

                                        @SerializedName("commonParams")
                                        public JsonObject LIZ;

                                        public final void LIZ(JsonObject jsonObject) {
                                            this.LIZ = jsonObject;
                                        }
                                    };
                                    r1.LIZ(C19776212Iz.LIZLLL.parse(json).getAsJsonObject());
                                    getXplayCommonParamResultModel.LIZIZ(r1);
                                    finishWithResult(getXplayCommonParamResultModel);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.g.cl.js.get107", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                    C197347123a.LIZIZ("GetXplayCommonParamsMethod", "Error getting common track data from JSB", th);
                                    GetXplayCommonParamResultModel getXplayCommonParamResultModel2 = new GetXplayCommonParamResultModel();
                                    getXplayCommonParamResultModel2.LIZ(GetXplayCommonParamResultModel.Code.Failed);
                                    getXplayCommonParamResultModel2.LIZJ("Error in getting common track data");
                                    finishWithResult(getXplayCommonParamResultModel2);
                                }
                            }
                        };
                    }
                }), TuplesKt.to("getXPlayDownloadInfo", new BaseStatefulMethod.Provider() { // from class: X.1220
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C197318121x(weakReference);
                    }
                }), TuplesKt.to("cg.downloadMediaToAlbum", new BaseStatefulMethod.Provider() { // from class: X.0PI7
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final WeakReference<C19758012Bz> weakReference2 = weakReference;
                        return new C0Q0Y<C0PI9, CgDownloadMediaToAlbumResultModel>(weakReference2) { // from class: X.0PI8
                            public final WeakReference<C19758012Bz> a;
                            public final TokenCert b;

                            {
                                Intrinsics.checkNotNullParameter(weakReference2, "runtime");
                                this.a = weakReference2;
                                this.b = TokenCert.Companion.with("bpea-game_xplay_downloadMediaToAlbum_jsb_storage_permission");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v9, types: [X.0PFP] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                CGDownloadMediaType cGDownloadMediaType;
                                CGAlbumSaveProvider cGAlbumSaveProvider;
                                C0PI9 params = (C0PI9) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZIZ = params.LIZIZ();
                                C0PIA c0pia = CGDownloadMediaType.Companion;
                                Integer numLIZ = params.LIZ();
                                c0pia.getClass();
                                CGDownloadMediaType[] cGDownloadMediaTypeArrValues = CGDownloadMediaType.values();
                                int length = cGDownloadMediaTypeArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        cGDownloadMediaType = cGDownloadMediaTypeArrValues[i];
                                        int type = cGDownloadMediaType.getType();
                                        if (numLIZ != null && type == numLIZ.intValue()) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    } else {
                                        cGDownloadMediaType = null;
                                        break;
                                    }
                                }
                                if (strLIZIZ != null && strLIZIZ.length() != 0 && cGDownloadMediaType != null) {
                                    C19758012Bz c19758012Bz = this.a.get();
                                    if (c19758012Bz != null && (cGAlbumSaveProvider = (CGAlbumSaveProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGAlbumSaveProvider.class))) != 0) {
                                        cGAlbumSaveProvider.LJJJLIIL(strLIZIZ, cGDownloadMediaType, this.b, new InterfaceC197322122b() { // from class: X.0PFP
                                            @Override // X.InterfaceC197322122b
                                            public final void LIZ() {
                                            }

                                            @Override // X.InterfaceC197322122b
                                            public final void onProgress(int i2, float f) {
                                            }

                                            @Override // X.InterfaceC197322122b
                                            public final void cancel() {
                                                C0PI8 c0pi8 = this.LIZ;
                                                c0pi8.getClass();
                                                CgDownloadMediaToAlbumResultModel cgDownloadMediaToAlbumResultModel = new CgDownloadMediaToAlbumResultModel();
                                                cgDownloadMediaToAlbumResultModel.LIZ(CgDownloadMediaToAlbumResultModel.Code.Failed);
                                                cgDownloadMediaToAlbumResultModel.LIZIZ("user_cancel");
                                                c0pi8.finishWithResult(cgDownloadMediaToAlbumResultModel);
                                            }

                                            @Override // X.InterfaceC197322122b
                                            public final void onSuccess() {
                                                C0PI8 c0pi8 = this.LIZ;
                                                c0pi8.getClass();
                                                CgDownloadMediaToAlbumResultModel cgDownloadMediaToAlbumResultModel = new CgDownloadMediaToAlbumResultModel();
                                                cgDownloadMediaToAlbumResultModel.LIZ(CgDownloadMediaToAlbumResultModel.Code.Success);
                                                cgDownloadMediaToAlbumResultModel.LIZIZ("success");
                                                c0pi8.finishWithResult(cgDownloadMediaToAlbumResultModel);
                                            }

                                            @Override // X.InterfaceC197322122b
                                            public final void onFail(int i2, String msg) {
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                if (i2 == 4) {
                                                    msg = "no_permission";
                                                }
                                                C0PI8 c0pi8 = this.LIZ;
                                                c0pi8.getClass();
                                                CgDownloadMediaToAlbumResultModel cgDownloadMediaToAlbumResultModel = new CgDownloadMediaToAlbumResultModel();
                                                cgDownloadMediaToAlbumResultModel.LIZ(CgDownloadMediaToAlbumResultModel.Code.Failed);
                                                cgDownloadMediaToAlbumResultModel.LIZIZ(msg);
                                                c0pi8.finishWithResult(cgDownloadMediaToAlbumResultModel);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                CgDownloadMediaToAlbumResultModel cgDownloadMediaToAlbumResultModel = new CgDownloadMediaToAlbumResultModel();
                                cgDownloadMediaToAlbumResultModel.LIZ(CgDownloadMediaToAlbumResultModel.Code.Failed);
                                cgDownloadMediaToAlbumResultModel.LIZIZ("request_param_err");
                                finishWithResult(cgDownloadMediaToAlbumResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("cg.getMapPlayData", new BaseStatefulMethod.Provider() { // from class: X.128c
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final WeakReference<C19758012Bz> weakReference2 = weakReference;
                        return new AbstractC1414980mof<JsonObject, CgGetMapPlayDataResultModel>(weakReference2) { // from class: X.129Y
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(weakReference2, "runtime");
                                this.a = weakReference2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v18, types: [X.129b] */
                            /* JADX WARN: Type inference failed for: r2v0, types: [X.129a] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                VideoRecord videoRecord;
                                String recordId;
                                Long lValueOf;
                                Long lValueOf2;
                                Integer numValueOf;
                                String tos;
                                Long lValueOf3;
                                Integer numValueOf2;
                                CGRuntimeProvider cGRuntimeProvider;
                                CGMapJumpEditorTool cGMapJumpEditorTool;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                String str = null;
                                if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cGMapJumpEditorTool = cGRuntimeProvider.LJJIJL().LJIILLIIL) != null) {
                                    videoRecord = cGMapJumpEditorTool.g;
                                } else {
                                    videoRecord = null;
                                }
                                ?? r2 = new Object() { // from class: X.129a

                                    @SerializedName("recordId")
                                    public String LIZ;

                                    @SerializedName("startRecordTime")
                                    public Number LIZIZ;

                                    @SerializedName("maxSupportRecordTime")
                                    public Number LIZJ;

                                    @SerializedName("status")
                                    public Number LIZLLL;

                                    @SerializedName("url")
                                    public String LJ;

                                    @SerializedName("size")
                                    public Number LJFF;

                                    @SerializedName("code")
                                    public Number LJI;

                                    @SerializedName("errorMsg")
                                    public String LJII;

                                    public final void LIZ(Number number) {
                                        this.LJI = number;
                                    }

                                    public final void LIZIZ(String str2) {
                                        this.LJII = str2;
                                    }

                                    public final void LIZJ(Number number) {
                                        this.LIZJ = number;
                                    }

                                    public final void LIZLLL(String str2) {
                                        this.LIZ = str2;
                                    }

                                    public final void LJ(Number number) {
                                        this.LJFF = number;
                                    }

                                    public final void LJFF(Number number) {
                                        this.LIZIZ = number;
                                    }

                                    public final void LJI(Number number) {
                                        this.LIZLLL = number;
                                    }

                                    public final void LJII(String str2) {
                                        this.LJ = str2;
                                    }
                                };
                                if (videoRecord != null) {
                                    recordId = videoRecord.getRecordId();
                                } else {
                                    recordId = null;
                                }
                                r2.LIZLLL(recordId);
                                if (videoRecord != null) {
                                    lValueOf = Long.valueOf(videoRecord.getStartRecordTime());
                                } else {
                                    lValueOf = null;
                                }
                                r2.LJFF(lValueOf);
                                if (videoRecord != null) {
                                    lValueOf2 = Long.valueOf(videoRecord.LIZJ);
                                } else {
                                    lValueOf2 = null;
                                }
                                r2.LIZJ(lValueOf2);
                                if (videoRecord != null) {
                                    numValueOf = Integer.valueOf(videoRecord.LIZLLL);
                                } else {
                                    numValueOf = null;
                                }
                                r2.LJI(numValueOf);
                                if (videoRecord != null) {
                                    tos = videoRecord.getTos();
                                } else {
                                    tos = null;
                                }
                                r2.LJII(tos);
                                if (videoRecord != null) {
                                    lValueOf3 = Long.valueOf(videoRecord.getSize());
                                } else {
                                    lValueOf3 = null;
                                }
                                r2.LJ(lValueOf3);
                                if (videoRecord != null) {
                                    numValueOf2 = Integer.valueOf(videoRecord.LJI);
                                } else {
                                    numValueOf2 = null;
                                }
                                r2.LIZ(numValueOf2);
                                if (videoRecord != null) {
                                    str = videoRecord.LJII;
                                }
                                r2.LIZIZ(str);
                                CgGetMapPlayDataResultModel cgGetMapPlayDataResultModel = new CgGetMapPlayDataResultModel();
                                cgGetMapPlayDataResultModel.LIZ(CgGetMapPlayDataResultModel.Code.Success);
                                ?? r0 = new Object() { // from class: X.129b

                                    @SerializedName("record")
                                    public C197503129a LIZ;

                                    public final void LIZ(C197503129a c197503129a) {
                                        this.LIZ = c197503129a;
                                    }
                                };
                                r0.LIZ(r2);
                                cgGetMapPlayDataResultModel.LIZIZ(r0);
                                finishWithResult(cgGetMapPlayDataResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("cg.mapUploadLocalMedia", new BaseStatefulMethod.Provider() { // from class: X.0moj
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1415000moh<JsonObject, CgMapUploadLocalMediaResultModel>() { // from class: X.0moi
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.0mol
                                });
                                CgMapUploadLocalMediaResultModel cgMapUploadLocalMediaResultModel = new CgMapUploadLocalMediaResultModel();
                                cgMapUploadLocalMediaResultModel.LIZ(CgMapUploadLocalMediaResultModel.Code.Success);
                                finishWithResult(cgMapUploadLocalMediaResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("cg.backendQueue", new BaseStatefulMethod.Provider() { // from class: X.128H
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1414850moS<JsonObject, CgBackendQueueResultModel>(weakReference) { // from class: X.125u
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) throws JSONException {
                                CgBackendQueueResultModel.Code code;
                                CGQueueProvider cGQueueProvider;
                                boolean z;
                                CGCoreProvider cGCoreProvider;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                Boolean boolValueOf = null;
                                if (c19758012Bz != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                                    if (!(cGQueueProvider.c instanceof C127K)) {
                                        z = false;
                                    } else {
                                        C197407125i c197407125iLIZ = C124N.LIZ(cGQueueProvider);
                                        if (c197407125iLIZ != null) {
                                            c197407125iLIZ.LJJJLL(CGQueueMonitor.QueueAction.BACKEND_QUEUE);
                                        }
                                        C19758012Bz c19758012Bz2 = cGQueueProvider.a;
                                        if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                                            cGCoreProvider.LJJJJZI(CloudGameCloseReason.Companion.fromSuc("backend_queue", CloudGameCloseStatus.USER_STOP), true);
                                        }
                                        z = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z);
                                }
                                CgBackendQueueResultModel cgBackendQueueResultModel = new CgBackendQueueResultModel();
                                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                    code = CgBackendQueueResultModel.Code.Success;
                                } else {
                                    code = CgBackendQueueResultModel.Code.Failed;
                                }
                                cgBackendQueueResultModel.LIZ(code);
                                finishWithResult(cgBackendQueueResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("cg.restartGame", new BaseStatefulMethod.Provider() { // from class: X.128I
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412720ml1<C127R, CgRestartGameResultModel>(weakReference) { // from class: X.126L
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                CGInitProvider cGInitProvider;
                                WeakReference<C12A2> weakReference2;
                                C12A2 c12a2;
                                CGCoreProvider cGCoreProvider;
                                CGRuntimeContextProvider cGRuntimeContextProvider2;
                                CloudGameStartParam cloudGameStartParam;
                                C19758012Bz c19758012Bz;
                                CGRuntimeProvider cGRuntimeProvider;
                                Boolean boolLIZ;
                                C127R params = (C127R) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZIZ = params.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "";
                                }
                                C19758012Bz c19758012Bz2 = this.a.get();
                                if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && cGCoreProvider.LJJLI()) {
                                    C19758012Bz c19758012Bz3 = this.a.get();
                                    if (c19758012Bz3 != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider2.b) != null && (c19758012Bz = this.a.get()) != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                                        C12AB c12ab = new C12AB();
                                        C0UM3 c0um3LIZ = params.LIZ();
                                        if (c0um3LIZ != null && (boolLIZ = c0um3LIZ.LIZ()) != null) {
                                            c12ab.LIZIZ = boolLIZ.booleanValue();
                                        }
                                        if (Intrinsics.areEqual(params.LIZIZ(), "account_upgrade")) {
                                            c12ab.LIZ = true;
                                        }
                                        cGRuntimeProvider.LJIIIIZZ(cloudGameStartParam, strLIZIZ, c12ab);
                                    }
                                } else {
                                    C19758012Bz c19758012Bz4 = this.a.get();
                                    if (c19758012Bz4 != null && (cGInitProvider = (CGInitProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null && (weakReference2 = cGInitProvider.d) != null && (c12a2 = weakReference2.get()) != null) {
                                        c12a2.LLLLLLLLLL(strLIZIZ);
                                    }
                                }
                                CgRestartGameResultModel cgRestartGameResultModel = new CgRestartGameResultModel();
                                cgRestartGameResultModel.LIZ(CgRestartGameResultModel.Code.Success);
                                finishWithResult(cgRestartGameResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("cg.hideKeyboard", new BaseStatefulMethod.Provider() { // from class: X.0PHg
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667520Q0d<JsonObject, CgHideKeyboardResultModel>(weakReference) { // from class: X.0PHc
                            public final WeakReference<C19758012Bz> a;

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                CGCoreProvider cGCoreProvider;
                                IXPlayApiForLive iXPlayApiForLive;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
                                    iXPlayApiForLive.hideKeyboard();
                                    CgHideKeyboardResultModel cgHideKeyboardResultModel = new CgHideKeyboardResultModel();
                                    cgHideKeyboardResultModel.LIZ(CgHideKeyboardResultModel.Code.Success);
                                    finishWithResult(cgHideKeyboardResultModel);
                                    return;
                                }
                                CgHideKeyboardResultModel cgHideKeyboardResultModel2 = new CgHideKeyboardResultModel();
                                cgHideKeyboardResultModel2.LIZ(CgHideKeyboardResultModel.Code.Failed);
                                cgHideKeyboardResultModel2.LIZIZ("xplayApi is null");
                                finishWithResult(cgHideKeyboardResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.setXplayDebugInfo", new BaseStatefulMethod.Provider() { // from class: X.128d
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final WeakReference<C19758012Bz> weakReference2 = weakReference;
                        return new AbstractC1412740ml3<C197486128j, CgSetXplayDebugInfoResultModel>(weakReference2) { // from class: X.128e
                            public final WeakReference<C19758012Bz> a;

                            public final XplayDebugComponent LJIIIIZZ() {
                                C197408125j c197408125j;
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (c197408125j = (C197408125j) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null) {
                                    return c197408125j.b;
                                }
                                return null;
                            }

                            public final String LJIIIZ() {
                                CGRuntimeContextProvider cGRuntimeContextProvider2;
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                                    return cGRuntimeContextProvider2.LJJJJZI();
                                }
                                return null;
                            }

                            {
                                Intrinsics.checkNotNullParameter(weakReference2, "runtime");
                                this.a = weakReference2;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) throws JSONException {
                                Integer numLIZ;
                                String strLJIIIZ;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ2;
                                String strLJIIIZ2;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ3;
                                IXPlayApiForLive iXPlayApiForLive;
                                CloudGameFloatViewHelper cloudGameFloatViewHelper;
                                IXPlayApiForLive.IResolutionInfo iResolutionInfo;
                                List<IXPlayApiForLive.IResolutionInfo> supportResolutionInfos;
                                Object next;
                                CGRuntimeProvider cGRuntimeProvider;
                                IXPlayApiForLive iXPlayApiForLive2;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ4;
                                C197484128h c197484128hLIZJ;
                                boolean z;
                                int iIntValue;
                                CGCoreProvider cGCoreProvider;
                                C197486128j params = (C197486128j) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strLIZLLL = params.LIZLLL();
                                Integer numLIZ2 = params.LIZ();
                                if (strLIZLLL != null && numLIZ2 != null) {
                                    String strLIZLLL2 = params.LIZLLL();
                                    if (Intrinsics.areEqual(strLIZLLL2, "streaming")) {
                                        Integer numLIZ3 = params.LIZ();
                                        int iIntValue2 = 0;
                                        if (numLIZ3 != null) {
                                            if (numLIZ3.intValue() == 1) {
                                                C197489128m c197489128mLIZIZ = params.LIZIZ();
                                                if (c197489128mLIZIZ == null) {
                                                    C197347123a.LIZLLL("CgSetXplayDebugInfoMethod", "saveStreamInfo, streamInfo null");
                                                } else {
                                                    C19758012Bz c19758012Bz = this.a.get();
                                                    if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                                                        iXPlayApiForLive2 = cGCoreProvider.c;
                                                    } else {
                                                        iXPlayApiForLive2 = null;
                                                    }
                                                    String strLJIIIZ3 = LJIIIZ();
                                                    if (strLJIIIZ3 != null && (xplayDebugComponentLJIIIIZZ4 = LJIIIIZZ()) != null && (c197484128hLIZJ = xplayDebugComponentLJIIIIZZ4.LIZJ()) != null) {
                                                        Integer numLIZ4 = c197489128mLIZIZ.LIZ();
                                                        Integer numLIZIZ = c197489128mLIZIZ.LIZIZ();
                                                        String strLIZJ = c197489128mLIZIZ.LIZJ();
                                                        AnonymousClass1275 anonymousClass1275 = new AnonymousClass1275(numLIZ4, numLIZIZ, strLIZJ);
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("save, gameId=");
                                                        sb.append(strLJIIIZ3);
                                                        sb.append(", info=");
                                                        sb.append(anonymousClass1275);
                                                        sb.append(", xplayApi is null=");
                                                        if (iXPlayApiForLive2 == null) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        sb.append(z);
                                                        C197347123a.LIZLLL("StreamPlugin", StringBuilderCache.release(sb));
                                                        if (numLIZ4 != null && numLIZ4.intValue() > 0) {
                                                            XplayDebugUtil.LIZIZ().storeInt(XplayDebugUtil.LIZ(strLJIIIZ3, "bitrate"), numLIZ4.intValue());
                                                            c197484128hLIZJ.LIZ.LIZIZ(numLIZ4.intValue());
                                                        } else {
                                                            XplayDebugUtil.LIZIZ().erase(XplayDebugUtil.LIZ(strLJIIIZ3, "bitrate"));
                                                        }
                                                        if (numLIZIZ != null && numLIZIZ.intValue() > 0) {
                                                            XplayDebugUtil.LIZIZ().storeInt(XplayDebugUtil.LIZ(strLJIIIZ3, "fps"), numLIZIZ.intValue());
                                                            c197484128hLIZJ.LIZ.LIZ(numLIZIZ.intValue());
                                                        } else {
                                                            XplayDebugUtil.LIZIZ().erase(XplayDebugUtil.LIZ(strLJIIIZ3, "fps"));
                                                        }
                                                        if (strLIZJ != null && UtilsKt.LIZIZ(strLIZJ)) {
                                                            XplayDebugUtil.LIZIZ().storeString(XplayDebugUtil.LIZ(strLJIIIZ3, "resolution"), strLIZJ);
                                                        } else {
                                                            XplayDebugUtil.LIZIZ().erase(XplayDebugUtil.LIZ(strLJIIIZ3, "resolution"));
                                                        }
                                                        if (iXPlayApiForLive2 != null) {
                                                            iXPlayApiForLive2.LJIIJ(true);
                                                            if (numLIZIZ != null && numLIZIZ.intValue() > 0) {
                                                                iIntValue = numLIZIZ.intValue();
                                                            } else {
                                                                iIntValue = 0;
                                                            }
                                                            if (numLIZ4 != null && numLIZ4.intValue() > 0) {
                                                                iIntValue2 = numLIZ4.intValue();
                                                            }
                                                            iXPlayApiForLive2.LIZ(iIntValue, iIntValue2);
                                                        }
                                                    }
                                                }
                                            } else if (numLIZ3.intValue() == 2 && (strLJIIIZ2 = LJIIIZ()) != null && (xplayDebugComponentLJIIIIZZ3 = LJIIIIZZ()) != null && xplayDebugComponentLJIIIIZZ3.LIZJ() != null) {
                                                C19758012Bz c19758012Bz2 = this.a.get();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("clear, gameId=");
                                                sb2.append(strLJIIIZ2);
                                                C197347123a.LIZLLL("StreamPlugin", StringBuilderCache.release(sb2));
                                                Keva kevaLIZIZ = XplayDebugUtil.LIZIZ();
                                                kevaLIZIZ.erase(XplayDebugUtil.LIZ(strLJIIIZ2, "bitrate"));
                                                kevaLIZIZ.erase(XplayDebugUtil.LIZ(strLJIIIZ2, "fps"));
                                                kevaLIZIZ.erase(XplayDebugUtil.LIZ(strLJIIIZ2, "resolution"));
                                                if (c19758012Bz2 != null) {
                                                    CGCoreProvider cGCoreProvider2 = (CGCoreProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class));
                                                    if (cGCoreProvider2 != null) {
                                                        iXPlayApiForLive = cGCoreProvider2.c;
                                                        if (iXPlayApiForLive != null) {
                                                            iXPlayApiForLive.LJIIJ(false);
                                                        }
                                                    } else {
                                                        iXPlayApiForLive = null;
                                                    }
                                                    if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                                                        cloudGameFloatViewHelper = cGRuntimeProvider.LJJIJL().LIZJ;
                                                    } else {
                                                        cloudGameFloatViewHelper = null;
                                                    }
                                                    if (iXPlayApiForLive != null && cloudGameFloatViewHelper != null) {
                                                        ResolutionInfoContext resolutionInfoContext = iXPlayApiForLive.getResolutionInfoContext();
                                                        if (resolutionInfoContext != null && (supportResolutionInfos = resolutionInfoContext.getSupportResolutionInfos()) != null) {
                                                            Iterator<T> it = supportResolutionInfos.iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    next = it.next();
                                                                    IXPlayApiForLive.IResolutionInfo iResolutionInfo2 = (IXPlayApiForLive.IResolutionInfo) next;
                                                                    if ((iResolutionInfo2 instanceof IXPlayApiForLive.VirtualResolutionInfo) && ((IXPlayApiForLive.VirtualResolutionInfo) iResolutionInfo2).getVirtualType() == 1) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    next = null;
                                                                    break;
                                                                }
                                                            }
                                                            iResolutionInfo = (IXPlayApiForLive.IResolutionInfo) next;
                                                        } else {
                                                            iResolutionInfo = null;
                                                        }
                                                        iXPlayApiForLive.switchResolution(iResolutionInfo);
                                                        KProperty<Object>[] kPropertyArr = CloudGameFloatViewHelper.z;
                                                        cloudGameFloatViewHelper.LJIJJ(0, true);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (Intrinsics.areEqual(strLIZLLL2, "supplier") && (numLIZ = params.LIZ()) != null) {
                                        if (numLIZ.intValue() == 1) {
                                            C129E c129eLIZJ = params.LIZJ();
                                            if (c129eLIZJ == null) {
                                                C197347123a.LIZLLL("CgSetXplayDebugInfoMethod", "saveSupplierInfo, streamInfo null");
                                            } else {
                                                String strLJIIIZ4 = LJIIIZ();
                                                if (strLJIIIZ4 != null && (xplayDebugComponentLJIIIIZZ2 = LJIIIIZZ()) != null && xplayDebugComponentLJIIIIZZ2.LIZJ.getValue() != null) {
                                                    Integer numLIZ5 = c129eLIZJ.LIZ();
                                                    C0CVL c0cvl = new C0CVL(numLIZ5);
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("save, gameId=");
                                                    sb3.append(strLJIIIZ4);
                                                    sb3.append(", supplierSdkInfo=");
                                                    sb3.append(c0cvl);
                                                    C197347123a.LIZLLL("SupplierSdkPlugin", StringBuilderCache.release(sb3));
                                                    if (numLIZ5 != null && numLIZ5.intValue() > 0) {
                                                        XplayDebugUtil.LIZIZ().storeInt(XplayDebugUtil.LIZ(strLJIIIZ4, "supplier_sdk"), numLIZ5.intValue());
                                                    } else {
                                                        XplayDebugUtil.LIZIZ().erase(XplayDebugUtil.LIZ(strLJIIIZ4, "supplier_sdk"));
                                                    }
                                                }
                                            }
                                        } else if (numLIZ.intValue() == 2 && (strLJIIIZ = LJIIIZ()) != null && (xplayDebugComponentLJIIIIZZ = LJIIIIZZ()) != null && xplayDebugComponentLJIIIIZZ.LIZJ.getValue() != null) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("clear, gameId=");
                                            sb4.append(strLJIIIZ);
                                            C197347123a.LIZLLL("SupplierSdkPlugin", StringBuilderCache.release(sb4));
                                            XplayDebugUtil.LIZIZ().erase(XplayDebugUtil.LIZ(strLJIIIZ, "supplier_sdk"));
                                        }
                                    }
                                    CgSetXplayDebugInfoResultModel cgSetXplayDebugInfoResultModel = new CgSetXplayDebugInfoResultModel();
                                    cgSetXplayDebugInfoResultModel.LIZ(CgSetXplayDebugInfoResultModel.Code.Success);
                                    finishWithResult(cgSetXplayDebugInfoResultModel);
                                    return;
                                }
                                CgSetXplayDebugInfoResultModel cgSetXplayDebugInfoResultModel2 = new CgSetXplayDebugInfoResultModel();
                                cgSetXplayDebugInfoResultModel2.LIZ(CgSetXplayDebugInfoResultModel.Code.Failed);
                                finishWithResult(cgSetXplayDebugInfoResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("cg.getXplayDebugInfo", new BaseStatefulMethod.Provider() { // from class: X.128n
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1414990mog<JsonObject, CgGetXplayDebugInfoResultModel>(weakReference) { // from class: X.128g
                            public final WeakReference<C19758012Bz> a;

                            public final XplayDebugComponent LJIIIIZZ() {
                                C197408125j c197408125j;
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (c197408125j = (C197408125j) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null) {
                                    return c197408125j.b;
                                }
                                return null;
                            }

                            public final String LJIIIZ() {
                                CGRuntimeContextProvider cGRuntimeContextProvider2;
                                C19758012Bz c19758012Bz = this.a.get();
                                if (c19758012Bz != null && (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                                    return cGRuntimeContextProvider2.LJJJJZI();
                                }
                                return null;
                            }

                            {
                                Intrinsics.checkNotNullParameter(runtime, "runtime");
                                this.a = runtime;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v4, types: [X.128k] */
                            /* JADX WARN: Type inference failed for: r3v2, types: [X.128o] */
                            /* JADX WARN: Type inference failed for: r4v0, types: [X.128l] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                C197487128k c197487128k;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ;
                                C0CVL c0cvlLIZ;
                                XplayDebugComponent xplayDebugComponentLJIIIIZZ2;
                                AnonymousClass1275 anonymousClass1275LIZ;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                CgGetXplayDebugInfoResultModel cgGetXplayDebugInfoResultModel = new CgGetXplayDebugInfoResultModel();
                                cgGetXplayDebugInfoResultModel.LIZ(CgGetXplayDebugInfoResultModel.Code.Success);
                                ?? r4 = new Object() { // from class: X.128l

                                    @SerializedName("streamingInfo")
                                    public C197487128k LIZ;

                                    @SerializedName("supplierSdkInfo")
                                    public C197491128o LIZIZ;

                                    public final void LIZ(C197487128k c197487128k2) {
                                        this.LIZ = c197487128k2;
                                    }

                                    public final void LIZIZ(C197491128o c197491128o) {
                                        this.LIZIZ = c197491128o;
                                    }
                                };
                                String strLJIIIZ = LJIIIZ();
                                C197491128o c197491128o = null;
                                c197491128o = null;
                                c197491128o = null;
                                c197491128o = null;
                                if (strLJIIIZ != null && (xplayDebugComponentLJIIIIZZ2 = LJIIIIZZ()) != null && xplayDebugComponentLJIIIIZZ2.LIZJ() != null && (anonymousClass1275LIZ = C197484128h.LIZ(strLJIIIZ)) != null) {
                                    ?? r1 = new Object() { // from class: X.128k

                                        @SerializedName("bitrate")
                                        public Number LIZ;

                                        @SerializedName("fps")
                                        public Number LIZIZ;

                                        @SerializedName("resolution")
                                        public String LIZJ;

                                        public final void LIZ(Number number) {
                                            this.LIZ = number;
                                        }

                                        public final void LIZIZ(Number number) {
                                            this.LIZIZ = number;
                                        }

                                        public final void LIZJ(String str) {
                                            this.LIZJ = str;
                                        }
                                    };
                                    r1.LIZ(anonymousClass1275LIZ.LIZ);
                                    r1.LIZIZ(anonymousClass1275LIZ.LIZIZ);
                                    r1.LIZJ(anonymousClass1275LIZ.LIZJ);
                                    c197487128k = r1;
                                } else {
                                    c197487128k = null;
                                }
                                r4.LIZ(c197487128k);
                                String strLJIIIZ2 = LJIIIZ();
                                if (strLJIIIZ2 != null && (xplayDebugComponentLJIIIIZZ = LJIIIIZZ()) != null && xplayDebugComponentLJIIIIZZ.LIZJ.getValue() != null && (c0cvlLIZ = C197485128i.LIZ(strLJIIIZ2)) != null) {
                                    ?? r3 = new Object() { // from class: X.128o

                                        @SerializedName("supplier")
                                        public Number LIZ;

                                        public final void LIZ(Number number) {
                                            this.LIZ = number;
                                        }
                                    };
                                    r3.LIZ(c0cvlLIZ.LIZ);
                                    c197491128o = r3;
                                }
                                r4.LIZIZ(c197491128o);
                                cgGetXplayDebugInfoResultModel.LIZIZ(r4);
                                finishWithResult(cgGetXplayDebugInfoResultModel);
                            }
                        };
                    }
                }));
                if (C129D.LIZ.getValue().LJ()) {
                    mapMutableMapOf.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("jumpFullXPlay", new BaseStatefulMethod.Provider() { // from class: X.124K
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C124G(weakReference);
                        }
                    }), TuplesKt.to("getXplayRunningParam", new BaseStatefulMethod.Provider() { // from class: X.128X
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C197495128s(weakReference);
                        }
                    }), TuplesKt.to("xplayPanelEvent", new BaseStatefulMethod.Provider() { // from class: X.128N
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C125X(weakReference);
                        }
                    }), TuplesKt.to("xplaySecondaryPanelEvent", new BaseStatefulMethod.Provider() { // from class: X.128O
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C197409125k(weakReference);
                        }
                    }), TuplesKt.to("getXplayPanelVisibility", new BaseStatefulMethod.Provider() { // from class: X.0PHu
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C646540PHl(weakReference);
                        }
                    }), TuplesKt.to("exitXPlay", new BaseStatefulMethod.Provider() { // from class: X.0mmE
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C1413440mmB();
                        }
                    }), TuplesKt.to("getXplayCollectState", new BaseStatefulMethod.Provider() { // from class: X.128P
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C127N(weakReference);
                        }
                    }), TuplesKt.to("getXplayResolutionInfo", new BaseStatefulMethod.Provider() { // from class: X.128a
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C128Z(weakReference);
                        }
                    }), TuplesKt.to("xplayExitGuideHandleResult", new BaseStatefulMethod.Provider() { // from class: X.0PKH
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C0PKE(weakReference);
                        }
                    }), TuplesKt.to("cg.getDebugResidentShowList", new BaseStatefulMethod.Provider() { // from class: X.0PHq
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C646530PHk(weakReference);
                        }
                    }), TuplesKt.to("cg.updateDebugResidentShowState", new BaseStatefulMethod.Provider() { // from class: X.0PKX
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C0PKT(weakReference);
                        }
                    }), TuplesKt.to("xplayCloseExitGuidePage", new BaseStatefulMethod.Provider() { // from class: X.0PKD
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C0PKA(weakReference);
                        }
                    }), TuplesKt.to("xplayExitGuideAddShortcut", new BaseStatefulMethod.Provider() { // from class: X.0PI0
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C646660PHx(weakReference);
                        }
                    }), TuplesKt.to("game.getXplayGamePackageScript", new BaseStatefulMethod.Provider() { // from class: X.128S
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C129Z(weakReference);
                        }
                    }), TuplesKt.to("cg.xplayFloatViewEvent", new BaseStatefulMethod.Provider() { // from class: X.128M
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C126V(weakReference);
                        }
                    }), TuplesKt.to("xplayRotateEvent", new BaseStatefulMethod.Provider() { // from class: X.128V
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C128U(weakReference);
                        }
                    })));
                }
                return mapMutableMapOf;
            }
        }).subscribe(), compositeDisposable);
        if (C129D.LIZ.getValue().LJ()) {
            Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("cloudPanelInstallClick").observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn, AFLambdaS397S0000000_39.get$arr$(177)), compositeDisposable);
            Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("exitGuideInstallClick").observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
            AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn2, AFLambdaS397S0000000_39.get$arr$(178)), compositeDisposable);
            Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("showXplayToast").observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
            AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 423)), compositeDisposable);
            Observable<GamecpSubscriberJsEvent> observableObserveOn4 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("receiveDebugMenuMsg").observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn4, "observeOn(...)");
            AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn4, new ALambdaS923S0100000_39(this, 424)), compositeDisposable);
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null) {
            iHashCode = c19758012Bz.hashCode();
        } else {
            iHashCode = 0;
        }
        C786300Um9.LIZ(String.valueOf(iHashCode), compositeDisposable, jsbRegisterRecordType);
        this.d.onNext(Boolean.TRUE);
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 332);
            if (cGRuntimeContextProvider.b != null) {
                aLambdaS870S0100000_39.invoke();
            } else {
                cGRuntimeContextProvider.d.add(aLambdaS870S0100000_39);
            }
        }
    }

    public final JSONObject LJJJJZI(C197415125q c197415125q) {
        Integer numLJIJJ;
        CGRuntimeContainerProvider cGRuntimeContainerProvider;
        if (c197415125q != null) {
            numLJIJJ = c197415125q.LJIJJ();
        } else {
            numLJIJJ = null;
        }
        if (numLJIJJ != null && c197415125q.LJIILL() != null && c197415125q.LJFF() != null && c197415125q.LJI() != null && c197415125q.LJIILL().intValue() >= 100 && c197415125q.LJIJJ().intValue() >= 100 && c197415125q.LJI().intValue() >= 1000) {
            C19758012Bz c19758012Bz = this.a;
            boolean z = false;
            if (c19758012Bz != null && (cGRuntimeContainerProvider = (CGRuntimeContainerProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class))) != null && cGRuntimeContainerProvider.b) {
                z = true;
            }
            if (z) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("lossRate", c197415125q.LJIIZILJ());
                    jSONObject.put("rtt", c197415125q.LJIJI());
                    jSONObject.put("stutter", Float.valueOf(c197415125q.LJFF().intValue() / c197415125q.LJI().intValue()));
                    jSONObject.put("codecType", c197415125q.LJII());
                    jSONObject.put("videoJitter", c197415125q.LJIILLIIL());
                    jSONObject.put("blockCount", c197415125q.LJ());
                    jSONObject.put("blockDuration", c197415125q.LJFF().intValue());
                    jSONObject.put("blockStatisticDuration", c197415125q.LJI().intValue());
                    jSONObject.put("networkQuality", c197415125q.LJIIIIZZ());
                    jSONObject.put("videoWidth", c197415125q.LJIJJ().intValue());
                    jSONObject.put("videoHeight", c197415125q.LJIILL().intValue());
                    jSONObject.put("audioRtt", c197415125q.LIZLLL());
                    jSONObject.put("audioLossRate", c197415125q.LIZJ());
                    jSONObject.put("audioJitter", c197415125q.LIZIZ());
                    jSONObject.put("receivedVideoKbps", c197415125q.LJIIJ());
                    jSONObject.put("receivedAudioKbps", c197415125q.LJIIIZ());
                    jSONObject.put("rxCellularKBitrate", c197415125q.LJIIJJI());
                    jSONObject.put("txCellularKBitrate", c197415125q.LJIIL());
                    jSONObject.put("audioBitrate", c197415125q.LIZ());
                    jSONObject.put("videoBitrate", c197415125q.LJIILIIL());
                    jSONObject.put("videoDecodeFrameRate", c197415125q.LJIILJJIL());
                    Result.m1866constructorimpl(jSONObject.put("videoRenderFrameRate", c197415125q.LJIJ()));
                    return jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "con1perd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return jSONObject;
                }
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f8  */
    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPlayEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerEvent r15) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider.onPlayEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$PlayerEvent):void");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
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

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        int value = CGXplayLifeCycle.ENGINE_INIT.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", false);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errorCode", i);
            jSONObject2.put("errorMsg", str);
            Result.m1866constructorimpl(jSONObject.put("errorInfo", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oincorfa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, false);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        Integer intOrNull;
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", CGExceptionType.FORCE_STOP.getValue());
            JSONObject jSONObject2 = new JSONObject();
            CGForceStopType.Companion.getClass();
            jSONObject2.put("errorType", C127U.LIZ(intOrNull).getValue());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("errorCode", intOrNull);
            jSONObject3.put("errorMsg", str2);
            jSONObject2.put("rawError", jSONObject3);
            Result.m1866constructorimpl(jSONObject.put("data", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJ("cg.onRuntimeException", jSONObject);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        int value = CGXplayLifeCycle.FIRST_FRAME.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", false);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errorCode", i);
            jSONObject2.put("errorMsg", str);
            Result.m1866constructorimpl(jSONObject.put("extraInfo", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oplfa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, false);
    }

    @Override // X.C127V
    public void onExciteVideoEvent(ExciteVideoEvent eventType, AbstractC197518129p abstractC197518129p) {
        AnonymousClass1276 anonymousClass1276;
        JSONObject jSONObject;
        C127J c127j;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = AnonymousClass1267.LIZJ[eventType.ordinal()];
        int i2 = 1;
        JSONObject jSONObjectPut = null;
        if (i != 1) {
            if (i == 2 && (abstractC197518129p instanceof C127J) && (c127j = (C127J) abstractC197518129p) != null) {
                jSONObjectPut = new JSONObject();
                try {
                    if (!c127j.LIZ) {
                        i2 = 0;
                    }
                    Result.m1866constructorimpl(jSONObjectPut.put("type", i2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oexc8vie", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        } else {
            if ((abstractC197518129p instanceof AnonymousClass1276) && (anonymousClass1276 = (AnonymousClass1276) abstractC197518129p) != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("errorCode", anonymousClass1276.LIZ);
                    String str = anonymousClass1276.LIZIZ;
                    if (str != null) {
                        jSONObjectPut = jSONObject.put("errorMsg", str);
                    }
                    Result.m1866constructorimpl(jSONObjectPut);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.cg", "oexc8vie", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            LJJJLL().LJFF("cg.onExciteVideoEvent", eventType.getValue(), jSONObject, false);
        }
        jSONObject = jSONObjectPut;
        LJJJLL().LJFF("cg.onExciteVideoEvent", eventType.getValue(), jSONObject, false);
    }

    @Override // X.C127V
    public void onQueueEvent(QueueEventType eventType, AnonymousClass1292 anonymousClass1292) {
        C197440126p c197440126p;
        C197431126g c197431126g;
        C197442126r c197442126r;
        C197439126o c197439126o;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = AnonymousClass1267.LIZIZ[eventType.ordinal()];
        JSONObject jSONObject = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && (anonymousClass1292 instanceof C197439126o) && (c197439126o = (C197439126o) anonymousClass1292) != null) {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ranking", c197439126o.LIZ);
                            Result.m1866constructorimpl(jSONObject.put("waitTime", c197439126o.LIZIZ));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oque", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                } else if ((anonymousClass1292 instanceof C197442126r) && (c197442126r = (C197442126r) anonymousClass1292) != null) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", c197442126r.LIZ);
                        Result.m1866constructorimpl(jSONObject.put("msg", c197442126r.LIZIZ));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.cg", "oque", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            } else if ((anonymousClass1292 instanceof C197431126g) && (c197431126g = (C197431126g) anonymousClass1292) != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("ranking", c197431126g.LIZ);
                    jSONObject.put("waitTime", c197431126g.LIZIZ);
                    Integer num = c197431126g.LIZJ;
                    if (num != null) {
                        jSONObject.put("rankTotal", num.intValue());
                    }
                    Result.m1866constructorimpl(jSONObject.put("surpass", c197431126g.LIZLLL));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.cg", "oque", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
        } else if ((anonymousClass1292 instanceof C197440126p) && (c197440126p = (C197440126p) anonymousClass1292) != null) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("ranking", c197440126p.LIZ);
                Result.m1866constructorimpl(jSONObject.put("waitTime", c197440126p.LIZIZ));
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.g.cl.pro6.cg", "oque", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th4));
            }
        }
        Integer valueForLynx = eventType.getValueForLynx();
        if (valueForLynx != null) {
            LJJJLL().LJFF("cg.onQueueEvent", valueForLynx.intValue(), jSONObject, false);
        }
    }

    public final void onUnlimitedPlayEvent(UnlimitedPlayType eventType, C12A3 c12a3) {
        C197432126h c197432126h;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        JSONObject jSONObjectPut = null;
        if (AnonymousClass1267.LIZLLL[eventType.ordinal()] == 1 && (c12a3 instanceof C197432126h) && (c197432126h = (C197432126h) c12a3) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("source", c197432126h.LIZ);
                C126Z c126z = c197432126h.LIZIZ;
                if (c126z != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("is_free_channel", c126z.LIZ);
                    jSONObject2.put("is_free_game", c126z.LIZIZ);
                    jSONObject2.put("is_new_user", c126z.LIZJ);
                    jSONObject2.put("free_time_seconds", c126z.LIZLLL);
                    jSONObject2.put("given_free_time_seconds", c126z.LJ);
                    jSONObject2.put("enjoy_card_has_bought", c126z.LJFF);
                    jSONObject2.put("enjoy_card_available_days", c126z.LJI);
                    jSONObject2.put("enjoy_card_expire_time", c126z.LJII);
                    String str = c126z.LJIIIIZZ;
                    if (str != null) {
                        jSONObject2.put("nick_name", str);
                    }
                    String str2 = c126z.LJIIIZ;
                    if (str2 != null) {
                        jSONObject2.put("icon", str2);
                    }
                    jSONObject.put("info", jSONObject2);
                }
                String str3 = c197432126h.LIZJ;
                if (str3 != null) {
                    jSONObjectPut = jSONObject.put("action", str3);
                }
                Result.m1866constructorimpl(jSONObjectPut);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "onUnlimitedPlayEvent", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            jSONObjectPut = jSONObject;
        }
        LJJJLL().LJFF("cg.onUnlimitedPlayCard", eventType.getValue(), jSONObjectPut, false);
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("type", eventType.getValue());
            Result.m1866constructorimpl(jSONObject3.put("data", jSONObjectPut));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.cg", "onUnlimitedPlayEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        browserService.sendEventToAllJsBridges("cg.onNoStandardUnlimitedPlayCard", jSONObject3);
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
        String businessExtra;
        AnonymousClass1268 anonymousClass1268LJJJLL = LJJJLL();
        int value = CGXplayLifeCycle.INIT.getValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("initResult", false);
            if (cloudGameState != null) {
                businessExtra = cloudGameState.getBusinessExtra();
            } else {
                businessExtra = null;
            }
            jSONObject.put("businessExtra", businessExtra);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errorCode", i);
            jSONObject2.put("errorMsg", str);
            Result.m1866constructorimpl(jSONObject.put("errorInfo", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cg", "oinrefa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        anonymousClass1268LJJJLL.LJFF("cg.onGameInstanceLifeCycle", value, jSONObject, true);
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
