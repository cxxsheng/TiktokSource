package com.tt.miniapp.business.route;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppRouterServiceImpl extends RouterService {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.route.contextservice.RouterService
    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppRouterServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "MiniAppBdpRouteServiceImpl";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.app.Activity] */
    @Override // com.bytedance.bdp.appbase.route.contextservice.RouterService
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
        final ALambdaS285S0300000_11 aLambdaS285S0300000_11 = new ALambdaS285S0300000_11(objectRef, (Ref.ObjectRef<String>) openMiniAppEntity, (RouterService.OpenMiniAppEntity) this, (MiniAppRouterServiceImpl) 45);
        if (getAppContext().getAppInfo().isLandScape() && !openMiniAppEntity.isOpenMiniGame() && !WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation((Context) objectRef2.element)) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.business.route.MiniAppRouterServiceImpl.openMiniApp.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(objectRef2.element, 1);
                    final Function0<Unit> function0 = aLambdaS285S0300000_11;
                    BdpThreadUtil.runOnWorkThread(new Runnable(function0) { // from class: com.tt.miniapp.business.route.MiniAppRouterServiceImpl$sam$java_lang_Runnable$0
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 function;

                        {
                            Intrinsics.checkNotNullParameter(function0, "function");
                            this.function = function0;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.function.invoke();
                        }
                    });
                }
            });
        } else {
            aLambdaS285S0300000_11.invoke();
        }
    }

    private final Uri appendParamWhenOpenIMChat(BdpAppContext bdpAppContext, Uri uri) throws JSONException {
        JSONObject bdpLog;
        String strOptString;
        JSONObject bdpLog2;
        String strOptString2;
        String anchorId;
        String authorId;
        if (Intrinsics.areEqual(uri.getHost(), "chat") && Intrinsics.areEqual(uri.getPath(), "/message")) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            String queryParameter = uri.getQueryParameter("enter_from");
            if (queryParameter == null || queryParameter.length() == 0) {
                builderBuildUpon.appendQueryParameter("enter_from", "miniapp");
            }
            String queryParameter2 = uri.getQueryParameter("previous_page");
            if (queryParameter2 == null || queryParameter2.length() == 0) {
                builderBuildUpon.appendQueryParameter("previous_page", bdpAppContext.getAppInfo().getEntranceForm());
            }
            JSONObject jSONObject = new JSONObject();
            SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && (authorId = schemeInfo.getAuthorId()) != null && authorId.length() > 0) {
                builderBuildUpon.appendQueryParameter("author_id", authorId);
                jSONObject.put("author_id", authorId);
            }
            SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (anchorId = schemeInfo2.getAnchorId()) != null && anchorId.length() > 0) {
                builderBuildUpon.appendQueryParameter("anchor_id", anchorId);
                jSONObject.put("anchor_id", anchorId);
            }
            SchemaInfo schemeInfo3 = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo3 != null && (bdpLog2 = schemeInfo3.getBdpLog()) != null && (strOptString2 = bdpLog2.optString("group_id")) != null && strOptString2.length() > 0) {
                builderBuildUpon.appendQueryParameter("video_id", strOptString2);
                jSONObject.put("video_id", strOptString2);
            }
            SchemaInfo schemeInfo4 = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo4 != null && (bdpLog = schemeInfo4.getBdpLog()) != null && (strOptString = bdpLog.optString("room_id")) != null && strOptString.length() > 0) {
                builderBuildUpon.appendQueryParameter("room_id", strOptString);
                jSONObject.put("room_id", strOptString);
            }
            builderBuildUpon.appendQueryParameter("extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
            return uriBuild;
        }
        return uri;
    }

    @Override // com.bytedance.bdp.appbase.route.contextservice.RouterService
    public void openSchema(RouterService.OpenSchemaEntity openSchemaEntity, final ExtendOperateListener<OpenSchemaError> extendOperateListener) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(openSchemaEntity, "openSchemaEntity");
        Uri uriAppendParamWhenOpenIMChat = appendParamWhenOpenIMChat(getAppContext(), openSchemaEntity.getUri());
        Uri.Builder builderBuildUpon = uriAppendParamWhenOpenIMChat.buildUpon();
        String queryParameter = uriAppendParamWhenOpenIMChat.getQueryParameter("launchflag");
        ProcessIpcUtil.fillCrossProcessCallbackUri(builderBuildUpon, new IpcCallback() { // from class: com.tt.miniapp.business.route.MiniAppRouterServiceImpl.openSchema.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcConnectError() {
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
            public void onIpcCallback(android.os.Bundle r5) {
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
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError> r1 = r2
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
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError> r2 = r2
                    if (r2 == 0) goto L2c
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
                    com.bytedance.bdp.appbase.context.service.operate.sync.ResultType r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ResultType.ERROR_FEATURE_NOT_SUPPORTED
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r1.createSpecifyCommonError(r0, r3)
                    r2.onCompleted(r0)
                    goto L2c
                L49:
                    com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener<com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError> r2 = r2
                    if (r2 == 0) goto L2c
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult.Companion
                    java.lang.String r0 = "unknown error"
                    com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult r0 = r1.createInternalError(r0)
                    r2.onCompleted(r0)
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.business.route.MiniAppRouterServiceImpl.C2434481.onIpcCallback(android.os.Bundle):void");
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
        ActivityUtil.OpenSchemaExtraConfig openSchemaExtraConfig = new ActivityUtil.OpenSchemaExtraConfig();
        if (openSchemaEntity.getInCurrentTask()) {
            queryParameter = "currentTask";
        }
        openSchemaExtraConfig.launchFlag = queryParameter;
        openSchemaExtraConfig.ignoreMultiJump = openSchemaEntity.getIgnoreMultiJump();
        openSchemaExtraConfig.waitSnapshot = true;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null && (currentActivity = getAppContext().getCurrentActivity()) == null) {
            if (extendOperateListener != null) {
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("activity is null"));
                return;
            }
            return;
        }
        ActivityUtil.startOpenSchemaActivity(getAppContext(), currentActivity, builderBuildUpon.toString(), openSchemaExtraConfig);
    }
}
