package com.tt.miniapp.business.extra.launchapp.strategy;

import X.C1809170x4S;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppConstant$ActionWhenNotInstall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.tt.miniapp.business.extra.launchapp.util.LaunchAppEventUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.ALambdaS146S0110000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ObtainAppStrategy extends BaseStrategy {
    public static final Companion Companion = new Companion();
    public LaunchAppStrategyManager.ResultCallback mCallback;

    public static final class Companion {
    }

    public final void cancelDownloadTask() {
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.cancelDownloadTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((DownloadService) ObtainAppStrategy.this.getAppContext().getService(DownloadService.class)).operateDownloadTask(ObtainAppStrategy.this.parseDownloadModel(true), new OnCancelDownloadTaskCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.cancelDownloadTask.1.1
                    @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCancelDownloadTaskCallback
                    public void onFinish() {
                        this.this$0.createDownloadTask();
                    }

                    {
                        super();
                    }
                });
            }
        });
    }

    public final void createDownloadTask() {
        ((DownloadService) getAppContext().getService(DownloadService.class)).createDownloadTask(parseDownloadModel(false), new OnCreateDownloadTaskCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.createDownloadTask.1
            @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCreateDownloadTaskCallback
            public void onInstalledSuccess() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ObtainAppStrategy", "app install success");
                }
                LaunchAppStrategyManager.ResultCallback resultCallback = ObtainAppStrategy.this.mCallback;
                if (resultCallback != null) {
                    resultCallback.onResult(LaunchAppStrategyManager.ResultType.INSTALL_FINISH, "app install success");
                }
                LaunchAppEventUtil.INSTANCE.reportInstallResult(ObtainAppStrategy.this.getAppContext(), "success", "app install success");
            }

            {
                super();
            }

            @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCreateDownloadTaskCallback
            public void onTaskCreated(JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (DebugUtil.DEBUGLOG) {
                    Object[] objArr = new Object[2];
                    objArr[0] = "onTaskCreated";
                    if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    objArr[1] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    BdpLogger.d("ObtainAppStrategy", objArr);
                }
            }

            @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCreateDownloadTaskCallback
            public void onDownloadCanceled(JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ObtainAppStrategy", "onDownloadCanceled", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                LaunchAppStrategyManager.ResultCallback resultCallback = ObtainAppStrategy.this.mCallback;
                if (resultCallback != null) {
                    resultCallback.onResult(LaunchAppStrategyManager.ResultType.DOWNLOAD_FAIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                LaunchAppEventUtil.INSTANCE.reportDownloadResult(ObtainAppStrategy.this.getAppContext(), "cancel", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCreateDownloadTaskCallback
            public void onDownloadSuccess(JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ObtainAppStrategy", "onDownloadSuccess", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                LaunchAppStrategyManager.ResultCallback resultCallback = ObtainAppStrategy.this.mCallback;
                if (resultCallback != null) {
                    resultCallback.onResult(LaunchAppStrategyManager.ResultType.DOWNLOAD_OK, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                LaunchAppEventUtil.INSTANCE.reportDownloadResult(ObtainAppStrategy.this.getAppContext(), "success", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.OnCreateDownloadTaskCallback
            public void onDownloadFail(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(i);
                sb.append("message:");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ObtainAppStrategy", "onDownloadFail", strRelease);
                }
                LaunchAppStrategyManager.ResultCallback resultCallback = ObtainAppStrategy.this.mCallback;
                if (resultCallback != null) {
                    resultCallback.onResult(LaunchAppStrategyManager.ResultType.DOWNLOAD_FAIL, strRelease);
                }
                LaunchAppEventUtil.INSTANCE.reportDownloadResult(ObtainAppStrategy.this.getAppContext(), "fail", strRelease);
            }
        });
    }

    private final String getDownloadTaskStatus() {
        JSONObject downloadTaskStatus = ((DownloadService) getAppContext().getService(DownloadService.class)).getDownloadTaskStatus(parseDownloadModel(false));
        if (downloadTaskStatus == null) {
            return "idle";
        }
        String strOptString = downloadTaskStatus.optString("status");
        Intrinsics.checkNotNullExpressionValue(strOptString, "taskStatus.optString(KEY_STATUS)");
        return strOptString;
    }

    public final void requestPermission() {
        if (!checkPermission(getAppContext().getApplicationContext())) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
            ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(linkedHashSet, new PermissionRequestAction() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy.requestPermission.1
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public void onGranted() {
                    BdpPool.execute(new ALambdaS866S0100000_35(ObtainAppStrategy.this, 405));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public void onDenied(List<BdpPermissionResult> permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    LaunchAppEventUtil.INSTANCE.reportDownloadResult(ObtainAppStrategy.this.getAppContext(), "fail", "system auth deny");
                    LaunchAppStrategyManager.ResultCallback resultCallback = ObtainAppStrategy.this.mCallback;
                    if (resultCallback != null) {
                        resultCallback.onResult(LaunchAppStrategyManager.ResultType.SYSTEM_AUTH_DENY, "system auth deny");
                    }
                }
            }, "bpea-miniapp_ObtainAppStrategy_permission");
            return;
        }
        BdpPool.execute(new ALambdaS866S0100000_35(this, 406));
    }

    private final boolean isDownloading() {
        String downloadTaskStatus = getDownloadTaskStatus();
        switch (downloadTaskStatus.hashCode()) {
            case -1422950650:
                if (!downloadTaskStatus.equals("active")) {
                    return false;
                }
                return true;
            case -579210487:
                if (!downloadTaskStatus.equals("connected")) {
                    return false;
                }
                return true;
            case -318370553:
                if (!downloadTaskStatus.equals("prepare")) {
                    return false;
                }
                return true;
            case 108405416:
                if (!downloadTaskStatus.equals("retry")) {
                    return false;
                }
                return true;
            case 109757538:
                if (!downloadTaskStatus.equals("start")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public abstract class OnCancelDownloadTaskCallback implements DownloadCallback {
        public abstract void onFinish();

        public OnCancelDownloadTaskCallback() {
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onSuccess(JSONObject jSONObject) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            if (DebugUtil.DEBUGLOG) {
                Object[] objArr = new Object[2];
                objArr[0] = "cancel task success";
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                objArr[1] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                BdpLogger.d("ObtainAppStrategy", objArr);
            }
            onFinish();
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onDownloadTaskStateChanged(String str, JSONObject jSONObject) {
            onFinish();
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onFailure(int i, String str) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(i);
                sb.append("message:");
                sb.append(str);
                BdpLogger.d("ObtainAppStrategy", "cancel task fail", StringBuilderCache.release(sb));
            }
            onFinish();
        }
    }

    public abstract class OnCreateDownloadTaskCallback implements DownloadCallback {
        public abstract void onDownloadCanceled(JSONObject jSONObject);

        public abstract void onDownloadFail(int i, String str);

        public abstract void onDownloadSuccess(JSONObject jSONObject);

        public abstract void onInstalledSuccess();

        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onSuccess(JSONObject jSONObject) {
        }

        public abstract void onTaskCreated(JSONObject jSONObject);

        public OnCreateDownloadTaskCallback() {
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onFailure(int i, String str) {
            onDownloadFail(i, str);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
        public void onDownloadTaskStateChanged(String str, JSONObject jSONObject) {
            int iOptInt;
            String strOptString;
            if (str == null) {
                return;
            }
            switch (str.hashCode()) {
                case -1281977283:
                    if (str.equals("failed")) {
                        if (jSONObject != null) {
                            iOptInt = jSONObject.optInt("errCode");
                            strOptString = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                        } else {
                            iOptInt = -1;
                            strOptString = null;
                        }
                        onDownloadFail(iOptInt, strOptString);
                        break;
                    }
                    break;
                case -1274442605:
                    if (str.equals("finish")) {
                        onDownloadSuccess(jSONObject);
                        break;
                    }
                    break;
                case -123173735:
                    if (str.equals("canceled")) {
                        onDownloadCanceled(jSONObject);
                        break;
                    }
                    break;
                case 1957569947:
                    if (str.equals("install")) {
                        onInstalledSuccess();
                        break;
                    }
                    break;
            }
        }
    }

    private final boolean checkPermission(Context context) {
        return ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    @Override // com.tt.miniapp.business.extra.launchapp.strategy.BaseStrategy
    public void action(LaunchAppStrategyManager.ResultCallback resultCallback) {
        if (getInstalled()) {
            if (resultCallback != null) {
                resultCallback.onResult(LaunchAppStrategyManager.ResultType.NEED_UPDATE, "need update");
            }
            LaunchAppEventUtil.INSTANCE.reportLaunchResult(getAppContext(), "fail", "need update");
        } else {
            if (resultCallback != null) {
                resultCallback.onResult(LaunchAppStrategyManager.ResultType.NOT_INSTALL, "app not install");
            }
            LaunchAppEventUtil.INSTANCE.reportLaunchResult(getAppContext(), "fail", "app not install");
        }
        if (getParam().LIZLLL != LaunchAppConstant$ActionWhenNotInstall.DOWNLOAD) {
            return;
        }
        this.mCallback = resultCallback;
        BdpPool.runOnMain(new ALambdaS146S0110000_35(this, isDownloading(), 3));
    }

    public final DownloadModel parseDownloadModel(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", getParam().LJ);
        jSONObject.put("app_name", getParam().LIZIZ);
        jSONObject.put("pkg_name", getParam().LIZ);
        jSONObject.put("download_url", getParam().LJ);
        if (z) {
            jSONObject.put("operation", "cancel");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("product_type", "launch_app");
        jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        DownloadModel downloadModelFromJson = DownloadModel.fromJson(jSONObject);
        Intrinsics.checkNotNullExpressionValue(downloadModelFromJson, "fromJson(json)");
        return downloadModelFromJson;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObtainAppStrategy(BdpAppContext appContext, C1809170x4S param, boolean z) {
        super(appContext, param, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
