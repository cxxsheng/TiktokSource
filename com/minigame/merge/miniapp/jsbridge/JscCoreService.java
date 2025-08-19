package com.minigame.merge.miniapp.jsbridge;

import X.C476400IfT;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.MultiOptional1;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnXScreenSizeChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.ConsoleApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnAppEnterForegroundApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnBeforeExitMiniProgramApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnPressedBackButtonApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnPushGeneralConfigApiInvokeParamBuilder;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS38S0102000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JscCoreService extends ContextService<BdpAppContext> {
    public final String a;
    public final AbsentValue<Throwable> b;
    public final AbsentValue<Throwable> c;
    public final AbsentValue<Throwable> d;
    public final AbsentValue<Throwable> e;
    public final AbsentValue<Event> f;
    public final AbsentValue<Event> g;
    public final JsRuntimeService mJsc;
    public final AbsentValue<Throwable> mLoadJsWrapperResult;
    public final AbsentValue<Throwable> mRebindEngineResult;
    public final AbsentValue<Event> mSetupEngineValue;
    public final AbsentValue<Throwable> mStartAppLaunchPostResult;
    public final AbsentValue<Throwable> mStartGameServicePostResult;

    public final AbsentValue<Throwable> getMReCreateGameEngineResult() {
        return this.b;
    }

    public final AbsentValue<Throwable> getMRegisterScConfigResult() {
        return this.c;
    }

    public final String getTAG() {
        return this.a;
    }

    public final Chain<Throwable> waitStartAppLaunchTaskPost() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("waitStartAppLaunchTaskPost");
        return chainCreate.joinIfAbsent(this.mStartAppLaunchPostResult, new ALambdaS948S0100000_11(this, 413));
    }

    public final void audioInterruptionBegin() {
        this.mJsc.logInfo(this.a, "audioInterruptionBegin start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(this, 374)).join(new ALambdaS948S0100000_11(this, 375)).certain(new ALambdaS998S0100000_11(this, 21)).start();
    }

    public final void audioInterruptionEnd() {
        this.mJsc.logInfo(this.a, "audioInterruptionEnd start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(this, 376)).join(new ALambdaS948S0100000_11(this, 377)).certain(new ALambdaS998S0100000_11(this, 22)).start();
    }

    public final Chain<Event> bindJscBindMeta() {
        synchronized (this.g) {
            AbsentValue<Event>.Value<Event> value = this.g.getValue();
            if (value != null) {
                return Chain.Companion.simple(value.getV());
            }
            BdpLogger.i(this.a, "mgl--- bindJscBindMeta start");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnAsync();
            return chainCreate.joinIfAbsent(this.g, new ALambdaS948S0100000_11(this, 379));
        }
    }

    public final Chain<Throwable> loadStartAppLaunchTask() {
        AbsentValue<Throwable>.Value<Throwable> value = this.e.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.trace("loadStartAppLaunchTask absent");
        return chainCreate.joinIfAbsent(this.e, new ALambdaS948S0100000_11(this, 385));
    }

    public final Chain<Event> metaReady() {
        synchronized (this.f) {
            AbsentValue<Event>.Value<Event> value = this.f.getValue();
            if (value != null) {
                return Chain.Companion.simple(value.getV());
            }
            BdpLogger.d(this.a, "mgl--- start run metaReady task");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnAsync();
            return chainCreate.joinIfAbsent(this.f, new ALambdaS948S0100000_11(this, 400));
        }
    }

    public final void sendAppEnterBackground() {
        this.mJsc.logInfo(this.a, "sendAppEnterBackground start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.join(new ALambdaS948S0100000_11(this, 401)).join(new ALambdaS948S0100000_11(this, 402)).certain(new ALambdaS998S0100000_11(this, 27)).start();
    }

    public final Chain<Event> setupEngine() {
        synchronized (this.mSetupEngineValue) {
            AbsentValue<Event>.Value<Event> value = this.mSetupEngineValue.getValue();
            if (value != null) {
                return Chain.Companion.simple(value.getV());
            }
            BdpLogger.i(this.a, "mgl--- setupEngine start");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnAsync();
            return chainCreate.joinIfAbsent(this.mSetupEngineValue, new ALambdaS948S0100000_11(this, 412));
        }
    }

    public final Chain<Throwable> waitStartGameServiceTaskPost() {
        Chain<MiniAppFileDao> chainWaitMiniGameFileDaoResult = ((PkgSources) getAppContext().getService(PkgSources.class)).waitMiniGameFileDaoResult();
        chainWaitMiniGameFileDaoResult.trace("waitStartGameServiceTaskPost start");
        return chainWaitMiniGameFileDaoResult.joinIfAbsent(this.mStartGameServicePostResult, new ALambdaS948S0100000_11(this, 414));
    }

    public final Chain<Throwable> loadStartGameServiceTask() {
        AbsentValue<Throwable>.Value<Throwable> value = this.d.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        System.currentTimeMillis();
        SystemClock.elapsedRealtime();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadStartGameServiceTask start");
        chainCreate.runOnMain();
        Chain<N> chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 386));
        chainJoin.runOnAsync();
        return chainJoin.joinIfAbsent(this.d, new ALambdaS948S0100000_11(this, 393));
    }

    public final void sendAppEnterForeground() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            this.mJsc.logInfo(this.a, "sendAppEnterForeground err no schemaInfo");
            return;
        }
        this.mJsc.logInfo(this.a, "sendAppEnterForeground start");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        MultiOptional1<Object, N1> multiOptional1AppendJoin = chainCreate.asMulti().appendJoin(new ALambdaS948S0100000_11(this, 403));
        multiOptional1AppendJoin.trace("prepare app enter foreground data");
        multiOptional1AppendJoin.append(new ALambdaS587S0200000_11(this, schemeInfo, 170)).combine(AFLambdaS424S0000000_11.get$arr$(148)).join(new ALambdaS948S0100000_11(this, 404)).certain(new ALambdaS998S0100000_11(this, 28)).start();
    }

    public final Chain<Throwable> sendHotAppLaunchTask() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(151));
        }
        this.mJsc.logInfo(this.a, "#sendHotAppLaunchTask (start)");
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 405)).appendJoin(new ALambdaS587S0200000_11(this, schemeInfo, 171)).combine(AFLambdaS424S0000000_11.get$arr$(150)).join(new ALambdaS948S0100000_11(this, 406)).certain(new ALambdaS998S0100000_11(this, 31));
    }

    public final void sendOnWindowResize() {
        float pixelRadio = DevicesUtil.getPixelRadio(getAppContext().getApplicationContext());
        if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppContainerView() == null) {
            return;
        }
        int iCeil = (int) Math.ceil(r2.getMeasuredWidth() / pixelRadio);
        int iCeil2 = (int) Math.ceil(r2.getMeasuredHeight() / pixelRadio);
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendOnWindowResize->width:");
        sb.append(iCeil);
        sb.append(" height:");
        sb.append(iCeil2);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        loadStartAppLaunchTask().join(new ALambdaS38S0102000_11(iCeil, iCeil2, this, 2)).certain(new ALambdaS998S0100000_11(this, 33)).start();
    }

    public final Chain<String> appLaunchData(SchemaInfo schemaInfo) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("prepare app launch data 1");
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS587S0200000_11(this, schemaInfo, 164));
    }

    public final void sendGeneralConfig(JSONArray blockList) {
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.mJsc.logInfo(this.a, "sendGeneralConfig start");
        OnPushGeneralConfigApiInvokeParamBuilder onPushGeneralConfigApiInvokeParamBuilderCreate = OnPushGeneralConfigApiInvokeParamBuilder.create();
        onPushGeneralConfigApiInvokeParamBuilderCreate.blockList(blockList);
        this.mJsc.sendJsonDataToJsCore("onPushGeneralConfig", onPushGeneralConfigApiInvokeParamBuilderCreate.build().toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 30)).start();
    }

    public final void sendOnXScreenSizeChange(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        OnXScreenSizeChangeApiInvokeParamBuilder onXScreenSizeChangeApiInvokeParamBuilderCreate = new OnXScreenSizeChangeApiInvokeParamBuilder().create();
        onXScreenSizeChangeApiInvokeParamBuilderCreate.type(type);
        this.mJsc.sendJsonDataToJsCore("onXScreenSizeChange", onXScreenSizeChangeApiInvokeParamBuilderCreate.build().toJson().toJson()).certain(new ALambdaS244S1100000_11(this, type, 1)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JscCoreService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "JscCoreService";
        this.mRebindEngineResult = new AbsentValue<>();
        this.b = new AbsentValue<>();
        this.c = new AbsentValue<>();
        this.mLoadJsWrapperResult = new AbsentValue<>();
        this.d = new AbsentValue<>();
        this.mStartGameServicePostResult = new AbsentValue<>();
        this.e = new AbsentValue<>();
        this.mStartAppLaunchPostResult = new AbsentValue<>();
        this.mSetupEngineValue = new AbsentValue<>();
        this.f = new AbsentValue<>();
        this.g = new AbsentValue<>();
        this.mJsc = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
    }

    public final String makeAppEnterForegroundData(SchemaInfo schemaInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        OnAppEnterForegroundApiInvokeParamBuilder onAppEnterForegroundApiInvokeParamBuilderCreate = OnAppEnterForegroundApiInvokeParamBuilder.create();
        onAppEnterForegroundApiInvokeParamBuilderCreate.scene(schemaInfo.getScene());
        onAppEnterForegroundApiInvokeParamBuilderCreate.subScene(schemaInfo.getSubScene());
        onAppEnterForegroundApiInvokeParamBuilderCreate.shareTicket(schemaInfo.getShareTicket());
        onAppEnterForegroundApiInvokeParamBuilderCreate.refererInfo(C476400IfT.LIZ(schemaInfo));
        onAppEnterForegroundApiInvokeParamBuilderCreate.location(schemaInfo.getLocation());
        onAppEnterForegroundApiInvokeParamBuilderCreate.launchFrom(schemaInfo.getLaunchFrom());
        JSONObject query = schemaInfo.getQuery();
        if (query == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        onAppEnterForegroundApiInvokeParamBuilderCreate.query(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return onAppEnterForegroundApiInvokeParamBuilderCreate.build().toJson().toString();
    }

    public final void sendOnBeforeExit(String fromMsg) {
        Intrinsics.checkNotNullParameter(fromMsg, "fromMsg");
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendOnBeforeExit->fromMsg:");
        sb.append(fromMsg);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        OnBeforeExitMiniProgramApiInvokeParamBuilder onBeforeExitMiniProgramApiInvokeParamBuilderCreate = OnBeforeExitMiniProgramApiInvokeParamBuilder.create();
        int iHashCode = fromMsg.hashCode();
        int i = 1001;
        if (iHashCode != 114595) {
            if (iHashCode != 79076088) {
                if (iHashCode == 1350801340 && fromMsg.equals("backpress")) {
                    i = 1002;
                }
            } else if (fromMsg.equals("closeAutoRecord")) {
                i = 1003;
            }
        } else {
            fromMsg.equals("tap");
        }
        onBeforeExitMiniProgramApiInvokeParamBuilderCreate.from(Integer.valueOf(i));
        onBeforeExitMiniProgramApiInvokeParamBuilderCreate.fromMsg(fromMsg);
        this.mJsc.sendJsonDataToJsCore("onBeforeExitMiniProgram", onBeforeExitMiniProgramApiInvokeParamBuilderCreate.build().toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 32)).start();
    }

    public final void sendVConsole(JSONArray logs) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        if (!((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            return;
        }
        this.mJsc.logInfo(this.a, "sendVConsole start");
        ConsoleApiInvokeParamBuilder consoleApiInvokeParamBuilderCreate = ConsoleApiInvokeParamBuilder.create();
        consoleApiInvokeParamBuilderCreate.logs(logs);
        this.mJsc.sendJsonDataToJsCore("console", consoleApiInvokeParamBuilderCreate.build().toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 34)).start();
    }

    public final void sendAppOnPressBackButton(String type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        JsRuntimeService jsRuntimeService = this.mJsc;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAppOnPressBackButton->type:");
        sb.append(type);
        sb.append(" modalWebViewId:");
        sb.append(i);
        jsRuntimeService.logInfo(str, StringBuilderCache.release(sb));
        OnPressedBackButtonApiInvokeParamBuilder onPressedBackButtonApiInvokeParamBuilderCreate = OnPressedBackButtonApiInvokeParamBuilder.create();
        onPressedBackButtonApiInvokeParamBuilderCreate.type(type);
        onPressedBackButtonApiInvokeParamBuilderCreate.id(String.valueOf(i));
        this.mJsc.sendJsonDataToJsCore("onPressedBackButton", onPressedBackButtonApiInvokeParamBuilderCreate.build().toJson().toJson()).certain(new ALambdaS998S0100000_11(this, 29)).start();
    }

    public final Chain<Throwable> loadStartUnityGameServiceTask(Function0<Chain<Throwable>> rebindEngineCallback, Function0<Chain<Throwable>> gameIndexCallback, Function0<Chain<Throwable>> jsWrapperCallback) {
        String message;
        Intrinsics.checkNotNullParameter(rebindEngineCallback, "rebindEngineCallback");
        Intrinsics.checkNotNullParameter(gameIndexCallback, "gameIndexCallback");
        Intrinsics.checkNotNullParameter(jsWrapperCallback, "jsWrapperCallback");
        AbsentValue<Throwable>.Value<Throwable> value = this.d.getValue();
        if (value != null) {
            String str = this.a;
            Object[] objArr = new Object[2];
            objArr[0] = "loadStartUnityGameServiceTask already execute";
            Throwable v = value.getV();
            if (v != null) {
                message = v.getMessage();
            } else {
                message = null;
            }
            objArr[1] = message;
            BdpLogger.i(str, objArr);
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadStartUnityGameServiceTask");
        chainCreate.runOnAsync();
        return chainCreate.joinIfAbsent(this.d, new ALambdaS172S0400000_11(this, (JscCoreService) rebindEngineCallback, jsWrapperCallback, gameIndexCallback, (Function0<Chain<Throwable>>) 26));
    }
}
