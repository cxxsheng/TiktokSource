package com.bytedance.ug.sdk.luckycat.impl.view;

import X.C0HTS;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.reflect.Field;
import java.net.URISyntaxException;

/* loaded from: classes3.dex */
public class JumpKllkActivity extends Activity {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Intent f;

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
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
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.v.JumpKllkActivity", "com_bytedance_ug_sdk_luckycat_impl_view_JumpKllkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.v.JumpKllkActivity", "com_bytedance_ug_sdk_luckycat_impl_view_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onNewIntent(intent);
        setIntent(intent);
        LIZ(intent);
    }

    public final void LIZ(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (getIntent() == null) {
            return;
        }
        this.a = intent.getStringExtra("p");
        this.b = intent.getStringExtra("i");
        this.c = intent.getStringExtra("e");
        this.d = intent.getStringExtra("b");
        this.e = intent.getStringExtra("bn");
        String str = this.b;
        if (str != null && !TextUtils.isEmpty(str) && !"null".equalsIgnoreCase(this.b)) {
            try {
                this.f = Intent.getIntent(this.b);
            } catch (URISyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.v.JumpKllkActivity", "hint2", "java/net/URISyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LIZIZ(this.f);
            return;
        }
        LIZIZ(null);
    }

    public final void LIZIZ(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (C0HTS.LIZIZ()) {
            try {
                String str = this.d;
                String str2 = this.e;
                Field declaredField = ContextWrapper.class.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                Field declaredField2 = obj.getClass().getDeclaredField(str2);
                declaredField2.setAccessible(true);
                declaredField2.set(obj, this.c);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.v.JumpKllkActivity", "modifyPackageName", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
        if (intent == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("p is ");
            sb.append(this.a);
            StringBuilderCache.release(sb);
            intent = new Intent("android.intent.action.VIEW", Uri.parse(this.a));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        try {
            if (!isFinishing()) {
                finish();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.ut.AutoDownloadUtil", "safeFinish", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.v.JumpKllkActivity", "INVOKESPECIAL_com_bytedance_ug_sdk_luckycat_impl_view_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
        LIZ(getIntent());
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
