package com.ss.android.account.share.data.write.activity;

import X.C0HTY;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C443380HKb;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.account.share.data.write.SecShareDataWriteManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ShareDataActivity extends Activity {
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
                CatcherTrace.reportThrowable(th, "c.s.a.ac.sha.dat.write.act.ShareDataActivity", "com_ss_android_account_share_data_write_activity_ShareDataActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.ac.sha.dat.write.act.ShareDataActivity", "com_ss_android_account_share_data_write_activity_ShareDataActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.write.act.ShareDataActivity", "INVOKESPECIAL_com_ss_android_account_share_data_write_activity_ShareDataActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Intent intent = new Intent();
        try {
            SecShareDataWriteManager secShareDataWriteManager = SecShareDataWriteManager.LJFF;
            String callingPackage = getCallingPackage();
            secShareDataWriteManager.getClass();
            if (!SecShareDataWriteManager.LIZ(callingPackage)) {
                intent.putExtra("EXTRA_IS_SUCCESS", 0);
                setResult(-1, intent);
            } else {
                intent.putExtra("EXTRA_IS_SUCCESS", 1);
                String stringExtra = getIntent().getStringExtra("EXTRA_KEY");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C443380HKb.LIZ(this).LIZ, "account_sec_share_data", 0);
                Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                intent.putExtra("EXTRA_VALUE", sharedPreferences.getString(stringExtra, ""));
                setResult(-1, intent);
            }
            finish();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ac.sha.dat.write.act.ShareDataActivity", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            C0HTY c0hty = new C0HTY();
            c0hty.LIZIZ("share_sdk_activity_read_local_data_failed");
            c0hty.LIZ(e2.getMessage(), "err_msg");
            c0hty.LIZ(Log.getStackTraceString(e2), "err_msg_stack");
            c0hty.LIZJ();
            intent.putExtra("EXTRA_IS_SUCCESS", 0);
            intent.removeExtra("EXTRA_VALUE");
            setResult(-1, intent);
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShareDataActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
