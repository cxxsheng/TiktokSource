package com.ss.android.account.share.data.read;

import X.C0HTN;
import X.C0HTP;
import X.C0HTY;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ReadTempActivity extends Activity {
    public final int a = 17;
    public String b = "";
    public String c = "";

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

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
                CatcherTrace.reportThrowable(th, "c.s.a.ac.sha.dat.rea4.ReadTempActivity", "com_ss_android_account_share_data_read_ReadTempActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.ac.sha.dat.rea4.ReadTempActivity", "com_ss_android_account_share_data_read_ReadTempActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isFinishing()) {
            finish();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isFinishing()) {
            finish();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.rea4.ReadTempActivity", "INVOKESPECIAL_com_ss_android_account_share_data_read_ReadTempActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        String stringExtra = getIntent().getStringExtra("READ_PKG");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("EXTRA_KEY");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.c = str;
        if (TextUtils.isEmpty(this.b)) {
            finish();
        }
        try {
            TransmitHandler transmitHandler = C0HTP.LIZ;
            new Intent().setComponent(new ComponentName(this.b, "com.ss.android.account.share.data.write.activity.ShareDataActivity"));
            Intrinsics.throwNpe();
            throw null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ac.sha.dat.rea4.ReadTempActivity", "oc", "java/lang/Exception", ProfileManager.VERSION);
            TransmitHandler transmitHandler2 = C0HTP.LIZ;
            e2.getMessage();
            C0HTY c0hty = new C0HTY();
            c0hty.LIZIZ("share_sdk_read_start_share_activity_failed");
            c0hty.LIZ(e2.getMessage(), "err_msg");
            c0hty.LIZ(Log.getStackTraceString(e2), "err_msg_stack");
            c0hty.LIZJ();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ReadTempActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ReadTempActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == this.a && intent != null) {
            if (i2 == -1) {
                if (1 == intent.getIntExtra("EXTRA_IS_SUCCESS", -1)) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "";
                if (z) {
                    String stringExtra = intent.getStringExtra("EXTRA_VALUE");
                    if (stringExtra != null) {
                        str = stringExtra;
                    }
                    C0HTN c0htn = new C0HTN(this.b, (String) null, true, 12);
                    c0htn.LIZ = this.c;
                    c0htn.LJFF = 3;
                    c0htn.LIZIZ = str;
                    TransmitHandler transmitHandler = C0HTP.LIZ;
                    if (c0htn.LIZLLL) {
                        TextUtils.isEmpty(str);
                    }
                } else {
                    intent.getStringExtra("ERROR_MSG");
                    TransmitHandler transmitHandler2 = C0HTP.LIZ;
                }
            } else {
                TransmitHandler transmitHandler3 = C0HTP.LIZ;
            }
        }
        finish();
        SceneContextTracker.pop(zPush);
    }
}
