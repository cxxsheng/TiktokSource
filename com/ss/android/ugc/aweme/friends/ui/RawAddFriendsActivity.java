package com.ss.android.ugc.aweme.friends.ui;

import X.C0WHO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298130jmC;
import X.C1298140jmD;
import X.C818920Vxf;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RawAddFriendsActivity extends AmeSSActivity {
    public static final /* synthetic */ int b = 0;
    public C1298140jmD a;

    public RawAddFriendsActivity() {
        BtmSDK.INSTANCE.registerPageClass(RawAddFriendsActivity.class, "a1128.b9812", true);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.init();
    }

    public final void init() {
        Bundle bundle;
        String str;
        Fragment fragmentFindFragmentByTag;
        if (getIntent().getExtras() == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(getIntent().getExtras());
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (getIntent().getBooleanExtra("should_show_familiar_friends", false)) {
            str = "FamiliarFriendsFragment";
            fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("FamiliarFriendsFragment");
            if (fragmentFindFragmentByTag == null) {
                C1298130jmC c1298130jmC = RawFamiliarFriendsFragment.f10259Y;
                bundle.putInt("familiar_friends_page_type", 0);
                c1298130jmC.getClass();
                fragmentFindFragmentByTag = new RawFamiliarFriendsFragment();
                fragmentFindFragmentByTag.setArguments(bundle);
            }
        } else {
            str = "RawFriendsFragment";
            fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("RawFriendsFragment");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new RawFriendsFragment();
                fragmentFindFragmentByTag.setArguments(bundle);
            }
        }
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, str);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1298140jmD c1298140jmD = this.a;
        C1298140jmD c1298140jmD2 = null;
        if (c1298140jmD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAddFriendsViewModel");
            c1298140jmD = null;
        }
        Boolean value = c1298140jmD.b.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C1298140jmD c1298140jmD3 = this.a;
            if (c1298140jmD3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAddFriendsViewModel");
            } else {
                c1298140jmD2 = c1298140jmD3;
            }
            c1298140jmD2.b.setValue(Boolean.FALSE);
            return;
        }
        C1298140jmD c1298140jmD4 = this.a;
        if (c1298140jmD4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAddFriendsViewModel");
            c1298140jmD4 = null;
        }
        if (Intrinsics.areEqual(c1298140jmD4.c.getValue(), bool)) {
            C1298140jmD c1298140jmD5 = this.a;
            if (c1298140jmD5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAddFriendsViewModel");
            } else {
                c1298140jmD2 = c1298140jmD5;
            }
            c1298140jmD2.c.setValue(Boolean.FALSE);
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        RelationService.INSTANCE.recUserLegacyService().LIZ();
        C818920Vxf.LIZ.LIZLLL();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.ui.raw4", "com_ss_android_ugc_aweme_friends_ui_RawAddFriendsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fri.ui.raw4", "com_ss_android_ugc_aweme_friends_ui_RawAddFriendsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            r13 = this;
            r0 = 2131375343(0x7f0a34ef, float:1.8370831E38)
            android.view.View r0 = r13.findViewById(r0)
            X.C1220130hkO.LIZJ(r13, r0)
            android.content.Intent r1 = r13.getIntent()
            java.lang.String r0 = "previous_page"
            java.lang.String r1 = r1.getStringExtra(r0)
            if (r1 != 0) goto L18
            java.lang.String r1 = ""
        L18:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r2 = -1
            r4 = 0
            if (r0 == 0) goto L35
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r0 = "recommend_count"
            android.content.Intent r1 = r1.putExtra(r0, r4)
            java.lang.String r0 = "putExtra(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r13.setResult(r2, r1)
        L35:
            super.finish()
            android.content.Intent r1 = r13.getIntent()
            java.lang.String r0 = "should_show_familiar_friends"
            boolean r0 = r1.getBooleanExtra(r0, r4)
            r5 = 1
            if (r0 == 0) goto L9d
            X.C0WHO.LIZ(r13, r5)
        L48:
            android.content.Intent r1 = r13.getIntent()
            java.lang.String r0 = "inviteType"
            int r0 = r1.getIntExtra(r0, r2)
            if (r0 != r5) goto L97
            java.lang.String r6 = "exit_find_friends_list"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0jmD r0 = r13.a
            r2 = 0
            java.lang.String r1 = "mAddFriendsViewModel"
            if (r0 != 0) goto L65
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L65:
            int r0 = r0.g
            if (r0 > r5) goto L80
            X.0jmD r0 = r13.a
            if (r0 != 0) goto L71
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L71:
            int r0 = r0.g
            if (r0 != r5) goto L81
            X.0jmD r0 = r13.a
            if (r0 != 0) goto L9b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L7c:
            boolean r0 = r2.h
            if (r0 != 0) goto L81
        L80:
            r4 = 1
        L81:
            java.lang.String r0 = "action_flag"
            r3.appendParam(r0, r4)
            java.util.Map r7 = r3.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity"
            java.lang.String r9 = "com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity"
            java.lang.String r10 = "finish"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
        L97:
            X.C1272600j71.LIZ(r13)
            return
        L9b:
            r2 = r0
            goto L7c
        L9d:
            X.C0WHO.LIZ(r13, r4)
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity.finish():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    public final boolean X3(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            C1298140jmD c1298140jmD = this.a;
            if (c1298140jmD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAddFriendsViewModel");
                c1298140jmD = null;
            }
            c1298140jmD.g++;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = RawAddFriendsActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("bundle_recommend_count", "");
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            try {
                Bundle extras2 = getIntent().getExtras();
                if (extras2 != null) {
                    extras2.remove("bundle_recommend_count");
                    extras2.putInt("bundle_recommend_count", Integer.parseInt(string));
                    getIntent().putExtras(extras2);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.raw4", "com_ss_android_ugc_aweme_friends_ui_RawAddFriendsActivity__onCreate$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        C1298140jmD c1298140jmD = (C1298140jmD) ViewModelProviders.of(this).get(C1298140jmD.class);
        c1298140jmD.a.setValue(Boolean.TRUE);
        this.a = c1298140jmD;
        if (getIntent().getBooleanExtra("should_show_familiar_friends", false)) {
            C0WHO.LIZIZ(this, 1);
        } else {
            C0WHO.LIZIZ(this, 0);
        }
        getWindow().setSoftInputMode(48);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d12d2);
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RawAddFriendsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
