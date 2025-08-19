package com.tt.miniapp.inner;

import X.C483300Iqb;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.backuppage.BackupPageActivity;
import com.tt.miniapp.extraWeb.control.ModalWebViewControl;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.JsErrorEventSender;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InnerServiceImpl extends InnerService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public JSONObject getNetCommonParams() {
        return HostProcessBridge.getNetCommonParams();
    }

    private final JsRuntime getJsRuntime() {
        return ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public List<String> getCanJumpOtherMiniAppList() {
        Map<String, List<String>> domainMap = ((DomainService) getAppContext().getService(DomainService.class)).getDomainMap();
        if (domainMap != null) {
            List<String> list = domainMap.get("appids");
            Intrinsics.checkNotNull(list);
            return list;
        }
        return null;
    }

    public final JsErrorEventSender.ExtraParam buildExtraParam() {
        String strCutHtmlSuffix;
        String currentPagePath = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath == null) {
            strCutHtmlSuffix = null;
        } else {
            strCutHtmlSuffix = AppConfigParser.cutHtmlSuffix(currentPagePath);
        }
        return new JsErrorEventSender.ExtraParam(strCutHtmlSuffix, C483300Iqb.b.getLoadSoVersionCode());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public boolean closeModalWebView(int i) {
        return ((ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class)).closeModalWebView(i);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void reportJsRuntimeError(InnerService.JsRuntimeError jsRuntimeError) {
        Intrinsics.checkNotNullParameter(jsRuntimeError, "jsRuntimeError");
        BlankViewUtil.mLastErrorLog = jsRuntimeError.getMessage();
        BdpPool.postLogicQuickly(new ALambdaS536S0200000_11(this, jsRuntimeError, BuildConfig.VERSION_CODE));
    }

    private final String appendURL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppbrandConstant.OpenApi.getInst().getCurrentDomain());
        sb.append('/');
        sb.append(str);
        sb.append('?');
        sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void preloadMiniProgram(String str, final InnerService.ICallbackResult callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HostProcessBridge.preloadMiniApp(str, new IpcBaseCallback<Bundle>() { // from class: com.tt.miniapp.inner.InnerServiceImpl.preloadMiniProgram.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Bundle bundle) {
                if (i != 100) {
                    if (i == 104) {
                        callback.onFail(0, "ipc fail");
                    }
                } else {
                    if (bundle != null) {
                        if (bundle.getBoolean("preload_app_result")) {
                            callback.onSuccess(null);
                            return;
                        } else {
                            callback.onFail(0, bundle.getString("preload_app_failed_message", "ipc fail"));
                            return;
                        }
                    }
                    callback.onFail(0, "ipc fail");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void openModalWebView(String str, final InnerService.ICallbackResult callback) throws IOException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ModalWebViewControl modalWebViewControl = (ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class);
        final String str2 = "ApiOpenModalWebViewCtrl";
        modalWebViewControl.openModalWebView(str, new ModalWebViewControl.OpenModalWebViewListener() { // from class: com.tt.miniapp.inner.InnerServiceImpl.openModalWebView.1
            @Override // com.tt.miniapp.extraWeb.control.ModalWebViewControl.OpenModalWebViewListener
            public final void onOpenModalWebView(boolean z, int i, String str3, int i2) throws JSONException {
                if (z) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", String.valueOf(i2));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.inn1.InnerServiceImpl$openModalWebView$1", "onOpenModalWebView", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e(str2, e);
                        callback.onFail(0, e.toString());
                    }
                    callback.onSuccess(jSONObject);
                    return;
                }
                modalWebViewControl.closeModalWebView(i2);
                try {
                    new JSONObject().put("errCode", i);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.inn1.InnerServiceImpl$openModalWebView$1", "onOpenModalWebView", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e(str2, e2);
                    callback.onFail(0, e2.toString());
                }
                callback.onFail(Integer.valueOf(i), str3);
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void sendMsgToJsCore(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(event, str);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void operateModalWebViewShowState(Integer num, boolean z, final InnerService.ICallbackResult callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ModalWebViewControl modalWebViewControl = (ModalWebViewControl) getAppContext().getService(ModalWebViewControl.class);
        Intrinsics.checkNotNull(num);
        modalWebViewControl.operateModalWebViewShowState(num.intValue(), z, new ModalWebViewControl.OperateModalWebViewShowStateListener() { // from class: com.tt.miniapp.inner.InnerServiceImpl.operateModalWebViewShowState.1
            @Override // com.tt.miniapp.extraWeb.control.ModalWebViewControl.OperateModalWebViewShowStateListener
            public final void onOperateShowStateFinish(boolean z2) {
                if (z2) {
                    callback.onSuccess(null);
                } else {
                    callback.onFail(1002, "invalid webview id");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void showErrorPage(String errorPageType, final boolean z, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(errorPageType, "errorPageType");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (Intrinsics.areEqual("appblock", errorPageType)) {
            ((BlockPageManager) getAppContext().getService(BlockPageManager.class)).handleErrorPage();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showErrorPage, ");
        sb.append(z);
        sb.append(' ');
        sb.append(z2);
        sb.append(" currentActivity: ");
        sb.append(currentActivity);
        BdpLogger.i("InnerServiceImpl", StringBuilderCache.release(sb));
        ExitReasonService exitReasonService = (ExitReasonService) getAppContext().getService(ExitReasonService.class);
        if (exitReasonService != null) {
            exitReasonService.setExitReason(ExitReason.FE_SHOW_ERROR_PAGE, errorPageType);
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (currentActivity != null && !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(getAppContext(), currentActivity, schemeInfo.toSchema()))) {
            if (z2 && currentActivity != null) {
                Intent intent = new Intent(currentActivity, (Class<?>) BackupPageActivity.class);
                intent.putExtra("key_url", appendURL(errorPageType));
                intent.putExtra("key_unique_id", getAppContext().getUniqueId());
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            } else {
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(currentActivity, appendURL(errorPageType), null, true);
            }
        }
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.inner.InnerServiceImpl.showErrorPage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    ((LaunchScheduler) this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(CameraPositionSearchWaitTime.DEFAULT);
                } else {
                    ((LaunchScheduler) this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100);
                }
            }
        });
    }
}
