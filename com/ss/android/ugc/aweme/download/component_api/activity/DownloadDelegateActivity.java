package com.ss.android.ugc.aweme.download.component_api.activity;

import X.C0HUQ;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes3.dex */
public class DownloadDelegateActivity extends Activity {
    public static final /* synthetic */ int b = 0;
    public Intent a;

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.com45.act.dow64", "com_ss_android_ugc_aweme_download_component_api_activity_DownloadDelegateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.do.com45.act.dow64", "com_ss_android_ugc_aweme_download_component_api_activity_DownloadDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.do.com45.act.dow64", "INVOKESPECIAL_com_ss_android_ugc_aweme_download_component_api_activity_DownloadDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
        Intent intent = getIntent();
        this.a = intent;
        if (intent != null) {
            if (intent.getIntExtra("type", 0) != 1) {
                if (!isFinishing()) {
                    finish();
                }
            } else {
                String stringExtra = this.a.getStringExtra("permission_id_key");
                String[] stringArrayExtra = this.a.getStringArrayExtra("permission_content_key");
                if (stringArrayExtra != null && stringArrayExtra.length > 0) {
                    final C0HUQ c0huq = new C0HUQ(this, stringExtra);
                    if (Build.VERSION.SDK_INT >= 33) {
                        c0huq.LIZ();
                    } else {
                        try {
                            Permissions.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new Permissions.Callback() { // from class: X.0HUP
                                @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
                                public final void onRequestPermissionResult(String[] strArr, int[] iArr) {
                                    C0HUR c0hurRemove;
                                    if (iArr.length > 0 && iArr[0] == 0) {
                                        ((C0HUQ) c0huq).LIZ();
                                        return;
                                    }
                                    C0HUQ c0huq2 = (C0HUQ) c0huq;
                                    String str = c0huq2.LIZIZ;
                                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str) && (c0hurRemove = C0HUO.LIZ.remove(str)) != null) {
                                        c0hurRemove.onDenied();
                                    }
                                    Activity activity = c0huq2.LIZ.get();
                                    if (activity == null || activity.isFinishing()) {
                                        return;
                                    }
                                    activity.finish();
                                }
                            });
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.do.com45.act.dow64", "repeinn", "java/lang/Exception", ProfileManager.VERSION);
                            c0huq.LIZ();
                        }
                    }
                } else if (!isFinishing()) {
                    finish();
                }
            }
            this.a = null;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
