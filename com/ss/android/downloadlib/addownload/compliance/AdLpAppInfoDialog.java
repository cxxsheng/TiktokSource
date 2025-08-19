package com.ss.android.downloadlib.addownload.compliance;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadComplianceDialogCallback;
import com.ss.android.downloadad.api.download.AppPkgInfo;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.BitmapCache;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.guide.install.ClipImageView;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdLpAppInfoDialog extends Dialog {
    public static final String TAG = "AdLpAppInfoDialog";
    public Activity activity;
    public final ComplianceResult.AuthInfo authInfo;
    public long cid;
    public int downloadStatus;
    public final long infoId;
    public boolean isComplianceDialogFromFeed;
    public ClipImageView ivAppIcon;
    public int showDialogScene;
    public TextView tvAppDesc;
    public TextView tvAppDetail;
    public TextView tvAppDeveloper;
    public TextView tvAppName;
    public TextView tvAppPrivacy;
    public TextView tvAppVersion;
    public TextView tvDownload;
    public TextView tvGiveUp;
    public TextView tvRegInfo;

    public void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AppDownloadUtils.safeFinish(this.activity);
    }

    private void initView() {
        final String downloadUrl;
        final DownloadComplianceDialogCallback downloadComplianceDialogCallback = GlobalInfo.getDownloadComplianceDialogCallback();
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.cid);
        if (nativeDownloadModel != null) {
            downloadUrl = nativeDownloadModel.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        final CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(downloadUrl);
        this.tvAppName = (TextView) findViewById(R.id._1o2_res_0x7f0ab41f);
        this.tvAppVersion = (TextView) findViewById(R.id._1o5_res_0x7f0ab422);
        this.tvAppDeveloper = (TextView) findViewById(R.id._1oz_res_0x7f0ab41c);
        this.tvAppDetail = (TextView) findViewById(R.id._1oy_res_0x7f0ab41b);
        this.tvAppPrivacy = (TextView) findViewById(R.id._1o4_res_0x7f0ab421);
        this.tvAppDesc = (TextView) findViewById(R.id._1ox_res_0x7f0ab41a);
        this.tvGiveUp = (TextView) findViewById(R.id._2ci_res_0x7f0ab86f);
        this.ivAppIcon = (ClipImageView) findViewById(R.id.mkm);
        this.tvDownload = (TextView) findViewById(R.id.pg__res_0x7f0a6736);
        this.tvRegInfo = (TextView) findViewById(R.id._25e_res_0x7f0abcff);
        View viewFindViewById = findViewById(R.id._156_res_0x7f0ab6cd);
        final int dialogDownloadStatus = AdComplianceChecker.INSTANCE.getDialogDownloadStatus(this.downloadStatus);
        if (this.showDialogScene == 2) {
            setButtonText(this.tvDownload, this.tvGiveUp, dialogDownloadStatus);
        } else {
            this.tvDownload.setText(R.string.__res_0x7f111df6);
            this.tvGiveUp.setText(R.string.__res_0x7f111df2);
        }
        this.tvAppName.setText(ToolUtils.getNotEmptyStr(this.authInfo.getAppName(), "--"));
        TextView textView = this.tvAppVersion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("版本号：");
        sb.append(ToolUtils.getNotEmptyStr(this.authInfo.getVersionName(), "--"));
        textView.setText(StringBuilderCache.release(sb));
        TextView textView2 = this.tvAppDeveloper;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开发者：");
        sb2.append(ToolUtils.getNotEmptyStr(this.authInfo.getDeveloperName(), "应用信息正在完善中"));
        textView2.setText(StringBuilderCache.release(sb2));
        this.ivAppIcon.setRoundRadius(ToolUtils.dp2px(GlobalInfo.getContext(), 8.0f));
        this.ivAppIcon.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBEBEB"));
        final String regUrl = this.authInfo.getRegUrl();
        if (TextUtils.isEmpty(regUrl)) {
            this.tvRegInfo.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            this.tvRegInfo.setVisibility(0);
            viewFindViewById.setVisibility(0);
        }
        BitmapCache.getInstance().setCallback(this.infoId, new BitmapCache.Callback() { // from class: X.11cf
            @Override // com.ss.android.downloadlib.addownload.compliance.BitmapCache.Callback
            public final void loadFinish(Bitmap bitmap) {
                this.LIZ.lambda$initView$1(bitmap);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppDetail, new View.OnClickListener() { // from class: X.11cj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(downloadUrl, dialogDownloadStatus, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppPrivacy, new View.OnClickListener() { // from class: X.11ck
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppDesc, new View.OnClickListener() { // from class: X.11cl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$4(view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvRegInfo, new View.OnClickListener() { // from class: X.11cm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$5(regUrl, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvGiveUp, new View.OnClickListener() { // from class: X.11ce
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$6(downloadComplianceDialogCallback, dialogDownloadStatus, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvDownload, new View.OnClickListener() { // from class: X.11cZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                this.a.lambda$initView$7(commonDownloadHandler, downloadComplianceDialogCallback, dialogDownloadStatus, view);
            }
        });
        if (downloadComplianceDialogCallback != null) {
            downloadComplianceDialogCallback.onDialogShow(dialogDownloadStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(DialogInterface dialogInterface) {
        EventSender.sendDialogClickEvent("lp_app_dialog_cancel", this.cid);
    }

    public static void INVOKESPECIAL_com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, false);
        }
        adLpAppInfoDialog.com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__hide$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, true);
        }
        adLpAppInfoDialog.com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__onStart$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, false);
        }
        adLpAppInfoDialog.com_ss_android_downloadlib_addownload_compliance_AdLpAppInfoDialog__onStop$___twin___();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(Bitmap bitmap) {
        ClipImageView clipImageView;
        if (bitmap != null && (clipImageView = this.ivAppIcon) != null) {
            clipImageView.setImageBitmap(bitmap);
        } else {
            EventSender.sendUnityEvent(203, this.cid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        AdLpComplianceManager.getInstance().pushDialogActivity(this.activity);
        if (this.isComplianceDialogFromFeed) {
            AppPrivacyPolicyActivity.start(this.activity, this.authInfo.getPolicyUrl(), this.cid, this.infoId, this.showDialogScene);
        } else {
            AppPrivacyPolicyActivity.start(this.activity, this.infoId);
        }
        EventSender.sendDialogClickEvent("lp_app_dialog_click_privacy", this.cid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(View view) {
        AdLpComplianceManager.getInstance().pushDialogActivity(this.activity);
        if (this.isComplianceDialogFromFeed) {
            AppDescriptionInfoActivity.start(this.activity, this.authInfo.getDescUrl(), this.cid, this.infoId, this.showDialogScene);
        } else {
            AppDescriptionInfoActivity.start(this.activity, this.infoId);
        }
        EventSender.sendDialogClickEvent("lp_app_dialog_click_description", this.cid);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.authInfo == null) {
            dismiss();
            EventSender.sendErrorEvent(110, this.cid);
            return;
        }
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d378c);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.__res_0x7f085f68);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        initView();
        EventSender.sendComplianceShowEvent(this.cid);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.11cd
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.lambda$onCreate$0(dialogInterface);
            }
        });
    }

    public AdLpAppInfoDialog(Activity activity, long j) {
        super(activity);
        this.activity = activity;
        this.infoId = j;
        this.authInfo = ComplianceResultCache.getInstance().getAuthInfo(j);
        this.cid = ComplianceResultCache.getInstance().getCId(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$5(String str, View view) {
        AdLpComplianceManager.getInstance().pushDialogActivity(this.activity);
        if (this.isComplianceDialogFromFeed) {
            AppRegInfoActivity.start(this.activity, str, this.cid, this.infoId);
        } else {
            AppRegInfoActivity.start(this.activity, this.infoId);
        }
        EventSender.sendDialogClickEvent("lp_app_dialog_click_reg_info", this.cid);
    }

    public static void showDialog(Activity activity, long j) {
        if (activity.isFinishing()) {
            EventSender.sendErrorEvent(109, j);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdLpAppInfoDialog(activity, j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AdLpAppInfoDialog", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            EventSender.sendErrorEvent(109, j);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$6(DownloadComplianceDialogCallback downloadComplianceDialogCallback, int i, View view) {
        dismiss();
        EventSender.sendDialogClickEvent("lp_app_dialog_click_giveup", this.cid);
        if (this.showDialogScene == 2 && downloadComplianceDialogCallback != null) {
            downloadComplianceDialogCallback.onCancelBtnClick(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(String str, int i, View view) {
        AdLpComplianceManager.getInstance().pushDialogActivity(this.activity);
        if (this.isComplianceDialogFromFeed) {
            AppDetailInfoActivity.start(this.activity, this.authInfo.getPermissionClassifyUrl(), this.cid, this.infoId, this.showDialogScene, str, i);
        } else {
            AppDetailInfoActivity.start(this.activity, this.infoId);
        }
        EventSender.sendDialogClickEvent("lp_app_dialog_click_detail", this.cid);
    }

    private void setButtonText(TextView textView, TextView textView2, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    TTDownloaderLogger.INSTANCE.innerLogD(TAG, "setButtonText", "未获取到符合预期的下载状态值");
                    return;
                } else {
                    textView.setText(R.string.__res_0x7f111df3);
                    textView2.setText(R.string.__res_0x7f111df8);
                    return;
                }
            }
            textView.setText(R.string.__res_0x7f111df5);
            textView2.setText(R.string.__res_0x7f111df8);
            return;
        }
        textView.setText(R.string.__res_0x7f111df6);
        textView2.setText(R.string.__res_0x7f111df2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$7(CommonDownloadHandler commonDownloadHandler, DownloadComplianceDialogCallback downloadComplianceDialogCallback, int i, View view) throws JSONException {
        EventSender.sendDialogClickEvent("lp_app_dialog_click_download", this.cid);
        if (this.showDialogScene == 2) {
            commonDownloadHandler.handleDownload(3);
            if (downloadComplianceDialogCallback != null) {
                if (i == 2) {
                    i = AdComplianceChecker.INSTANCE.getDialogDownloadStatus(this.downloadStatus);
                }
                downloadComplianceDialogCallback.onDownloadBtnClick(i);
            }
        } else {
            AdLpComplianceManager.getInstance().startDownload(this.cid);
        }
        dismiss();
    }

    public AdLpAppInfoDialog(Activity activity, ComplianceResult.AuthInfo authInfo, long j, long j2, int i, int i2) {
        super(activity);
        activity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.downloadlib.addownload.compliance.AdLpAppInfoDialog.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity2) {
                if (activity2 == AdLpAppInfoDialog.this.activity) {
                    TTDownloaderLogger.INSTANCE.innerLogD(AdLpAppInfoDialog.TAG, "onActivityPaused", "上层activity处于onPause,关闭弹窗");
                    AdLpAppInfoDialog.this.dismiss();
                }
            }
        });
        this.activity = activity;
        this.authInfo = authInfo;
        this.infoId = j2;
        this.cid = j;
        this.isComplianceDialogFromFeed = true;
        this.downloadStatus = i;
        this.showDialogScene = i2;
    }

    public static void showDialog(Activity activity, String str, long j, long j2, int i, int i2) {
        if (activity.isFinishing()) {
            return;
        }
        try {
            AppPkgInfo appPkgInfoObject = AppPkgInfo.getAppPkgInfoObject(new JSONObject(str));
            ComplianceResult.AuthInfo authInfo = new ComplianceResult.AuthInfo();
            authInfo.setAppName(appPkgInfoObject.getAppName());
            authInfo.setDeveloperName(appPkgInfoObject.getDeveloperName());
            authInfo.setVersionName(appPkgInfoObject.getVersionName());
            authInfo.setPolicyUrl(appPkgInfoObject.getPolicyUrl());
            authInfo.setPermissionUrl(appPkgInfoObject.getPermissionUrl());
            authInfo.setDescUrl(appPkgInfoObject.getDescUrl());
            authInfo.setIconUrl(appPkgInfoObject.getIconUrl());
            authInfo.setRegUrl(appPkgInfoObject.getRegUrl());
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdLpAppInfoDialog(activity, authInfo, j, j2, i, i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AdLpAppInfoDialog", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
