package com.bytedance.bdp.app.interactgame.biz.launch;

import X.C472580IYj;
import X.C472600IYl;
import X.C482270Iow;
import X.C485060ItR;
import X.InterfaceC472570IYi;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.interactgame.core.ListenerDispatchOwner;
import com.bytedance.bdp.app.interactgame.util.InteractBlankDetector;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.ListOptional;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.time.CustomizeTimer;
import com.tt.miniapphost.util.TimeMeter;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS12S1001000_11;
import kotlin.jvm.internal.ALambdaS26S0001000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractLaunchSchedulerServiceImpl extends InteractLaunchSchedulerService {
    public static final C472580IYj Companion = new Object() { // from class: X.0IYj
    };
    public volatile boolean f;
    public InteractViewService g;
    public RemoteDebugManager h;
    public final Lazy i;
    public final ListenerDispatchOwner<InterfaceC472570IYi> j;
    public final CustomizeTimer k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f7411m;
    public TimeMeter mCreateSonicViewTime;
    public JSONObject n;
    public final AbsentValue<Unit> o;

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public SafeBundle getLaunchExtraBundle() {
        return null;
    }

    public final TMPRuntime getMTMPRuntime() {
        return (TMPRuntime) this.i.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        ((CopyOnWriteArrayList) this.j.LIZ.getValue()).clear();
    }

    public final void startViewLaunch() {
        ((InteractViewService) getAppContext().getService(InteractViewService.class)).startViewLaunch();
    }

    public final void dispatchAppLaunchSuccess() {
        BdpLogger.i("LaunchSchedulerServiceI", "launch success");
        this.j.LIZ(AFLambdaS364S0000000_11.get$arr$(5));
        LIZIZ("success", "success");
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void preload() {
        LIZ();
        getMTMPRuntime().jscReady().start();
        InteractViewService interactViewService = this.g;
        if (interactViewService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewService");
            interactViewService = null;
        }
        interactViewService.preload();
    }

    public final void LIZ() {
        if (!this.f) {
            synchronized (InteractLaunchSchedulerServiceImpl.class) {
                if (!this.f) {
                    this.g = (InteractViewService) getAppContext().getService(InteractViewService.class);
                    this.h = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
                    this.f = true;
                }
            }
        }
    }

    public final boolean isSwitchOn() {
        boolean zOptBoolean;
        Boolean bool = this.l;
        if (bool != null) {
            return bool.booleanValue();
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(getAppContext().getApplicationContext(), Settings.TT_TMA_SWITCH);
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("interact_temp_switch", true);
        } else {
            zOptBoolean = true;
        }
        this.l = Boolean.valueOf(zOptBoolean);
        return zOptBoolean;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void onGameFloatViewFirstPaint() {
        ExternalAccessService externalAccessService = (ExternalAccessService) getAppContext().getService(ExternalAccessService.class);
        Bundle bundle = new Bundle();
        bundle.putString("phase", "first_paint");
        bundle.putLong("timestamp", System.currentTimeMillis());
        externalAccessService.dispatchCustomEvent("onGameFloatViewKeyPhase", bundle);
    }

    public final void reportSonicReady() {
        final InteractGameContext appContext = getAppContext();
        final long jNowAfterStart = TimeMeter.nowAfterStart(this.mCreateSonicViewTime);
        final JSONObject jSONObject = this.n;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_sonic_ready", appContext, null, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IYk
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("duration", Long.valueOf(jNowAfterStart));
                if (C472600IYl.LJFF(appContext.getApplicationContext())) {
                    addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
                }
            }
        });
        builder.flush();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public Chain<Unit> waitSonicViewReady() {
        getAppContext().getLog().i("LaunchSchedulerServiceI", "#waitSonicViewReady (start)");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("checkSonicViewReady");
        return chainCreate.waitIfAbsent(this.o).map(AFLambdaS424S0000000_11.get$arr$(6));
    }

    public final void listenPkgProgress() {
        if (!Intrinsics.areEqual(getLaunchType(), "independent") && isSwitchOn()) {
            return;
        }
        Chain<N> map = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDao().map(new ALambdaS948S0100000_11(this, 44));
        map.runOnIO();
        ListOptional listOptionalAsList = map.asList(AFLambdaS424S0000000_11.get$arr$(4));
        listOptionalAsList.autoPost();
        listOptionalAsList.eachJoin(AFLambdaS424S0000000_11.get$arr$(5)).start();
    }

    public final void startMeta() {
        BdpLogger.i("LaunchSchedulerServiceI", "interact game start meta");
        this.o.setValueIfAbsent(Unit.INSTANCE);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnOWN();
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 53)).join(new ALambdaS948S0100000_11(this, 55)).join(new ALambdaS948S0100000_11(this, 57));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 58);
        chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnq
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void onGameFirstPaint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interact game first paint appId:");
        sb.append(getAppContext().a.getAppId());
        BdpLogger.i("LaunchSchedulerServiceI", StringBuilderCache.release(sb));
        this.j.LIZ(AFLambdaS364S0000000_11.get$arr$(6));
        final InteractGameContext appContext = getAppContext();
        final JSONObject jSONObject = this.n;
        final long time = this.k.getTime();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_launch", appContext, null, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Ioy
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("block_gid", ((DiversionTool) appContext.getService(DiversionTool.class)).getBlockGid());
                kv("duration", Long.valueOf(time));
                kv("lang", LocaleManager.getInst().getCurrentLang(BdpBaseApp.getApplication()));
                addKVJsonObject(((OriginHelper) appContext.getService(OriginHelper.class)).getOriginJson());
                addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
                try {
                    kv("author_id", new JSONObject(appContext.getAppInfo().getBdpLog()).optString("author_id"));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.ev.InteractLaunchCoreEvent$eventLaunchSuccess$1", "lazyParams", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("mpLaunch", e);
                }
            }
        });
        builder.flush();
        C472600IYl.LIZIZ(getAppContext(), null, true, this.n);
        ExternalAccessService externalAccessService = (ExternalAccessService) getAppContext().getService(ExternalAccessService.class);
        Bundle bundle = new Bundle();
        bundle.putString("phase", "first_paint");
        bundle.putLong("timestamp", System.currentTimeMillis());
        externalAccessService.dispatchCustomEvent("onGameKeyPhase", bundle);
        setMGameFirstPaint(true);
    }

    public final void dispatchAppConfigReady(AppConfig appConfig) {
        BdpLogger.i("LaunchSchedulerServiceI", appConfig);
        this.j.LIZ(new ALambdaS895S0100000_11(appConfig, 4));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void registerLaunchStatusListener(InterfaceC472570IYi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.j.LIZ.getValue()).addIfAbsent(listener);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void unRegisterLaunchStatusListener(InterfaceC472570IYi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.j.LIZ.getValue()).remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractLaunchSchedulerServiceImpl(InteractGameContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 12));
        this.j = new ListenerDispatchOwner<>();
        this.k = new CustomizeTimer();
        this.o = new AbsentValue<>();
    }

    public final void dispatchMetaReady(MiniAppMetaInfo miniAppMetaInfo) {
        this.j.LIZ(new ALambdaS895S0100000_11(miniAppMetaInfo, 5));
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("metaReady", new ALambdaS895S0100000_11(this, 6));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void putAppInBackground(boolean z) {
        int i;
        BdpAppContainer appContainer = ((InteractViewService) getAppContext().getService(InteractViewService.class)).getAppContainer();
        if (appContainer != null && (appContainer instanceof C485060ItR)) {
            C485060ItR c485060ItR = (C485060ItR) appContainer;
            if (z) {
                i = 101;
            } else {
                i = 100;
            }
            c485060ItR.LIZIZ(i);
        }
    }

    public final void startLogicLaunch(SchemaInfo schemaInfo) {
        BdpLogger.i("LaunchSchedulerServiceI", "startLogicLaunch", schemaInfo, getAppContext().a.getAppId());
        RemoteDebugManager remoteDebugManager = this.h;
        if (remoteDebugManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRemoteDebugManager");
            remoteDebugManager = null;
        }
        remoteDebugManager.openIfNeed(new ALambdaS842S0100000_11(this, 13));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void tryFinishApp(int i) {
        InteractGameContext appContext = getAppContext();
        Lazy lazy = InteractBlankDetector.LIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        InteractGameView gameView = ((InteractViewService) appContext.getService(InteractViewService.class)).getGameView();
        InteractBlankDetector.LIZIZ(appContext, gameView, gameView.getStayDuration());
        ((InteractViewService) getAppContext().getService(InteractViewService.class)).unbindAppContainer(i);
        this.j.LIZ(new ALambdaS26S0001000_11(i, 0));
    }

    public final void LIZIZ(String str, String str2) {
        boolean mEverStopped;
        JSONObject jSONObject;
        InteractViewService interactViewService = (InteractViewService) getAppContext().getService(InteractViewService.class);
        if (Intrinsics.areEqual(getLaunchType(), "independent")) {
            mEverStopped = interactViewService.getInnerInteractAppView().getMEverStopped();
        } else {
            mEverStopped = false;
        }
        InteractGameContext appContext = getAppContext();
        long time = this.k.getTime();
        if (Intrinsics.areEqual(getLaunchType(), "independent")) {
            jSONObject = null;
        } else {
            jSONObject = this.n;
        }
        C472600IYl.LIZ(appContext, str, mEverStopped, str2, time, jSONObject);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void restartOnNewIntent(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartOnNewIntent schema:");
        sb.append(schemaInfo.toSchema());
        BdpLogger.i("LaunchSchedulerServiceI", StringBuilderCache.release(sb));
        getAppContext().setSchemaInfo(schemaInfo);
        C472600IYl.LJ(null, getAppContext(), schemaInfo);
        C472600IYl.LIZIZ(getAppContext(), schemaInfo, false, null);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    public void reportLaunchError(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.e("LaunchSchedulerServiceI", "launch error:", Integer.valueOf(i), msg);
        if (DebugUtil.debug()) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(':');
            sb.append(msg);
            toastUtils.showToast(application, StringBuilderCache.release(sb), 1);
        }
        LIZIZ("fail", msg);
        this.j.LIZ(new ALambdaS12S1001000_11(i, msg, 0));
    }

    public final void handleLaunchError(Throwable th, int i, String str) {
        if (!Intrinsics.areEqual(getLaunchType(), "independent") && isSwitchOn()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        String string = ResUtils.getString(R.string.__res_0x7f115a26);
        String strReplaceMicroAppCallName = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceMicroAppCallName();
        if (!TextUtils.isEmpty(strReplaceMicroAppCallName)) {
            string = strReplaceMicroAppCallName;
        }
        String strValueOf = String.valueOf(i);
        if (th instanceof ErrorCodeEvent) {
            strValueOf = ((ErrorCodeEvent) th).errorCode.getCode();
            Intrinsics.checkNotNullExpressionValue(strValueOf, "e.errorCode.code");
        }
        if (!NetUtil.isNetworkAvailable(getAppContext().getApplicationContext())) {
            sb.append(ResUtils.getString(R.string.__res_0x7f115a2d));
        } else if (TextUtils.equals(strValueOf, ErrorCode.META.PERMISSION_DENY.getCode())) {
            sb.append(ResUtils.getString(R.string.__res_0x7f115a13));
        } else if (TextUtils.equals(strValueOf, ErrorCode.META.QRCODE_EXPIRED.getCode())) {
            sb.append(ResUtils.getString(R.string.__res_0x7f115a14));
        } else {
            sb.append(string);
            sb.append(ResUtils.getString(R.string.__res_0x7f115a12));
        }
        if (DebugUtil.debug()) {
            sb.append("(");
            sb.append(strValueOf);
            sb.append(")");
            sb.append(str);
        }
        InnerInteractAppView innerInteractAppView = ((InteractViewService) getAppContext().getService(InteractViewService.class)).getInnerInteractAppView();
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "errMsg.toString()");
        innerInteractAppView.LJ(string2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (r0.booleanValue() == false) goto L19;
     */
    @Override // com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startLaunch(com.bytedance.bdp.bdpbase.schema.SchemaInfo r9, org.json.JSONObject r10, com.tt.miniapp.container.LaunchData r11, com.bytedance.bdp.bdpbase.core.container.BdpAppContainer r12, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r13) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl.startLaunch(com.bytedance.bdp.bdpbase.schema.SchemaInfo, org.json.JSONObject, com.tt.miniapp.container.LaunchData, com.bytedance.bdp.bdpbase.core.container.BdpAppContainer, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener):void");
    }
}
