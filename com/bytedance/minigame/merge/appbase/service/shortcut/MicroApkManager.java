package com.bytedance.minigame.merge.appbase.service.shortcut;

import X.C472780IZd;
import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MicroApkManager {
    public final BdpAppContext context;
    public HashMap<String, ApkRequest> mApkStatusMap;
    public final Lazy mInstallQueue$delegate;
    public ApkRequest mInstallingRequest;
    public boolean mRequestedForInstall;
    public final String sTAG;

    public interface InstallQueueListener {
        void onResult(ApkRequest apkRequest, int i);
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final class MicroApkInstallQueue {
        public final int STATUS_RUNNING = 1;
        public final LinkedHashMap<String, ArrayList<ApkInstallStatusCallback>> mStatusCallbackMap = new LinkedHashMap<>();
        public final Queue<ApkRequest> mRequest = new LinkedList();
        public final int STATUS_IDLE;
        public int mState = this.STATUS_IDLE;

        private final int getState() {
            int i;
            synchronized (this) {
                i = this.mState;
            }
            return i;
        }

        public final void release() {
            synchronized (this) {
                this.mStatusCallbackMap.clear();
                this.mRequest.clear();
            }
        }

        private final void startInternal() {
            ApkRequest apkRequestPoll;
            MicroApkManager microApkManager = MicroApkManager.this;
            synchronized (this) {
                apkRequestPoll = this.mRequest.poll();
                if (apkRequestPoll != null) {
                    microApkManager.mInstallingRequest = apkRequestPoll;
                    setState(this.STATUS_RUNNING);
                } else {
                    setState(this.STATUS_IDLE);
                }
            }
            final ApkRequest apkRequest = apkRequestPoll;
            if (apkRequest != null) {
                final MicroApkManager microApkManager2 = MicroApkManager.this;
                ShortcutEventReporter.reportClick(microApkManager2.getContext(), ShortcutEventReporter.getTriggerType(apkRequest.getRequestCaller()));
                final MicroApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1 microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1 = new MicroApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1(this, apkRequest);
                microApkManager2.getApkAndRequestInfo(apkRequest, new ApkInstallStatusCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager$MicroApkInstallQueue$startInternal$2$1
                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
                    public void onResult(int i) {
                        if (i == 10) {
                            final MicroApkManager microApkManager3 = microApkManager2;
                            final ApkRequest apkRequest2 = apkRequest;
                            final MicroApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1 microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$12 = microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1;
                            microApkManager3.checkInstallPermission(new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager$MicroApkInstallQueue$startInternal$2$1$onResult$1
                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public void onGranted() throws JSONException {
                                    microApkManager3.installEntranceApk(apkRequest2, microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$12);
                                }

                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public void onDenied(List<PermitResult> permissions) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$12.onResult(apkRequest2, 0);
                                }
                            });
                            return;
                        }
                        microApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1.onResult(apkRequest, i);
                    }
                });
            }
        }

        private final void setState(int i) {
            synchronized (this) {
                this.mState = i;
            }
        }

        public MicroApkInstallQueue() {
        }

        public final void start(ApkRequest request, ApkInstallStatusCallback apkInstallStatusCallback) {
            Intrinsics.checkNotNullParameter(request, "request");
            enqueue(request, apkInstallStatusCallback);
            if (getState() != this.STATUS_IDLE) {
                return;
            }
            startInternal();
        }

        private final void enqueue(ApkRequest apkRequest, ApkInstallStatusCallback apkInstallStatusCallback) {
            String identify = apkRequest.getAppId();
            synchronized (this) {
                ArrayList<ApkInstallStatusCallback> arrayList = this.mStatusCallbackMap.get(identify);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mRequest.offer(apkRequest);
                    LinkedHashMap<String, ArrayList<ApkInstallStatusCallback>> linkedHashMap = this.mStatusCallbackMap;
                    Intrinsics.checkNotNullExpressionValue(identify, "identify");
                    linkedHashMap.put(identify, arrayList);
                }
                if (apkInstallStatusCallback != null) {
                    arrayList.add(apkInstallStatusCallback);
                }
            }
        }

        public final void callbackAndPoll(ApkRequest request, int i) {
            ArrayList<ApkInstallStatusCallback> arrayListRemove;
            Intrinsics.checkNotNullParameter(request, "request");
            String appId = request.getAppId();
            synchronized (this) {
                arrayListRemove = this.mStatusCallbackMap.remove(appId);
            }
            if (arrayListRemove != null && (i == 5 || i == 9 || i == 11)) {
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Application applicationContext = MicroApkManager.this.getContext().getApplicationContext();
                String string = MicroApkManager.this.getContext().getApplicationContext().getString(R.string.__res_0x7f115c77);
                Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…minigame_m_added_desktop)");
                toastUtils.showToast(applicationContext, string, 0);
                ShortcutEventReporter.reportResult(MicroApkManager.this.getContext(), "success", "", ShortcutEventReporter.getTriggerType(request.getRequestCaller()), "apk");
            }
            ArrayList<ApkInstallStatusCallback> arrayList = arrayListRemove;
            if (arrayList != null) {
                Iterator<ApkInstallStatusCallback> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onResult(i);
                }
                arrayList.clear();
            }
            startInternal();
        }
    }

    private final MicroApkInstallQueue getMInstallQueue() {
        return (MicroApkInstallQueue) this.mInstallQueue$delegate.getValue();
    }

    public final void release() {
        getMInstallQueue().release();
        this.mApkStatusMap.clear();
    }

    private final String getVersionUrl() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_stark_mini_apk");
        if (jSONObjectLIZIZ != null) {
            String strOptString = jSONObjectLIZIZ.optString("version_url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "settings.optString(\"version_url\")");
            return strOptString;
        }
        return "";
    }

    public final String getLinkUrl() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_stark_mini_apk");
        if (jSONObjectLIZIZ != null) {
            String strOptString = jSONObjectLIZIZ.optString("link_url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "settings.optString(\"link_url\")");
            return strOptString;
        }
        return "";
    }

    public final void onActivityResumed() {
        ApkRequest apkRequest;
        if (this.mRequestedForInstall && (apkRequest = this.mInstallingRequest) != null) {
            Intrinsics.checkNotNull(apkRequest);
            int iCheckApkStatus = checkApkStatus(apkRequest);
            if (iCheckApkStatus == 9) {
                BdpAppContext bdpAppContext = this.context;
                ApkRequest apkRequest2 = this.mInstallingRequest;
                Intrinsics.checkNotNull(apkRequest2);
                ShortcutEventReporter.reportInstallResult(bdpAppContext, "success", ShortcutEventReporter.getTriggerType(apkRequest2.getRequestCaller()));
            } else {
                BdpAppContext bdpAppContext2 = this.context;
                ApkRequest apkRequest3 = this.mInstallingRequest;
                Intrinsics.checkNotNull(apkRequest3);
                ShortcutEventReporter.reportInstallResult(bdpAppContext2, "cancel", ShortcutEventReporter.getTriggerType(apkRequest3.getRequestCaller()));
            }
            MicroApkInstallQueue mInstallQueue = getMInstallQueue();
            ApkRequest apkRequest4 = this.mInstallingRequest;
            Intrinsics.checkNotNull(apkRequest4);
            mInstallQueue.callbackAndPoll(apkRequest4, iCheckApkStatus);
            this.mInstallingRequest = null;
            this.mRequestedForInstall = false;
        }
    }

    public MicroApkManager(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sTAG = "MicroApkManager";
        this.mApkStatusMap = new HashMap<>();
        this.mInstallQueue$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS841S0100000_10(this, 99));
    }

    public final boolean isApkInstalled(ApkRequest apkRequest) {
        Intrinsics.checkNotNullParameter(apkRequest, "apkRequest");
        Activity currentActivity = this.context.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.mic9", "isapkins3", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(currentActivity.getPackageManager(), apkRequest.getPackageName(), 0) == null) {
            return false;
        }
        return true;
    }

    public final int checkApkStatus(ApkRequest apkRequest) {
        int i;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Activity currentActivity = this.context.getCurrentActivity();
        if (currentActivity == null) {
            i = 7;
        } else {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(currentActivity.getPackageManager(), apkRequest.getPackageName(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.mic9", "chapksta", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (Intrinsics.areEqual(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, apkRequest.getVersionName()) && packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode >= apkRequest.getVersionCode()) {
                    i = 9;
                } else {
                    i = 11;
                }
            } else {
                i = 10;
            }
        }
        HashMap<String, ApkRequest> map = this.mApkStatusMap;
        String appId = apkRequest.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "apkRequest.appId");
        map.put(appId, apkRequest);
        return i;
    }

    public final void checkInstallPermission(AbsPermitListener absPermitListener) {
        IPrivacyPermission permissionDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate();
        Intrinsics.checkNotNullExpressionValue(permissionDelegate, "getInst().getService(IMg….java).permissionDelegate");
        if (permissionDelegate.hasPermission(this.context.getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
            absPermitListener.onGranted();
            return;
        }
        AuthorizeManager authorizeManager = ((AuthorizationService) this.context.getService(AuthorizationService.class)).getAuthorizeManager();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
        authorizeManager.requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sto.micro.apk"), linkedHashSet, absPermitListener);
    }

    public final void install(ApkRequest request, ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        getMInstallQueue().start(request, apkInstallStatusCallback);
    }

    public final void getApkAndRequestInfo(final ApkRequest request, final ApkInstallStatusCallback apkInstallStatusCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        ApkRequest apkRequest = this.mApkStatusMap.get(request.getAppId());
        if (apkRequest != null) {
            request.copy(apkRequest);
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(checkApkStatus(request));
                return;
            }
            return;
        }
        final String getVersionUrlString = request.toGetVersionUrlString(getVersionUrl());
        if (TextUtils.isEmpty(getVersionUrlString)) {
            if (apkInstallStatusCallback != null) {
                apkInstallStatusCallback.onResult(7);
                return;
            }
            return;
        }
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager.getApkAndRequestInfo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(MicroApkManager.this.getContext().getApplicationContext());
                    BdpAppContext context = MicroApkManager.this.getContext();
                    String versionUrl = getVersionUrlString;
                    Intrinsics.checkNotNullExpressionValue(versionUrl, "versionUrl");
                    BdpFromSource bdpFromSource = BdpFromSource.merge;
                    BdpNetResponse bdpNetResponse = bdpNetworkManagerWith.get(context, versionUrl, bdpFromSource);
                    if (!bdpNetResponse.isSuccessful()) {
                        ApkInstallStatusCallback apkInstallStatusCallback2 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback2 != null) {
                            apkInstallStatusCallback2.onResult(12);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(bdpNetResponse.stringBody());
                    if (TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObject, "version"))) {
                        ApkInstallStatusCallback apkInstallStatusCallback3 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback3 != null) {
                            apkInstallStatusCallback3.onResult(12);
                            return;
                        }
                        return;
                    }
                    request.setVersionName(JSONObjectProtectorUtils.getString(jSONObject, "version"));
                    String linkUrl = request.toGetLinkUrlString(MicroApkManager.this.getLinkUrl());
                    BdpAppContext context2 = MicroApkManager.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(linkUrl, "linkUrl");
                    BdpNetResponse bdpNetResponse2 = bdpNetworkManagerWith.get(context2, linkUrl, bdpFromSource);
                    if (!bdpNetResponse2.isSuccessful()) {
                        ApkInstallStatusCallback apkInstallStatusCallback4 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback4 != null) {
                            apkInstallStatusCallback4.onResult(12);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(bdpNetResponse2.stringBody());
                    if (TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObject2, "download_link"))) {
                        ApkInstallStatusCallback apkInstallStatusCallback5 = apkInstallStatusCallback;
                        if (apkInstallStatusCallback5 != null) {
                            apkInstallStatusCallback5.onResult(12);
                            return;
                        }
                        return;
                    }
                    request.setDownloadUrl(JSONObjectProtectorUtils.getString(jSONObject2, "download_link"));
                    ApkInstallStatusCallback apkInstallStatusCallback6 = apkInstallStatusCallback;
                    if (apkInstallStatusCallback6 != null) {
                        apkInstallStatusCallback6.onResult(MicroApkManager.this.checkApkStatus(request));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.MicroApkManager$getApkAndRequestInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e(MicroApkManager.this.sTAG, e);
                    ApkInstallStatusCallback apkInstallStatusCallback7 = apkInstallStatusCallback;
                    if (apkInstallStatusCallback7 != null) {
                        apkInstallStatusCallback7.onResult(12);
                    }
                }
            }
        });
    }

    public final boolean installEntranceApk(final ApkRequest apkRequest, final InstallQueueListener installQueueListener) throws JSONException {
        if (DebugUtil.isLocalTest()) {
            ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "下载微端...", 0);
        }
        String downloadUrl = apkRequest.getDownloadUrl();
        if (downloadUrl == null) {
            if (installQueueListener != null) {
                installQueueListener.onResult(apkRequest, 7);
            }
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", downloadUrl);
        jSONObject.put("app_name", this.context.getAppInfo().getAppName());
        jSONObject.put("pkg_name", apkRequest.getPackageName());
        jSONObject.put("download_url", downloadUrl);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("product_type", "shortcut_apk");
        jSONObject2.put("key.privacy.token", "in.micro.apk");
        jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        jSONObject.put("requestCaller", apkRequest.getRequestCaller());
        ((DownloadService) this.context.getService(DownloadService.class)).createDownloadTask(DownloadModel.fromJson(jSONObject), new DownloadCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager.installEntranceApk.1
            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onSuccess(JSONObject jSONObject3) {
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onFailure(int i, String str) {
                ShortcutEventReporter.reportDownloadResult(MicroApkManager.this.getContext(), "fail", ShortcutEventReporter.getTriggerType(apkRequest.getRequestCaller()));
                InstallQueueListener installQueueListener2 = installQueueListener;
                if (installQueueListener2 != null) {
                    installQueueListener2.onResult(apkRequest, 2);
                }
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onDownloadTaskStateChanged(String str, JSONObject jSONObject3) {
                if (str == null) {
                    return;
                }
                switch (str.hashCode()) {
                    case -1367724422:
                        if (str.equals("cancel")) {
                            ShortcutEventReporter.reportDownloadResult(MicroApkManager.this.getContext(), "cancel", ShortcutEventReporter.getTriggerType(apkRequest.getRequestCaller()));
                            InstallQueueListener installQueueListener2 = installQueueListener;
                            if (installQueueListener2 != null) {
                                installQueueListener2.onResult(apkRequest, 3);
                                break;
                            }
                        }
                        break;
                    case -1274442605:
                        if (str.equals("finish")) {
                            MicroApkManager microApkManager = MicroApkManager.this;
                            microApkManager.mRequestedForInstall = true;
                            ShortcutEventReporter.reportDownloadResult(microApkManager.getContext(), "success", ShortcutEventReporter.getTriggerType(apkRequest.getRequestCaller()));
                            break;
                        }
                        break;
                    case 3135262:
                        if (str.equals("fail")) {
                            ShortcutEventReporter.reportDownloadResult(MicroApkManager.this.getContext(), "fail", ShortcutEventReporter.getTriggerType(apkRequest.getRequestCaller()));
                            InstallQueueListener installQueueListener3 = installQueueListener;
                            if (installQueueListener3 != null) {
                                installQueueListener3.onResult(apkRequest, 2);
                                break;
                            }
                        }
                        break;
                    case 109757538:
                        if (str.equals("start")) {
                            ToastUtils toastUtils = ToastUtils.INSTANCE;
                            Application applicationContext = MicroApkManager.this.getContext().getApplicationContext();
                            String string = MicroApkManager.this.getContext().getApplicationContext().getString(R.string.__res_0x7f115cad);
                            Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…micro_apk_start_download)");
                            toastUtils.showToast(applicationContext, string, 1);
                            break;
                        }
                        break;
                }
            }
        });
        return true;
    }
}
