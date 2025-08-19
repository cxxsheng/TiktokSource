package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class JumpUnknownSourceActivity extends Activity {
    public JSONObject mConfig;
    public Intent mCurrentIntent;
    public IDownloadAlertDialog mDialog;
    public int mId;
    public Intent mOriginIntent;

    public void com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private void initWindowSetting() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Intent intent = getIntent();
        this.mCurrentIntent = intent;
        if (intent != null) {
            this.mOriginIntent = (Intent) intent.getParcelableExtra("intent");
            this.mId = intent.getIntExtra("id", -1);
            try {
                this.mConfig = new JSONObject(intent.getStringExtra("config"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.v.JumpUnknownSourceActivity", "ores3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (this.mConfig == null) {
            AppDownloadUtils.safeFinish(this);
            return;
        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0082, TryCatch #0 {Exception -> 0x0082, blocks: (B:6:0x0008, B:8:0x0012, B:10:0x0016, B:14:0x002a, B:16:0x004a, B:17:0x0054, B:11:0x001f, B:13:0x0025), top: B:22:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showDialog() {
        /*
            r6 = this;
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog r0 = r6.mDialog
            if (r0 != 0) goto L91
            android.content.Intent r0 = r6.mCurrentIntent
            if (r0 == 0) goto L91
            com.ss.android.socialbase.appdownloader.AppDownloader r0 = com.ss.android.socialbase.appdownloader.AppDownloader.getInstance()     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend r1 = r0.getAppDownloadDepend()     // Catch: java.lang.Exception -> L82
            if (r1 == 0) goto L25
            boolean r0 = r1 instanceof com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend     // Catch: java.lang.Exception -> L82
            if (r0 == 0) goto L1f
            com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend r1 = (com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend) r1     // Catch: java.lang.Exception -> L82
            int r0 = r6.mId     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r2 = r1.getThemedAlertDlgBuilder(r0, r6)     // Catch: java.lang.Exception -> L82
            goto L23
        L1f:
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r2 = r1.getThemedAlertDlgBuilder(r6)     // Catch: java.lang.Exception -> L82
        L23:
            if (r2 != 0) goto L2a
        L25:
            com.ss.android.socialbase.appdownloader.impls.DefaultAlertDialogBuilder r2 = new com.ss.android.socialbase.appdownloader.impls.DefaultAlertDialogBuilder     // Catch: java.lang.Exception -> L82
            r2.<init>(r6)     // Catch: java.lang.Exception -> L82
        L2a:
            java.lang.String r0 = "tt_appdownloader_tip"
            int r5 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r6, r0)     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = "tt_appdownloader_label_ok"
            int r4 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r6, r0)     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = "tt_appdownloader_label_cancel"
            int r3 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r6, r0)     // Catch: java.lang.Exception -> L82
            org.json.JSONObject r1 = r6.mConfig     // Catch: java.lang.Exception -> L82
            java.lang.String r0 = "jump_unknown_source_tips"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L82
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L82
            if (r0 == 0) goto L54
            java.lang.String r0 = "tt_appdownloader_jump_unknown_source_tips"
            int r0 = com.ss.android.socialbase.appdownloader.ResourceUtils.getStringId(r6, r0)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = r6.getString(r0)     // Catch: java.lang.Exception -> L82
        L54:
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r0 = r2.setTitle(r5)     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r0.setMessage(r1)     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$3 r0 = new com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$3     // Catch: java.lang.Exception -> L82
            r0.<init>()     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r1.setPositiveButton(r4, r0)     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$2 r0 = new com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$2     // Catch: java.lang.Exception -> L82
            r0.<init>()     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r1.setNegativeButton(r3, r0)     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$1 r0 = new com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity$1     // Catch: java.lang.Exception -> L82
            r0.<init>()     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder r1 = r1.setOnCancelListener(r0)     // Catch: java.lang.Exception -> L82
            r0 = 0
            r1.setCanceledOnTouchOutside(r0)     // Catch: java.lang.Exception -> L82
            com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog r0 = r2.show()     // Catch: java.lang.Exception -> L82
            r6.mDialog = r0     // Catch: java.lang.Exception -> L82
            return
        L82:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.soc26.app16.v.JumpUnknownSourceActivity"
            java.lang.String r0 = "sdi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity.showDialog():void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        initWindowSetting();
        AppDownloadUtils.pushActivity(this);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        AppDownloadUtils.pushActivity(this);
    }

    public static void com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(JumpUnknownSourceActivity jumpUnknownSourceActivity) {
        jumpUnknownSourceActivity.com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(jumpUnknownSourceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.JumpUnknownSourceActivity", "com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.v.JumpUnknownSourceActivity", "INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_JumpUnknownSourceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static Intent getIntent(Context context, Intent intent, JSONObject jSONObject, long j) {
        Intent intent2 = new Intent(context, (Class<?>) JumpUnknownSourceActivity.class);
        intent2.addFlags(268435456);
        intent2.putExtra("intent", intent);
        intent2.putExtra("config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        intent2.putExtra("id", j);
        return intent2;
    }
}
