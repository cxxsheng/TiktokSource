package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes35.dex */
public class DownloadTaskDeleteActivity extends Activity {
    public Intent mCurrentIntent;
    public IDownloadAlertDialog mDialog;

    public void com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private void initWindowSetting() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        this.mCurrentIntent = getIntent();
        showDialog();
        IDownloadAlertDialog iDownloadAlertDialog = this.mDialog;
        if (iDownloadAlertDialog != null && !iDownloadAlertDialog.isShowing()) {
            this.mDialog.show();
        } else {
            if (this.mDialog != null) {
                return;
            }
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[Catch: Exception -> 0x00d4, TryCatch #0 {Exception -> 0x00d4, blocks: (B:6:0x0008, B:9:0x001e, B:12:0x0029, B:14:0x0046, B:16:0x004a, B:20:0x005c, B:22:0x007e, B:24:0x0084, B:26:0x0090, B:27:0x00ab, B:17:0x0051, B:19:0x0057), top: B:32:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showDialog() throws android.content.res.Resources.NotFoundException {
        /*
            r13 = this;
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog r0 = r13.mDialog
            if (r0 != 0) goto Le3
            android.content.Intent r1 = r13.mCurrentIntent
            if (r1 == 0) goto Le3
            java.lang.String r0 = "extra_click_download_ids"
            r5 = 0
            int r4 = r1.getIntExtra(r0, r5)     // Catch: java.lang.Exception -> Ld4
            android.content.Context r0 = r13.getApplicationContext()     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.downloader.downloader.Downloader r0 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r0)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.downloader.model.DownloadInfo r3 = r0.getDownloadInfo(r4)     // Catch: java.lang.Exception -> Ld4
            if (r3 != 0) goto L1e
            return
        L1e:
            java.lang.String r2 = r3.getTitle()     // Catch: java.lang.Exception -> Ld4
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto L29
            return
        L29:
            java.lang.String r0 = "tt_appdownloader_notification_download_delete"
            int r0 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r1 = r13.getString(r0)     // Catch: java.lang.Exception -> Ld4
            r9 = 1
            java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> Ld4
            r0[r5] = r2     // Catch: java.lang.Exception -> Ld4
            java.lang.String r1 = java.lang.String.format(r1, r0)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.AppDownloader r0 = com.ss.android.socialbase.appdownloader.AppDownloader.getInstance()     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend r2 = r0.getAppDownloadDepend()     // Catch: java.lang.Exception -> Ld4
            if (r2 == 0) goto L57
            boolean r0 = r2 instanceof com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto L51
            com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend r2 = (com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend) r2     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r2 = r2.getThemedAlertDlgBuilder(r4, r13)     // Catch: java.lang.Exception -> Ld4
            goto L55
        L51:
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r2 = r2.getThemedAlertDlgBuilder(r13)     // Catch: java.lang.Exception -> Ld4
        L55:
            if (r2 != 0) goto L5c
        L57:
            com.ss.android.socialbase.appdownloader.impls.DefaultAlertDialogBuilder r2 = new com.ss.android.socialbase.appdownloader.impls.DefaultAlertDialogBuilder     // Catch: java.lang.Exception -> Ld4
            r2.<init>(r13)     // Catch: java.lang.Exception -> Ld4
        L5c:
            java.lang.String r0 = "tt_appdownloader_tip"
            int r10 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "tt_appdownloader_label_ok"
            int r7 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "tt_appdownloader_label_cancel"
            int r6 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            int r0 = r3.getId()     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.downloader.setting.DownloadSetting r8 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtain(r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "cancel_with_net_opt"
            int r0 = r8.optInt(r0, r5)     // Catch: java.lang.Exception -> Ld4
            if (r0 != r9) goto Lab
            boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadUtils.isNoWifiAndInNet()     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto Lab
            long r11 = r3.getCurBytes()     // Catch: java.lang.Exception -> Ld4
            long r8 = r3.getTotalBytes()     // Catch: java.lang.Exception -> Ld4
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 == 0) goto Lab
            r5 = 1
            java.lang.String r0 = "tt_appdownloader_label_reserve_wifi"
            int r7 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "tt_appdownloader_label_cancel_directly"
            int r6 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            android.content.res.Resources r1 = r13.getResources()     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "tt_appdownloader_resume_in_wifi"
            int r0 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r13, r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r1 = r1.getString(r0)     // Catch: java.lang.Exception -> Ld4
        Lab:
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r0 = r2.setTitle(r10)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r0.setMessage(r1)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$3 r0 = new com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$3     // Catch: java.lang.Exception -> Ld4
            r0.<init>()     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r1.setPositiveButton(r7, r0)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$2 r0 = new com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$2     // Catch: java.lang.Exception -> Ld4
            r0.<init>()     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r1.setNegativeButton(r6, r0)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$1 r0 = new com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity$1     // Catch: java.lang.Exception -> Ld4
            r0.<init>()     // Catch: java.lang.Exception -> Ld4
            r1.setOnCancelListener(r0)     // Catch: java.lang.Exception -> Ld4
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog r0 = r2.show()     // Catch: java.lang.Exception -> Ld4
            r13.mDialog = r0     // Catch: java.lang.Exception -> Ld4
            return
        Ld4:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.soc26.app16.v.DownloadTaskDeleteActivity"
            java.lang.String r0 = "sdi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.showDialog():void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        initWindowSetting();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(DownloadTaskDeleteActivity downloadTaskDeleteActivity) {
        downloadTaskDeleteActivity.com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(downloadTaskDeleteActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.DownloadTaskDeleteActivity", "com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.v.DownloadTaskDeleteActivity", "INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadTaskDeleteActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public void cancelDownloadTask(DownloadInfo downloadInfo, int i) {
        IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
        if (appDownloadEventHandler != null) {
            appDownloadEventHandler.handleDownloadCancel(downloadInfo);
        }
        IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadNotificationEventListener(i);
        if (downloadNotificationEventListener != null) {
            downloadNotificationEventListener.onNotificationEvent(10, downloadInfo, "", "");
        }
        if (DownloadComponentManager.getAppContext() != null) {
            Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(i);
        }
    }
}
