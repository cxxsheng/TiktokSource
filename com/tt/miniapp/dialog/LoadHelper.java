package com.tt.miniapp.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LoadHelper {
    public static void handleHostProcessFail(Context context, ErrorCodeEvent errorCodeEvent) {
        handleHostProcessFail(context, errorCodeEvent, true);
    }

    public static void handleMiniProcessFail(BdpAppContext bdpAppContext, ErrorCodeEvent errorCodeEvent) {
        handleMiniProcessFail(bdpAppContext, errorCodeEvent, true);
    }

    public static void showJscMemoryLowDialog(final Activity activity, final Runnable runnable) {
        final String string = ResUtils.getString(R.string.__res_0x7f1159db);
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.dialog.LoadHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setParams(null);
                builder.setTitle(null);
                builder.setContent(string);
                builder.showCancel(true);
                builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115a1c));
                builder.setCancelColor(null);
                builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f11598c));
                builder.setConfirmColor(null);
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(activity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.dialog.LoadHelper.4.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onConfirmClick() {
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                });
            }
        });
    }

    public static void handleHostProcessFail(final Context context, ErrorCodeEvent errorCodeEvent, boolean z) {
        if (!ProcessUtils.isMainProcess(context)) {
            return;
        }
        BdpLogger.e("LoadHelper", "showLoadFailDialog fail", new Throwable());
        monitorErrorEvent(null, errorCodeEvent.getOldCode(), "");
        if (z) {
            final StringBuilder sb = new StringBuilder();
            sb.append(ResUtils.getString(R.string.__res_0x7f1159e7));
            sb.append(errorCodeEvent.getOldCode());
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.dialog.LoadHelper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Context context2 = context;
                    if (context2 == null) {
                        return;
                    }
                    if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                        builder.setParams(null);
                        builder.setTitle(null);
                        builder.setContent(sb.toString());
                        builder.showCancel(false);
                        builder.setCancelText(null);
                        builder.setCancelColor(null);
                        builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f11598c));
                        builder.setConfirmColor(null);
                        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal((Activity) context, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.dialog.LoadHelper.2.1
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onCancelClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public void onConfirmClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }
                        });
                        return;
                    }
                    ToastManager.getGlobalInstance().showToast(context, sb.toString());
                }
            });
        }
    }

    public static void monitorErrorEvent(BdpAppContext bdpAppContext, String str, String str2) {
        BdpLogger.e("LoadHelper", "errorCode:", str, "errMsg:", str2);
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", 5000);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        jsonBuilder.put("errCode2", str);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        jsonBuilder2.put("errCode2", str);
        AppBrandMonitor.event(bdpAppContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
    }

    public static void handleMiniProcessFail(final BdpAppContext bdpAppContext, final ErrorCodeEvent errorCodeEvent, boolean z) {
        final Activity currentActivity;
        if (bdpAppContext == null || (currentActivity = bdpAppContext.getCurrentActivity()) == null) {
            return;
        }
        String oldCode = errorCodeEvent.getOldCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stack: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        monitorErrorEvent(bdpAppContext, oldCode, StringBuilderCache.release(sb));
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        if (appInfo != null && appInfo.getSchemeInfo() != null && ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(bdpAppContext, currentActivity, appInfo.getSchemeInfo().toSchema())) {
            ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, errorCodeEvent.getDetailMsg());
            return;
        }
        final boolean z2 = true;
        if (z) {
            final StringBuilder sb2 = new StringBuilder();
            String string = ResUtils.getString(R.string.__res_0x7f115a25);
            String strReplaceMicroAppCallName = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceMicroAppCallName();
            if (!TextUtils.isEmpty(strReplaceMicroAppCallName)) {
                string = strReplaceMicroAppCallName;
            }
            if (!NetUtil.isNetworkAvailable(currentActivity)) {
                sb2.append(ResUtils.getString(R.string.__res_0x7f115a2d));
            } else {
                ErrorCode errorCode = errorCodeEvent.errorCode;
                if (errorCode == ErrorCode.META.PERMISSION_DENY) {
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a13));
                } else if (errorCode == ErrorCode.META.QRCODE_EXPIRED) {
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a14));
                } else if (errorCode == ErrorCode.MAIN.REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL) {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a77));
                } else if (errorCode == ErrorCode.META.OFFLINE) {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a46));
                } else if (errorCode == ErrorCode.META.NOT_ONLINE) {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a39));
                } else if (errorCode == ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE) {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a38));
                } else if (errorCode == ErrorCode.META.INVALID_JS_SDK) {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f1159cb));
                } else {
                    sb2.append(string);
                    sb2.append(ResUtils.getString(R.string.__res_0x7f115a12));
                }
            }
            if (DebugUtil.debug()) {
                sb2.append("(");
                sb2.append(errorCodeEvent.getCode());
                sb2.append(")");
                sb2.append(errorCodeEvent.getDetailMsg());
            }
            BdpLogger.e("LoadHelper", "showLoadFailDialog fail", new Throwable());
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.dialog.LoadHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    if (bdpAppContext2 instanceof MiniAppContext) {
                        if (!((MiniAppViewService) bdpAppContext2.getService(MiniAppViewService.class)).showFailMessage(sb2.toString(), z2)) {
                            BdpAppContext bdpAppContext3 = bdpAppContext;
                            Activity activity = currentActivity;
                            String string2 = sb2.toString();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(errorCodeEvent.getCode());
                            sb3.append("");
                            LoadHelper.realShowLoadFailDialog(bdpAppContext3, activity, string2, StringBuilderCache.release(sb3));
                            return;
                        }
                        return;
                    }
                    ToastUtils.INSTANCE.showToast(bdpAppContext2.getApplicationContext(), sb2.toString(), 1);
                }
            });
        }
        InnerEventHelper.mpLoadResult(bdpAppContext, errorCodeEvent, ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getDuration(), "fail", ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getOpenDuration(), ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getTotalDuration(), false, false);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("load fail! ");
            sb3.append(errorCodeEvent.getDetailMsg());
            BdpLogger.d("LoadHelper", StringBuilderCache.release(sb3));
        }
    }

    public static void realShowLoadFailDialog(final BdpAppContext bdpAppContext, Activity activity, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        if (DebugUtil.debug()) {
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
        }
        if (activity != null && !activity.isFinishing()) {
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setParams(null);
            builder.setTitle(null);
            builder.setContent(sb.toString());
            builder.showCancel(false);
            builder.setCancelText(null);
            builder.setCancelColor(null);
            builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115982));
            builder.setConfirmColor(null);
            ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(activity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.dialog.LoadHelper.3
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "launch_error_modal");
                }
            });
        }
    }
}
