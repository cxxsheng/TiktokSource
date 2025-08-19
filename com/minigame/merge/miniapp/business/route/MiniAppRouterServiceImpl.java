package com.minigame.merge.miniapp.business.route;

import X.C490470J5e;
import X.C491450J8y;
import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppRouterServiceImpl extends RouterService {
    public final String a;

    @Override // com.bytedance.minigame.merge.appbase.route.contextservice.RouterService
    public String getTAG() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppRouterServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = "MiniAppBdpRouteServiceImpl";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.app.Activity] */
    @Override // com.bytedance.minigame.merge.appbase.route.contextservice.RouterService
    public void openMiniApp(RouterService.OpenMiniAppEntity openMiniAppEntity) {
        String str;
        ?? schema;
        Intrinsics.checkNotNullParameter(openMiniAppEntity, "openMiniAppEntity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? schema2 = openMiniAppEntity.getSchema();
        objectRef.element = schema2;
        SchemaInfo.Builder builder = new SchemaInfo.Builder((String) schema2);
        boolean killCurrentProcess = openMiniAppEntity.getKillCurrentProcess();
        String str2 = ProfileManager.VERSION;
        if (!killCurrentProcess) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        builder.customField("killCurrentProcess", str);
        if (!openMiniAppEntity.getForceColdBoot()) {
            str2 = "0";
        }
        builder.customField("forceColdBoot", str2);
        builder.customField("toolbarStyle", String.valueOf(openMiniAppEntity.getToolbarStyle()));
        SchemaInfo schemaInfoBuild = builder.build();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? currentActivity = getAppContext().getCurrentActivity();
        objectRef2.element = currentActivity;
        if (currentActivity == 0) {
            objectRef2.element = getAppContext().getCurrentActivity();
        }
        if (objectRef2.element == 0) {
            return;
        }
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != 0) {
            objectRef.element = schema;
        }
        final ALambdaS285S0300000_11 aLambdaS285S0300000_11 = new ALambdaS285S0300000_11(objectRef, (Ref.ObjectRef<String>) openMiniAppEntity, (RouterService.OpenMiniAppEntity) this, (MiniAppRouterServiceImpl) 22);
        if (getAppContext().getAppInfo().isLandScape() && !openMiniAppEntity.isOpenMiniGame()) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J5d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(objectRef2.element, 1);
                    final Function0<Unit> function0 = aLambdaS285S0300000_11;
                    BdpThreadUtil.runOnWorkThread(new Runnable(function0) { // from class: X.0J5f
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(function0, "function");
                            this.a = function0;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                }
            });
        } else {
            aLambdaS285S0300000_11.invoke();
        }
    }

    public final void LIZ(RouterService.OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        if (openSchemaEntity.getNeedTurnToPortrait() && getAppContext().getAppInfo().isLandScape()) {
            BdpPool.runOnMain(new ALambdaS285S0300000_11(this, (MiniAppRouterServiceImpl) openSchemaEntity, (RouterService.OpenSchemaEntity) extendOperateListener, (ExtendOperateListener<OpenSchemaError>) 25));
            return;
        }
        if (getAppContext().getCurrentActivity() != null) {
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", true, new BdpAwemeService.JsEventCallback() { // from class: X.0J5b
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                    ((MiniGameMenuToastService) this.LIZ.getAppContext().getService(MiniGameMenuToastService.class)).finishSchemaPage();
                    ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", false, null);
                }
            });
        }
        doOpenSchema(openSchemaEntity, extendOperateListener);
    }

    @Override // com.bytedance.minigame.merge.appbase.route.contextservice.RouterService
    public void openSchema(RouterService.OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        Intrinsics.checkNotNullParameter(openSchemaEntity, "openSchemaEntity");
        ((MiniGameMenuToastService) getAppContext().getService(MiniGameMenuToastService.class)).setOpeningSchemaPage();
        if (openSchemaEntity.getWithoutMiddleActivity()) {
            if (getAppContext().getAppInfo().isLandScape()) {
                if (((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getIsNoNeedOpenSchemaMiddleActivity()) {
                    LIZ(openSchemaEntity, extendOperateListener);
                    return;
                } else {
                    LIZIZ(openSchemaEntity, extendOperateListener);
                    return;
                }
            }
            LIZ(openSchemaEntity, extendOperateListener);
            return;
        }
        LIZIZ(openSchemaEntity, extendOperateListener);
    }

    public final void LIZIZ(RouterService.OpenSchemaEntity openSchemaEntity, final ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        String str;
        Uri uri = openSchemaEntity.getUri();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String queryParameter = uri.getQueryParameter("launchflag");
        ProcessIpcUtil.fillCrossProcessCallbackUri(builderBuildUpon, new IpcCallback() { // from class: X.0J0C
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                ExtendOperateListener<OpenSchemaError> extendOperateListener2 = extendOperateListener;
                if (extendOperateListener2 != null) {
                    extendOperateListener2.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("ipc fail"));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("hostProcess");
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onIpcCallback(android.os.Bundle r5) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r5 == 0) goto L49
                    java.lang.String r0 = "openSchemaResult"
                    boolean r0 = r5.getBoolean(r0)
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r0 = "openSchemaFailType"
                    int r0 = r5.getInt(r0)
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                    if (r1 == 0) goto L30
                    boolean r0 = r1.booleanValue()
                    if (r0 == 0) goto L30
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError> r1 = r2
                    if (r1 == 0) goto L2c
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r0.createOK()
                    r1.onCompleted(r0)
                L2c:
                    r4.finishListenIpcCallback()
                    return
                L30:
                    if (r2 == 0) goto L49
                    r1 = 1
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L49
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError> r2 = r2
                    if (r2 == 0) goto L2c
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
                    com.bytedance.bdp.appbase.context.service.operate.sync.ResultType r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ResultType.ERROR_FEATURE_NOT_SUPPORTED
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r1.createSpecifyCommonError(r0, r3)
                    r2.onCompleted(r0)
                    goto L2c
                L49:
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError> r2 = r2
                    if (r2 == 0) goto L2c
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
                    java.lang.String r0 = "unknown error"
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r1.createInternalError(r0)
                    r2.onCompleted(r0)
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0J0C.onIpcCallback(android.os.Bundle):void");
            }
        });
        if (((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableOpenSchemaAnimation()) {
            if (LocaleManager.getInst().isRTL()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("isNeedRTLAnim", str);
        }
        C490470J5e c490470J5e = new C490470J5e();
        if (openSchemaEntity.getInCurrentTask()) {
            queryParameter = "currentTask";
        }
        c490470J5e.LIZJ = queryParameter;
        c490470J5e.LIZIZ = openSchemaEntity.getIgnoreMultiJump();
        c490470J5e.LIZ = true;
        c490470J5e.LIZLLL = openSchemaEntity.getDelayTime();
        c490470J5e.LJ = openSchemaEntity.getNeedTurnToPortrait();
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null && (currentActivity = getAppContext().getCurrentActivity()) == null) {
            if (extendOperateListener != null) {
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("activity is null"));
            }
        } else {
            C491450J8y.LJIIIZ(getAppContext(), currentActivity, builderBuildUpon.toString(), c490470J5e);
            if (getAppContext().getCurrentActivity() != null) {
                ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", true, new BdpAwemeService.JsEventCallback() { // from class: X.0J5c
                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                    public final void onReceiveJsEvent(String str2, JSONObject jSONObject) {
                        ((MiniGameMenuToastService) this.LIZ.getAppContext().getService(MiniGameMenuToastService.class)).finishSchemaPage();
                        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", false, null);
                    }
                });
            }
        }
    }

    public final void doOpenSchema(RouterService.OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("openInPost", openSchemaEntity.getOpenInPost());
                jSONObject.put("isLandscape", getAppContext().getAppInfo().isLandScape());
                jSONObject.put("appIcon", getAppContext().getAppInfo().getIcon());
                jSONObject.put("appName", getAppContext().getAppInfo().getAppName());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.rou.MiniAppRouterServiceImpl", "doOpenSchema", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("put open schema params err, err=");
                sb.append(e);
                BdpLogger.e(StringBuilderCache.release(sb), new Object[0]);
            }
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).openSchema(currentActivity, openSchemaEntity.getUri().toString(), getAppContext().getAppInfo().getAppId(), new ALambdaS948S0100000_11(extendOperateListener, (ExtendOperateListener<OpenSchemaError>) 354), jSONObject);
        }
    }
}
