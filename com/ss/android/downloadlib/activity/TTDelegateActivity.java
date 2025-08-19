package com.ss.android.downloadlib.activity;

import X.C0KY8;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdPermissionProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.ReverseWifiHelper;
import com.ss.android.downloadlib.addownload.compliance.AdLpAppInfoDialog;
import com.ss.android.downloadlib.addownload.dialog.OrderWifiChooseDialog;
import com.ss.android.downloadlib.addownload.dialog.SelectOperationDialog;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.guide.install.IAppInstallCallback;
import com.ss.android.downloadlib.utils.PermissionUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.xiaomi.clientreport.data.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class TTDelegateActivity extends Activity implements ActivityCompat.OnRequestPermissionsResultCallback {
    public static final String TAG = "TTDelegateActivity";
    public static IAppInstallCallback sAppInstallCallback;
    public Intent mCurrentIntent;
    public NativeDownloadModel mNativeDownloadModel;
    public boolean mShowPauseOptimiseDialog;

    public static void com_ss_android_downloadlib_activity_TTDelegateActivity_531745274_android_app_Activity_onRequestPermissionsResult_super(Activity activity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, activity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, activity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(531745274);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "android/app/Activity", "onRequestPermissionsResult", activity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private void initWindowSetting() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public void com_ss_android_downloadlib_activity_TTDelegateActivity__onStop$___twin___() {
        NativeDownloadModel nativeDownloadModel;
        DownloadInfo downloadInfo;
        super.onStop();
        if (this.mShowPauseOptimiseDialog && (nativeDownloadModel = this.mNativeDownloadModel) != null) {
            if (nativeDownloadModel.isEnableDownloadHandlerTaskKey() && !TextUtils.isEmpty(this.mNativeDownloadModel.getDownloadHandlerTaskKey())) {
                downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(this.mNativeDownloadModel.getDownloadHandlerTaskKey(), null, true);
            } else {
                downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(this.mNativeDownloadModel.getDownloadUrl());
            }
            if (downloadInfo != null && downloadInfo.getCurBytes() >= downloadInfo.getTotalBytes() && !isFinishing()) {
                finish();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleIntent() throws org.json.JSONException {
        /*
            r15 = this;
            r7 = r15
            android.content.Intent r1 = r7.mCurrentIntent
            if (r1 == 0) goto L2f
            java.lang.String r0 = "type"
            r3 = 0
            int r6 = r1.getIntExtra(r0, r3)
            r0 = 1
            if (r6 == r0) goto La7
            r0 = 4
            java.lang.String r4 = "model_id"
            r1 = 0
            if (r6 == r0) goto L9d
            r0 = 5
            if (r6 == r0) goto L91
            r0 = 13
            if (r6 == r0) goto L85
            r0 = 14
            java.lang.String r5 = "app_info_id"
            if (r6 == r0) goto L5b
            switch(r6) {
                case 7: goto L42;
                case 8: goto L42;
                case 9: goto L46;
                case 10: goto L51;
                default: goto L26;
            }
        L26:
            switch(r6) {
                case 19: goto L30;
                case 20: goto L42;
                case 21: goto L42;
                default: goto L29;
            }
        L29:
            com.ss.android.socialbase.appdownloader.AppDownloadUtils.safeFinish(r7)
        L2c:
            r0 = 0
            r7.mCurrentIntent = r0
        L2f:
            return
        L30:
            android.content.Intent r0 = r7.mCurrentIntent
            long r2 = r0.getLongExtra(r4, r1)
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "delete_button_text"
            java.lang.String r0 = r1.getStringExtra(r0)
            r7.showReverseWifiDialogInner(r2, r0)
            goto L2c
        L42:
            r7.showSelectOperationDialog()
            goto L2c
        L46:
            com.ss.android.downloadlib.guide.install.IAppInstallCallback r0 = com.ss.android.downloadlib.activity.TTDelegateActivity.sAppInstallCallback
            if (r0 == 0) goto L4d
            r0.onInstallApp()
        L4d:
            com.ss.android.socialbase.appdownloader.AppDownloadUtils.safeFinish(r7)
            goto L2c
        L51:
            android.content.Intent r0 = r7.mCurrentIntent
            long r0 = r0.getLongExtra(r5, r1)
            r7.innerShowAppInfoDialog(r0)
            goto L2c
        L5b:
            android.content.Intent r4 = r7.mCurrentIntent
            java.lang.String r0 = "app_pkg_info"
            java.lang.String r8 = r4.getStringExtra(r0)
            android.content.Intent r4 = r7.mCurrentIntent
            java.lang.String r0 = "feed_compliance_cid"
            long r9 = r4.getLongExtra(r0, r1)
            android.content.Intent r0 = r7.mCurrentIntent
            long r11 = r0.getLongExtra(r5, r1)
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "app_download_status"
            int r13 = r1.getIntExtra(r0, r3)
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "app_show_compliance_dialog_scene"
            int r14 = r1.getIntExtra(r0, r3)
            r7.innerShowAppInfoDialog(r8, r9, r11, r13, r14)
            goto L2c
        L85:
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "order_id"
            java.lang.String r0 = r1.getStringExtra(r0)
            r7.innerShowOrderWifiChooseDialog(r0)
            goto L2c
        L91:
            android.content.Intent r0 = r7.mCurrentIntent
            long r1 = r0.getLongExtra(r4, r1)
            java.lang.String r0 = ""
            r7.showReverseWifiDialogInner(r1, r0)
            goto L2c
        L9d:
            android.content.Intent r0 = r7.mCurrentIntent
            long r0 = r0.getLongExtra(r4, r1)
            r7.showOpenAppDialogInner(r0)
            goto L2c
        La7:
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "permission_id_key"
            java.lang.String r2 = r1.getStringExtra(r0)
            android.content.Intent r1 = r7.mCurrentIntent
            java.lang.String r0 = "permission_content_key"
            java.lang.String[] r0 = r1.getStringArrayExtra(r0)
            r7.requestPermissionInner(r2, r0)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.activity.TTDelegateActivity.handleIntent():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showSelectOperationDialog() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.activity.TTDelegateActivity.showSelectOperationDialog():void");
    }

    private void innerShowAppInfoDialog(long j) {
        AdLpAppInfoDialog.showDialog(this, j);
    }

    private void innerShowOrderWifiChooseDialog(String str) {
        OrderWifiChooseDialog.showDialog(this, str);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) throws JSONException {
        super.onNewIntent(intent);
        setIntent(intent);
        this.mCurrentIntent = intent;
        GlobalInfo.makeSureContext(this);
        handleIntent();
    }

    public static void com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(TTDelegateActivity tTDelegateActivity) {
        tTDelegateActivity.com_ss_android_downloadlib_activity_TTDelegateActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(tTDelegateActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.act.TTDelegateActivity", "com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        INVOKESPECIAL_com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        initWindowSetting();
        this.mCurrentIntent = getIntent();
        GlobalInfo.makeSureContext(this);
        handleIntent();
    }

    public static void showAppInfoDialog(long j) {
        Intent intent = new Intent(GlobalInfo.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("type", 10);
        intent.putExtra("app_info_id", j);
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), intent);
        }
    }

    public static void showOpenAppDialog(NativeDownloadModel nativeDownloadModel) {
        Intent activityIntent = getActivityIntent(null, nativeDownloadModel);
        activityIntent.setFlags(335544320);
        activityIntent.putExtra("type", 4);
        activityIntent.putExtra("model_id", nativeDownloadModel.getId());
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), activityIntent);
        }
    }

    public static void showWifiChooseDialog(String str) {
        Intent intent = new Intent(GlobalInfo.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("type", 13);
        intent.putExtra("order_id", str);
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), intent);
        }
    }

    private void showOpenAppDialogInner(long j) throws JSONException {
        String appName;
        final NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("showOpenAppDialogInner nativeModel null");
            AppDownloadUtils.safeFinish(this);
            return;
        }
        IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        if (iAdHostUIProvider != null) {
            DownloadAlertDialogInfo.Builder builder = new DownloadAlertDialogInfo.Builder(this);
            builder.setTitle("已安装完成");
            Object[] objArr = new Object[1];
            if (TextUtils.isEmpty(nativeDownloadModel.getAppName())) {
                appName = "刚刚下载的应用";
            } else {
                appName = nativeDownloadModel.getAppName();
            }
            objArr[0] = appName;
            builder.setMessage(String.format("%1$s已安装完成，是否立即打开？", objArr));
            builder.setPositiveBtnText("打开");
            builder.setNegativeBtnText("取消");
            builder.setCancelableOnTouchOutside(false);
            builder.setIcon(ToolUtils.getAppIcon(this, nativeDownloadModel.getPackageName()));
            builder.setDialogStatusChangedListener(new DownloadAlertDialogInfo.OnDialogStatusChangedListener() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.2
                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onCancel(DialogInterface dialogInterface) {
                    AppDownloadUtils.safeFinish(TTDelegateActivity.this);
                }

                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onNegativeBtnClick(DialogInterface dialogInterface) throws JSONException {
                    AdEventHandler.getInstance().sendEvent("market_openapp_cancel", nativeDownloadModel);
                    dialogInterface.dismiss();
                    AppDownloadUtils.safeFinish(TTDelegateActivity.this);
                }

                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onPositiveBtnClick(DialogInterface dialogInterface) {
                    TTDownloaderLogger.INSTANCE.innerLogD(TTDelegateActivity.TAG, "onPositiveBtnClick", "商店提示调起弹窗命中调起融合实验");
                    AdInstalledAppOpenSubManager adInstalledAppOpenSubManager = AdInstalledAppOpenSubManager.getInstance();
                    NativeDownloadModel nativeDownloadModel2 = nativeDownloadModel;
                    adInstalledAppOpenSubManager.tryAppLink(nativeDownloadModel2, 3, nativeDownloadModel2.getPackageName(), TTDelegateActivity.this);
                    dialogInterface.dismiss();
                    AppDownloadUtils.safeFinish(TTDelegateActivity.this);
                }
            });
            builder.setScene(2);
            if (iAdHostUIProvider.showDialog(builder.build()) == null) {
                TTDownloaderLogger.INSTANCE.innerLogE(TAG, "showOpenAppDialogInner", "未获取到dialog实例,不符合预期");
                return;
            } else {
                AdEventHandler.getInstance().sendEvent("market_openapp_window_show", nativeDownloadModel);
                return;
            }
        }
        TTDownloaderLogger.INSTANCE.innerLogE(TAG, "showOpenAppDialogInner", "未获取到UI相关能力, 无法展示弹窗");
    }

    public static Intent getActivityIntent(Context context, NativeDownloadModel nativeDownloadModel) {
        if (context == null) {
            return new Intent(GlobalInfo.getContext(), (Class<?>) TTDelegateActivity.class);
        }
        return new Intent(context, (Class<?>) TTDelegateActivity.class);
    }

    public static void INVOKESPECIAL_com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.act.TTDelegateActivity", "INVOKESPECIAL_com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void installApk(NativeDownloadModel nativeDownloadModel, IAppInstallCallback iAppInstallCallback) {
        Intent activityIntent = getActivityIntent(null, nativeDownloadModel);
        activityIntent.addFlags(268435456);
        activityIntent.putExtra("type", 9);
        sAppInstallCallback = iAppInstallCallback;
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), activityIntent);
        }
    }

    public static void openApp(String str, NativeDownloadModel nativeDownloadModel) {
        Intent activityIntent = getActivityIntent(null, nativeDownloadModel);
        activityIntent.setFlags(335544320);
        activityIntent.putExtra("type", 2);
        activityIntent.putExtra("model_id", nativeDownloadModel.getId());
        activityIntent.putExtra("open_url", str);
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), activityIntent);
        }
    }

    public static void requestPermission(String str, String[] strArr) {
        Intent intent = new Intent(GlobalInfo.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), intent);
        }
    }

    private void requestPermissionInner(final String str, String[] strArr) {
        IAdPermissionProvider iAdPermissionProvider = (IAdPermissionProvider) DownloadAdRuntimeProvider.getInnerService(IAdPermissionProvider.class);
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0 && iAdPermissionProvider != null) {
            C0KY8 c0ky8 = new C0KY8() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1
                public WeakReference<Activity> activityReference;

                {
                    this.activityReference = new WeakReference<>(TTDelegateActivity.this);
                }

                @Override // X.C0KY8
                public void onResult(boolean z, List<String> list, List<String> list2) {
                    if (z) {
                        TTDownloaderLogger.INSTANCE.innerLogD(TTDelegateActivity.TAG, "requestPermissionInner", "申请的权限全部通过");
                        PermissionUtils.handleYes(str);
                    } else {
                        for (String str2 : list2) {
                            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                            String str3 = TTDelegateActivity.TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("权限申请被拒绝");
                            tTDownloaderLogger.innerLogD(str3, "requestPermissionInner", StringBuilderCache.release(sb));
                            PermissionUtils.handleNo(str, str2);
                        }
                    }
                    AppDownloadUtils.safeFinish(this.activityReference.get());
                }
            };
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            try {
                iAdPermissionProvider.requestPermission(this, arrayList, c0ky8);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.act.TTDelegateActivity", "repeinn", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "requestPermission");
                c0ky8.onResult(true, arrayList, null);
                return;
            }
        }
        AppDownloadUtils.safeFinish(this);
    }

    private void showReverseWifiDialogInner(long j, String str) throws JSONException {
        if (ReverseWifiHelper.getReverseWifiListener() == null) {
            return;
        }
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getClickDownloadTime()));
                jSONObject.putOpt("click_download_size", Long.valueOf(nativeDownloadModel.getClickDownloadSize()));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (downloadInfo.getCurBytes() / Config.DEFAULT_MAX_FILE_LENGTH)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (downloadInfo.getTotalBytes() / Config.DEFAULT_MAX_FILE_LENGTH)));
                    jSONObject.putOpt("pause_optimise_action", "show_dialog");
                    jSONObject.putOpt("pause_optimise_type", "reserve_wifi");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.act.TTDelegateActivity", "showReverseWifiDialogInner", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!TextUtils.isEmpty(str)) {
                AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_dialog_show", jSONObject, nativeDownloadModel);
                AdEventHandler.getInstance().sendUserEvent("bdal_cancel_pause_retain_optimise", jSONObject, nativeDownloadModel);
            } else {
                AdEventHandler.getInstance().sendEvent("pause_reserve_wifi_dialog_show", jSONObject, nativeDownloadModel);
            }
        }
        SelectOperationDialog.Builder builder = new SelectOperationDialog.Builder(this);
        builder.setCancelableOnTouchOutside(false);
        builder.setSelectOperationListener(ReverseWifiHelper.getReverseWifiListener());
        if (!TextUtils.isEmpty(str)) {
            builder.setDeleteBtnText(str);
            builder.setDeleteBtnListener(ReverseWifiHelper.getDeleteBtnListener());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.build());
        this.mShowPauseOptimiseDialog = true;
        this.mNativeDownloadModel = nativeDownloadModel;
    }

    public static void showReverseWifiDialog(NativeDownloadModel nativeDownloadModel, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 5, "", "", "", "", z, context);
    }

    public void com_ss_android_downloadlib_activity_TTDelegateActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        com_ss_android_downloadlib_activity_TTDelegateActivity_531745274_android_app_Activity_onRequestPermissionsResult_super(this, i, strArr, iArr);
        IAdPermissionProvider iAdPermissionProvider = (IAdPermissionProvider) DownloadAdRuntimeProvider.getInnerService(IAdPermissionProvider.class);
        if (iAdPermissionProvider != null) {
            iAdPermissionProvider.onRequestPermissionsResult(this, i, new ArrayList(Arrays.asList(strArr)), iArr);
        }
    }

    public static void com_ss_android_downloadlib_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(TTDelegateActivity tTDelegateActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        tTDelegateActivity.com_ss_android_downloadlib_activity_TTDelegateActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void shownReverseWifiDialogWithCancel(NativeDownloadModel nativeDownloadModel, String str, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 19, "", "", "", str, z, context);
    }

    private void innerShowAppInfoDialog(String str, long j, long j2, int i, int i2) {
        AdLpAppInfoDialog.showDialog(this, str, j, j2, i, i2);
    }

    public static void showAppInfoDialog(JSONObject jSONObject, long j, long j2, int i, int i2) {
        Intent intent = new Intent(GlobalInfo.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("type", 14);
        intent.putExtra("app_pkg_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        intent.putExtra("feed_compliance_cid", j);
        intent.putExtra("app_info_id", j2);
        intent.putExtra("app_download_status", i);
        intent.putExtra("app_show_compliance_dialog_scene", i2);
        if (GlobalInfo.getContext() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), intent);
        }
    }

    public static void showApkSizeRetainDialog(NativeDownloadModel nativeDownloadModel, String str, String str2, String str3, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 8, str, str2, str3, "", z, context);
    }

    public static void showDownloadPercentRetainDialog(NativeDownloadModel nativeDownloadModel, String str, String str2, String str3, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 7, str, str2, str3, "", z, context);
    }

    public static void showApkSizeRetainDialogWithCancel(NativeDownloadModel nativeDownloadModel, String str, String str2, String str3, String str4, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 21, str, str2, str3, str4, z, context);
    }

    public static void showDownloadPercentRetainDialogWithCancel(NativeDownloadModel nativeDownloadModel, String str, String str2, String str3, String str4, boolean z, Context context) {
        showSelectOperationDialog(nativeDownloadModel, 20, str, str2, str3, str4, z, context);
    }

    public static void showSelectOperationDialog(NativeDownloadModel nativeDownloadModel, int i, String str, String str2, String str3, String str4, boolean z, Context context) {
        Intent activityIntent = getActivityIntent(context, nativeDownloadModel);
        activityIntent.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            activityIntent.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            activityIntent.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            activityIntent.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            activityIntent.putExtra("message_text", str);
        }
        activityIntent.putExtra("model_id", nativeDownloadModel.getId());
        if ((context instanceof Activity) && z) {
            activityIntent.setFlags(536870912);
        } else {
            activityIntent.setFlags(335544320);
        }
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, activityIntent);
        } else {
            if (GlobalInfo.getContext() == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(GlobalInfo.getContext(), activityIntent);
        }
    }
}
