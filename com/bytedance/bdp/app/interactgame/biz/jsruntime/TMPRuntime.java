package com.bytedance.bdp.app.interactgame.biz.jsruntime;

import Y.ACallableS0S2101000_11;
import android.app.Application;
import android.os.Looper;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.JsRuntimeDebugger;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.report.timeline.LoadTimeLine;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TMPRuntime extends JsRuntime {
    public static final /* synthetic */ int LJI = 0;
    public final BdpAppContext LIZ;
    public JsRuntimeDebugger LIZIZ;
    public final String LIZJ;
    public final TLPointCache LIZLLL;
    public MiniAppFileDao LJ;
    public TimeMeter LJFF;

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final IJsRuntimeProfiler getProfiler() {
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final int getTimelineType() {
        return 2;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final IJsRuntimeDebugger getDebugger() {
        return this.LIZIZ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final String getJsCoreFileName() {
        return this.LIZJ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void jscQuit() {
        ThreadMonitor.removeLooper(this.LIZ, "JSC");
        JsRuntimeDebugger jsRuntimeDebugger = this.LIZIZ;
        if (jsRuntimeDebugger != null) {
            jsRuntimeDebugger.destroy();
        }
    }

    public final void LIZJ() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("GameJsRuntime", "bindAppContext");
        }
        JsRuntimeDebugger jsRuntimeDebugger = new JsRuntimeDebugger(this);
        jsRuntimeDebugger.setup();
        this.LIZIZ = jsRuntimeDebugger;
        this.jsBridge.bindAppContext(this.LIZ);
        prepareEnv(this.LIZ).start();
        jscReady().certain(new ALambdaS998S0100000_11(this, 5)).start();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void loadCoreJsStart() {
        this.LJFF = TimeMeter.newAndStart();
        TLPointCache tLPointCache = this.LIZLLL;
        TLPoint tLPointBuildLoadCoreJsPoint = LoadTimeLine.buildLoadCoreJsPoint("load_coreJs_begin", this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(tLPointBuildLoadCoreJsPoint, "buildLoadCoreJsPoint(\n  …eFileName()\n            )");
        tLPointCache.addPoint(tLPointBuildLoadCoreJsPoint);
        if (!isReleased().get()) {
            ((SonicRenderService) this.LIZ.getService(SonicRenderService.class)).bootstrap(getJsEnv());
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final Chain<Event> prepareEnv(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return super.prepareEnv(appContext).map(new ALambdaS587S0200000_11(appContext, this, 10));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void exeJscRunError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        JsRuntimeErrorReporter jsRuntimeErrorReporter = JsRuntimeErrorReporter.getInstance();
        BdpAppContext bdpAppContext = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("js context run fail: ");
        sb.append(e);
        jsRuntimeErrorReporter.report(bdpAppContext, StringBuilderCache.release(sb), "unCaughtScriptError");
        InteractLaunchSchedulerService interactLaunchSchedulerService = (InteractLaunchSchedulerService) this.LIZ.getService(InteractLaunchSchedulerService.class);
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        interactLaunchSchedulerService.setMLastErrorMsg(message);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final Function1<ObjectSerializer, Unit> getInitV8Env(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        return new ALambdaS234S0300000_11(new ALambdaS895S0100000_11(application, 2), (Function1<? super ObjectSerializer, Unit>) AFLambdaS364S0000000_11.get$arr$(4), (Function1<? super ObjectSerializer, Unit>) new ALambdaS895S0100000_11(baseBundle, 3), (Function1<? super ObjectSerializer, Unit>) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    @Override // com.tt.miniapp.jsbridge.JsRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject getRuntimeV8Env(com.bytedance.bdp.appbase.context.BdpAppContext r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime.getRuntimeV8Env(com.bytedance.bdp.appbase.context.BdpAppContext):org.json.JSONObject");
    }

    public TMPRuntime(InteractGameContext interactGameContext, BaseBundleModel baseBundleModel) {
        super(interactGameContext.getApplicationContext(), baseBundleModel, JscType.Tmp.INSTANCE);
        this.LIZ = interactGameContext;
        this.LIZJ = "tmp-core.js";
        this.LIZLLL = new TLPointCache();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void jscSetUp(JsScopedContext ctx, JsObject global) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(global, "global");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            ThreadMonitor.addLooper(this.LIZ, "JSC", looperMyLooper);
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void loadCoreJsEnd(JsScopedContext ctx, Throwable th) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super.loadCoreJsEnd(ctx, th);
        if (th == null) {
            TLPointCache tLPointCache = this.LIZLLL;
            TLPoint tLPointBuildLoadCoreJsPoint = LoadTimeLine.buildLoadCoreJsPoint("load_coreJs_end", this.LIZJ);
            Intrinsics.checkNotNullExpressionValue(tLPointBuildLoadCoreJsPoint, "buildLoadCoreJsPoint(Loa…END, getJsCoreFileName())");
            tLPointCache.addPoint(tLPointBuildLoadCoreJsPoint);
            return;
        }
        throw th;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void publish(String event, String str, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridge.publish(");
        sb.append(event);
        sb.append("),webId:");
        sb.append(i);
        sb.append(",param:");
        sb.append(str);
        BdpPool.directRun(StringBuilderCache.release(sb), new ACallableS0S2101000_11(this, i, event, str, 0));
    }
}
