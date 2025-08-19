package com.ss.android.ugc.vcd.migration;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class MigrationSuccessActivity extends AmeActivity {
    public Map<Integer, View> a = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.vc.mig.MigrationSuccessActivity", "com_ss_android_ugc_vcd_migration_MigrationSuccessActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.vc.mig.MigrationSuccessActivity", "com_ss_android_ugc_vcd_migration_MigrationSuccessActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            java.lang.Class<com.ss.android.ugc.vcd.migration.MigrationSuccessActivity> r0 = com.ss.android.ugc.vcd.migration.MigrationSuccessActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            super.onCreate(r5)
            r0 = 2131575845(0x7f0d4425, float:1.8777497E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r4, r0)
            android.view.Window r1 = r4.getWindow()
            r0 = -1
            r1.setStatusBarColor(r0)
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIIIZ(r4)
            X.0Vgh r0 = X.C0L3F.LIZ
            r3 = 0
            if (r0 == 0) goto L40
            X.0Vgj r2 = r0.LIZJ()
            if (r2 != 0) goto L4a
        L40:
            X.0Vgg r0 = X.C808280VgV.LIZ()
            if (r0 == 0) goto Lb5
            X.0Vgj r2 = r0.LIZJ()
        L4a:
            r0 = 2131391046(0x7f0a7246, float:1.840268E38)
            android.view.View r1 = r4._$_findCachedViewById(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r2 == 0) goto Lb3
            java.lang.String r0 = r2.LJFF()
        L59:
            if (r0 == 0) goto Laa
            int r0 = r0.length()
            if (r0 == 0) goto Laa
            if (r2 == 0) goto Lb1
            java.lang.String r0 = r2.LJFF()
        L67:
            r1.setText(r0)
            r0 = 2131391045(0x7f0a7245, float:1.8402678E38)
            android.view.View r1 = r4._$_findCachedViewById(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r2 == 0) goto L87
            java.lang.String r0 = r2.LJFF()
            if (r0 == 0) goto La3
            int r0 = r0.length()
            if (r0 == 0) goto La3
            if (r2 == 0) goto L87
            java.lang.String r3 = r2.LJ()
        L87:
            r1.setText(r3)
            r1 = 2131391044(0x7f0a7244, float:1.8402676E38)
            android.view.View r0 = r4._$_findCachedViewById(r1)
            X.C1362860lSb.LIZJ(r0)
            android.view.View r2 = r4._$_findCachedViewById(r1)
            Y.ACListenerS49S0100000_12 r1 = new Y.ACListenerS49S0100000_12
            r0 = 65
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        La3:
            if (r2 == 0) goto L87
            java.lang.String r3 = r2.LIZJ()
            goto L87
        Laa:
            if (r2 == 0) goto Lb1
            java.lang.String r0 = r2.LIZLLL()
            goto L67
        Lb1:
            r0 = r3
            goto L67
        Lb3:
            r0 = r3
            goto L59
        Lb5:
            r2 = r3
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.migration.MigrationSuccessActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MigrationSuccessActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
