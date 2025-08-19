package com.ss.android.ugc.aweme.teen.profile.editprofile;

import X.ActivityC1298470jmk;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C541200L4h;
import X.C858660XfZ;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenProfileEditActivity extends ActivityC1298470jmk {
    public static final /* synthetic */ int c = 0;
    public C541200L4h a;
    public final int b = R.layout.__res_0x7f0d36ad;

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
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

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.TeenProfileEditActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.TeenProfileEditActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenProfileEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C541200L4h c541200L4h = this.a;
        if (c541200L4h != null) {
            Bundle arguments = c541200L4h.getArguments();
            Intrinsics.checkNotNull(arguments);
            if (arguments.getBoolean("if_need_finish_or_skip", false)) {
                ComplianceServiceProvider.settingsService().LIZJ("TeenagerProfileEditFragment onBackPressed.");
                ComplianceServiceProvider.teenModeService().publicProcessTeenageModeOn(new C858660XfZ(TokenEnum.PAGE_TEENAGER_PROFILE_EDIT_CLICK_SYSTEM_BACK_BUTTON).LIZJ());
            } else {
                if (!c541200L4h.isViewValid()) {
                    return;
                }
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                FragmentActivity activity = c541200L4h.getActivity();
                if (activity == null) {
                    return;
                }
                activity.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String stringExtra;
        String stringExtra2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("enter_method")) != null) {
            str = stringExtra2;
        }
        if (Intrinsics.areEqual(stringExtra, "personal_homepage")) {
            linkedHashMap.put("enter_method", stringExtra);
        } else {
            linkedHashMap.put("enter_method", str);
        }
        C1298460jmj.LIZ.onEvent("teen_edit_profile_page_show", linkedHashMap);
    }

    public final void init() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        C541200L4h c541200L4h = (C541200L4h) supportFragmentManager.findFragmentByTag("fragment_profile_teen_edit");
        this.a = c541200L4h;
        if (c541200L4h == null && (ComplianceServiceProvider.teenModeService().isTeenModeON() || getIntent().getBooleanExtra("is_after_password", false))) {
            C541200L4h c541200L4h2 = new C541200L4h();
            this.a = c541200L4h2;
            Bundle bundle = new Bundle();
            if (getIntent() != null) {
                bundle.putInt("need_focus_id_input", getIntent().getIntExtra("need_focus_id_input", 0));
                bundle.putString("enter_from", getIntent().getStringExtra("enter_from"));
                bundle.putString("enter_method", getIntent().getStringExtra("enter_method"));
                bundle.putBoolean("if_need_finish_or_skip", getIntent().getBooleanExtra("is_after_password", false));
                bundle.putString("confirm_password", getIntent().getStringExtra("password"));
                bundle.putInt("page_type", getIntent().getIntExtra("type", 0));
                bundle.putBoolean("need_show_age_dialog", getIntent().getBooleanExtra("need_show_age_dialog", false));
            }
            c541200L4h2.setArguments(bundle);
            C541200L4h c541200L4h3 = this.a;
            Intrinsics.checkNotNull(c541200L4h3);
            fragmentTransactionBeginTransaction.replace(R.id.hkp, c541200L4h3, "fragment_profile_teen_edit");
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return Y3(motionEvent);
        }
        boolean zY3 = Y3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zY3;
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenProfileEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.b);
        getWindow().setSoftInputMode(48);
        init();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Y3(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0L4h r5 = r10.a
            r9 = 1
            r6 = 0
            if (r5 == 0) goto L7b
            int r0 = r11.getAction()
            if (r0 != 0) goto L7b
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()
            r4 = 0
            if (r0 == 0) goto L7b
            android.view.View r3 = r0.getCurrentFocus()
            r2 = 2
            if (r3 == 0) goto L7b
            boolean r0 = r3 instanceof android.widget.EditText
            if (r0 == 0) goto L7b
            int[] r1 = new int[r2]
            r1 = {x0084: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r3, r1)
            r0 = r1[r6]
            r8 = r1[r9]
            int r6 = r3.getHeight()
            int r6 = r6 + r8
            int r7 = r3.getWidth()
            int r7 = r7 + r0
            float r1 = r11.getX()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5d
            float r1 = r11.getX()
            float r0 = (float) r7
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L5d
            float r1 = r11.getY()
            float r0 = (float) r8
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5d
            float r1 = r11.getY()
            float r0 = (float) r6
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L7b
        L5d:
            androidx.fragment.app.FragmentActivity r1 = r5.getActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "input_method"
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            if (r0 == 0) goto L7b
            if (r3 == 0) goto L74
            android.os.IBinder r4 = r3.getWindowToken()
        L74:
            boolean r0 = r0.hideSoftInputFromWindow(r4, r2)
            if (r0 == 0) goto L7b
        L7a:
            return r9
        L7b:
            boolean r0 = super.dispatchTouchEvent(r11)
            if (r0 != 0) goto L7a
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.editprofile.TeenProfileEditActivity.Y3(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
