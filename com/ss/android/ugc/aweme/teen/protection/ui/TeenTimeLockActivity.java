package com.ss.android.ugc.aweme.teen.protection.ui;

import O.O;
import X.ActivityC1298470jmk;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1314810kD6;
import X.C1314860kDB;
import X.RunnableC1314830kD8;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class TeenTimeLockActivity extends ActivityC1298470jmk {
    public int a;
    public RunnableC1314830kD8 b;
    public boolean c;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    public final boolean Y3() {
        return ArraysKt___ArraysKt.contains(C1314810kD6.LIZ, Integer.valueOf(this.a));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewFindFocus;
        InputMethodManager inputMethodManager;
        super.finish();
        try {
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) != null) {
                Object systemService = getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    inputMethodManager.hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
                }
                viewFindFocus.clearFocus();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.ui.tee19", "fin1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenTimeLockActivity", O.C("try hide soft keyboard error: $", e.getMessage()));
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String str;
        ALog.i("TeenTimeLock", "TeenTimeLockActivity onDestroy");
        if (Y3()) {
            str = "time_lock";
        } else {
            str = "curfew";
        }
        if (ActivityStack.isAppBackGround() && ComplianceServiceProvider.teenModeService().isTeenModeON() && TeenTimeManager.LJIILIIL()) {
            C1314860kDB.LIZIZ(str, "recycle");
        } else if (C1314860kDB.LIZ && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C1314860kDB.LIZIZ(str, "appeal");
        }
        super.onDestroy();
        RunnableC1314830kD8 runnableC1314830kD8 = this.b;
        if (runnableC1314830kD8 != null) {
            ThreadUtils.LIZ(runnableC1314830kD8);
        }
        this.b = null;
        TeenTimeLockTimer.a.LIZJ(5);
        C1314860kDB.LJFF();
        TeenTimeManager.LJFF = 0;
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenTimeLockActivity onStop isFinishing=");
        sb.append(isFinishing());
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        if (isFinishing()) {
            RunnableC1314830kD8 runnableC1314830kD8 = this.b;
            if (runnableC1314830kD8 != null) {
                ThreadUtils.LIZ(runnableC1314830kD8);
            }
            this.b = null;
            TeenTimeManager.LJFF = 0;
            C1314860kDB.LJFF();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pro1.ui.tee19", "com_ss_android_ugc_aweme_teen_protection_ui_TeenTimeLockActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pro1.ui.tee19", "com_ss_android_ugc_aweme_teen_protection_ui_TeenTimeLockActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0162  */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0kD9] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0kD8, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity.init():void");
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = TeenTimeLockActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36cd);
        this.a = getIntent().getIntExtra("lock_page_type", 0);
        init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws JSONException {
        super.onNewIntent(intent);
        int intExtra = 0;
        if (intent != null) {
            intExtra = intent.getIntExtra("lock_page_type", 0);
        }
        this.a = intExtra;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenTimeLockActivity onNewIntent=");
        sb.append(this.a);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        String str;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.ui.tee19", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_protection_ui_TeenTimeLockActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (C1295300jhd.LIZ() && isActive()) {
            if (newConfig.orientation == 2) {
                str = "pad_enter_landscape_mode";
            } else {
                str = "pad_quit_landscape_mode";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Y3()) {
                linkedHashMap.put("enter_from", "time_lock");
            } else {
                linkedHashMap.put("enter_from", "unlock_night");
            }
            C1298460jmj.LIZ.onEvent(str, linkedHashMap);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenTimeLockActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
