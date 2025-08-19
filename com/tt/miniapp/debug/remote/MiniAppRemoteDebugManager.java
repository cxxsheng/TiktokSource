package com.tt.miniapp.debug.remote;

import X.C473680Ib5;
import X.C473690Ib6;
import X.C475590IeA;
import X.C475600IeB;
import X.InterfaceC472760IZb;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsAutoTestRequester;
import com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.debug.autotest.RemoteDebugAutoTest;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppRemoteDebugManager extends RemoteDebugManager {
    public static final Companion Companion = new Companion();
    public final Lazy enableAutoTestReplay$delegate;
    public final Lazy isInHdtDebug$delegate;
    public final Lazy mAppAutoTest$delegate;
    public List<Integer> mRouteData;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RenderType.values().length];
            try {
                iArr[RenderType.WEB.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.MiniAppRemoteDebugManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RenderType.ANNIE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.rem.MiniAppRemoteDebugManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean getEnableAutoTestReplay() {
        return ((Boolean) this.enableAutoTestReplay$delegate.getValue()).booleanValue();
    }

    private final RemoteDebugAutoTest getMAppAutoTest() {
        return (RemoteDebugAutoTest) this.mAppAutoTest$delegate.getValue();
    }

    private final boolean isInHdtDebug() {
        return ((Boolean) this.isInHdtDebug$delegate.getValue()).booleanValue();
    }

    private final void reportHdtDebugStartEvent() {
        BdpLogger.i("MiniAppRemoteDebugManager", "reportHdtDebugStartEvent");
        BdpPool.executeQuickly(new ALambdaS842S0100000_11(this, 541));
    }

    public final boolean isTestServerTask() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || schemeInfo.getJsonObjectCustomField("autotest_config") == null) {
            return false;
        }
        return ChannelUtil.isLocalTest();
    }

    private final boolean isAppAutoTest() {
        boolean zOptBoolean;
        JSONObject jsonObjectCustomField;
        JSONObject jSONObjectOptJSONObject;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config")) != null && (jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("extra_info")) != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_app_auto_test");
        } else {
            zOptBoolean = false;
        }
        if ((!ChannelUtil.isLocalTest() && !getEnableAutoTestReplay()) || !zOptBoolean) {
            return false;
        }
        return true;
    }

    public final void continueToReplayCommands() {
        if (!getMIsRemoteDebug() && !isTestServerTask()) {
            return;
        }
        BdpLogger.i("MiniAppRemoteDebugManager", "continueToReplayCommands");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 539));
    }

    public final void killMiniApp() {
        LaunchInfo bindLaunchInfo;
        BdpLogger.i("MiniAppRemoteDebugManager", "killMiniApp");
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && (bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId)) != null) {
            bindLaunchInfo.forceRelease();
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("MiniAppRemoteDebugManager", "onDestroy");
        ((BdpAutoTestService) BdpManager.getInst().getService(BdpAutoTestService.class)).setIsAppAutoTest(false);
        if (!DebugUtil.DEBUG && getMIsRemoteDebug()) {
            BdpPool.runOnMainQuickly(AFLambdaS307S0000000_11.get$arr$(531));
        }
    }

    public final void getTestCaseDataFromTestServer() {
        JSONObject jsonObjectCustomField;
        BdpLogger.i("MiniAppRemoteDebugManager", "getTestCaseDataFromTestServer");
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("autotest_config")) != null) {
            AbsAutoTestRequester absAutoTestRequester = new AbsAutoTestRequester();
            String strOptString = jsonObjectCustomField.optString("taskId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "autoTestConfig.optString(\"taskId\")");
            String strOptString2 = jsonObjectCustomField.optString("caseId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "autoTestConfig.optString(\"caseId\")");
            String strOptString3 = jsonObjectCustomField.optString("executionId");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "autoTestConfig.optString(\"executionId\")");
            String strOptString4 = jsonObjectCustomField.optString("mpCaseId");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "autoTestConfig.optString(\"mpCaseId\")");
            absAutoTestRequester.LIZ(new C475600IeB(strOptString, strOptString2, strOptString3, strOptString4)).map(new ICnCall() { // from class: com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.getTestCaseDataFromTestServer.1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Objects call(NetResult<C475590IeA> netResult, Flow flow) throws JSONException {
                    JSONObject jSONObject = netResult.origin;
                    if (jSONObject != null) {
                        MiniAppRemoteDebugManager miniAppRemoteDebugManager = MiniAppRemoteDebugManager.this;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            jSONObjectOptJSONObject.put("startTime", System.currentTimeMillis());
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("method", "app_auto_test");
                            jSONObject3.put("params", jSONObjectOptJSONObject);
                            jSONObject2.put("data", jSONObject3);
                            miniAppRemoteDebugManager.receivePhoneCursorMessage(jSONObject2);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            }).start();
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public boolean onRenderInspectReady(int i) {
        boolean zOnRenderInspectReady = super.onRenderInspectReady(i);
        if (!zOnRenderInspectReady) {
            continueToReplayCommands();
        }
        return zOnRenderInspectReady;
    }

    public final void sendCommandReplayResultToIde(JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        getMAppAutoTest().sendCommandReplayResultToIde(result);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppRemoteDebugManager(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mRouteData = new ArrayList();
        this.mAppAutoTest$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(context, this, 118));
        this.enableAutoTestReplay$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(529));
        this.isInHdtDebug$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(530));
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public String getPagePathByWebViewId(int i) {
        AppbrandSinglePage page;
        String pagePath;
        WebViewManager.IRender render = ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(i);
        if (render == null || (page = render.getPage()) == null || (pagePath = page.getPagePath()) == null) {
            return "";
        }
        return pagePath;
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void openIfNeed(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("MiniAppRemoteDebugManager", "openIfNeed");
        if (isTestServerTask() || isAppAutoTest()) {
            ((BdpAutoTestService) BdpManager.getInst().getService(BdpAutoTestService.class)).setIsAppAutoTest(true);
            if (isTestServerTask()) {
                BdpPool.executeQuickly(new ALambdaS842S0100000_11(this, 540));
            }
        }
        if (isInHdtDebug()) {
            reportHdtDebugStartEvent();
        }
        super.openIfNeed(callback);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void receivePhoneCursorMessage(JSONObject body) throws JSONException {
        Intrinsics.checkNotNullParameter(body, "body");
        JSONObject jSONObjectOptJSONObject = body.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("method");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
        if (Intrinsics.areEqual(strOptString, "app_data")) {
            getMAppData().receiveIdeAppDataChange(jSONObjectOptJSONObject2);
        }
        if ((ChannelUtil.isLocalTest() || getEnableAutoTestReplay()) && strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1747668602) {
                if (iHashCode != -340634492) {
                    if (iHashCode == 1478238845 && strOptString.equals("app_auto_test_close")) {
                        killMiniApp();
                        return;
                    }
                    return;
                }
                if (!strOptString.equals("app_auto_test")) {
                    return;
                }
                ((BdpAutoTestService) BdpManager.getInst().getService(BdpAutoTestService.class)).setIsAppAutoTest(true);
                getMAppAutoTest().receiveIdeAutoTestData(jSONObjectOptJSONObject2);
                return;
            }
            if (!strOptString.equals("app_auto_case_interrupt")) {
                return;
            }
            getMAppAutoTest().cancelReplay();
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void handleLocalFastDebugConnectFail(ErrorCode errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).startUpError(new ErrorCodeEvent(errorCode, errMsg, null, null));
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void sendToRenderView(int i, JSONObject data) throws JSONException {
        BaseRenderView renderView;
        InterfaceC472760IZb debugger;
        AppbrandSinglePage page;
        Intrinsics.checkNotNullParameter(data, "data");
        WebViewManager.IRender render = ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(i);
        if (render != null && (page = render.getPage()) != null) {
            renderView = page.getRenderView();
        } else {
            renderView = null;
        }
        if (renderView != null && !renderView.isDestroyed) {
            if (renderView != null && (debugger = renderView.getDebugger()) != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                debugger.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webview ");
        sb.append(i);
        sb.append(" isDestroyed!!");
        BdpLogger.i("MiniAppRemoteDebugManager", "sendToRenderView", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", data.optInt("id"));
        jSONObject.put("result", new JSONObject());
        sendToWebViewDevTool(jSONObject);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void webViewDOMReady(final int i, final String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        if (!getMIsRemoteDebug()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderViewId: ");
        sb.append(i);
        sb.append(", pagePath: ");
        sb.append(pagePath);
        BdpLogger.i("MiniAppRemoteDebugManager", "webViewDOMReady", StringBuilderCache.release(sb));
        getMHandler().post(new Runnable() { // from class: com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.webViewDOMReady.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (MiniAppRemoteDebugManager.this.mRouteData.contains(Integer.valueOf(i))) {
                    MiniAppRemoteDebugManager.this.sendRenderAppRoute(i, pagePath, RenderType.WEB);
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(MiniAppRemoteDebugManager.this.mRouteData.lastIndexOf(Integer.valueOf(i)) + 1, MiniAppRemoteDebugManager.this.mRouteData.size() - 1);
                    MiniAppRemoteDebugManager miniAppRemoteDebugManager = MiniAppRemoteDebugManager.this;
                    List<Integer> list = miniAppRemoteDebugManager.mRouteData;
                    miniAppRemoteDebugManager.mRouteData = list.subList(iCoerceAtMost, list.size());
                }
            }
        });
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void sendAppRoute(final int i, final String pagePath, final RenderType renderType) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        if (!getMIsRemoteDebug()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderViewId: ");
        sb.append(i);
        sb.append(", pagePath: ");
        sb.append(pagePath);
        BdpLogger.i("MiniAppRemoteDebugManager", "sendAppRoute", StringBuilderCache.release(sb));
        getMHandler().postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.sendAppRoute.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                NativeNestWebViewLoadBase nativeNestWebViewLoadBase;
                AppbrandSinglePage page;
                WebViewManager.IRender render = ((WebViewManager) MiniAppRemoteDebugManager.this.getAppContext().getService(WebViewManager.class)).getRender(i);
                BaseRenderView renderView = null;
                if (render != null && (page = render.getPage()) != null) {
                    renderView = page.getRenderView();
                }
                if ((!(renderView instanceof NativeNestWebViewLoadBase) || (nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) renderView) == null || !nativeNestWebViewLoadBase.isDomReady()) && renderType != RenderType.ANNIE) {
                    MiniAppRemoteDebugManager.this.mRouteData.add(Integer.valueOf(i));
                } else {
                    MiniAppRemoteDebugManager.this.sendRenderAppRoute(i, pagePath, renderType);
                    MiniAppRemoteDebugManager.this.mRouteData.clear();
                }
            }
        }, 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendRenderAppRoute(int r6, java.lang.String r7, com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType r8) throws org.json.JSONException {
        /*
            r5 = this;
            boolean r0 = r5.getMIsRemoteDebug()
            if (r0 != 0) goto L7
            return
        L7:
            int[] r1 = com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.WhenMappings.$EnumSwitchMapping$0
            int r0 = r8.ordinal()
            r0 = r1[r0]
            r3 = 2
            r2 = 1
            if (r0 == r2) goto L98
            if (r0 != r3) goto Lba
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService> r0 = com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService r1 = (com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService) r1
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r0 = r1.getAnnieRenderViewById(r0, r6)
            if (r0 == 0) goto Lba
            boolean r4 = r0.isDestroyed
        L2d:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r1 = 0
            java.lang.String r0 = "sendRenderAppRoute"
            r3[r1] = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "renderViewId: "
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = ", pagePath: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", renderType="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", destroy="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r3[r2] = r0
            java.lang.String r0 = "MiniAppRemoteDebugManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r3)
            if (r4 != 0) goto L97
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r1 = "method"
            java.lang.String r0 = "app_route"
            r3.put(r1, r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "webview_id"
            r2.put(r0, r6)
            java.lang.String r0 = "route"
            r2.put(r0, r7)
            java.lang.String r1 = "render_type"
            java.lang.String r0 = r8.getTypeName()
            r2.put(r1, r0)
            java.lang.String r0 = "params"
            r3.put(r0, r2)
            r5.sendToIde(r3)
            com.tt.miniapp.debug.remote.RemoteDebugAppData r0 = r5.getMAppData()
            r0.sendRenderViewDataToIde(r6)
        L97:
            return
        L98:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.tt.miniapp.WebViewManager> r0 = com.tt.miniapp.WebViewManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.WebViewManager r0 = (com.tt.miniapp.WebViewManager) r0
            com.tt.miniapp.WebViewManager$IRender r0 = r0.getRender(r6)
            if (r0 == 0) goto Lba
            com.tt.miniapp.page.AppbrandSinglePage r0 = r0.getPage()
            if (r0 == 0) goto Lba
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r0 = r0.getRenderView()
            if (r0 == 0) goto Lba
            boolean r4 = r0.isDestroyed
            goto L2d
        Lba:
            r4 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.sendRenderAppRoute(int, java.lang.String, com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType):void");
    }

    public final void uploadResultToTestServer(JSONObject result, long j, String str) {
        JSONObject jsonObjectCustomField;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkNotNullParameter(result, "result");
        BdpLogger.i("MiniAppRemoteDebugManager", "uploadResultToTestServer");
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("autotest_config")) == null || (strOptString = jsonObjectCustomField.optString("taskId")) == null || (strOptString2 = jsonObjectCustomField.optString("caseId")) == null || (strOptString3 = jsonObjectCustomField.optString("executionId")) == null || (strOptString4 = jsonObjectCustomField.optString("mpCaseId")) == null) {
            return;
        }
        new AbsAutoTestRequester().LIZIZ(new C473690Ib6(new C473680Ib5(strOptString, strOptString2, strOptString3, strOptString4, j, result))).start();
        if (str != null) {
            IAppInfo appInfo = getAppContext().getAppInfo();
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("taskId", strOptString);
            jSONObject.put("caseId", strOptString2);
            jSONObject.put("executionId", strOptString3);
            jSONObject.put("mpCaseId", str);
            builder.customField("autotest_config", jSONObject);
            appInfo.setSchemeInfo(builder.build());
            getTestCaseDataFromTestServer();
            return;
        }
        getMHandler().postDelayed(new Runnable() { // from class: com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager.uploadResultToTestServer.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppRemoteDebugManager.this.killMiniApp();
            }
        }, 5000L);
    }
}
