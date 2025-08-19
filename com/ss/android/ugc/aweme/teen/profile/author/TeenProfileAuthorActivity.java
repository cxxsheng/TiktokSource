package com.ss.android.ugc.aweme.teen.profile.author;

import X.ActivityC1298470jmk;
import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes23.dex */
public final class TeenProfileAuthorActivity extends ActivityC1298470jmk {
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

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.aut17.TeenProfileAuthorActivity", "com_ss_android_ugc_aweme_teen_profile_author_TeenProfileAuthorActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.aut17.TeenProfileAuthorActivity", "com_ss_android_ugc_aweme_teen_profile_author_TeenProfileAuthorActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[PHI: r2
      0x0076: PHI (r2v8 java.util.HashMap) = (r2v6 java.util.HashMap), (r2v9 java.util.HashMap) binds: [B:31:0x0073, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            java.lang.Class<com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorActivity> r0 = com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r6.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            super.onCreate(r7)
            r0 = 2131572392(0x7f0d36a8, float:1.8770494E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r6, r0)
            android.content.Intent r0 = r6.getIntent()
            r4 = 0
            if (r0 == 0) goto L5a
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L5a
            java.lang.String r0 = "mob_map"
            java.lang.Object r2 = r1.get(r0)
        L3d:
            boolean r0 = r2 instanceof java.util.HashMap
            if (r0 == 0) goto L45
            java.util.HashMap r2 = (java.util.HashMap) r2
            if (r2 != 0) goto L76
        L45:
            android.content.Intent r0 = r6.getIntent()
            if (r0 == 0) goto L8d
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L8d
            java.lang.String r0 = "extra"
            java.lang.String r2 = r1.getString(r0)
            if (r2 == 0) goto L8d
            goto L5c
        L5a:
            r2 = r4
            goto L3d
        L5c:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L7e
            if (r0 != 0) goto L8d
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L7e
            r1.<init>()     // Catch: java.lang.Exception -> L7e
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            java.lang.Object r2 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L7e
            boolean r0 = r2 instanceof java.util.HashMap     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8d
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Exception -> L7e
            if (r2 != 0) goto L76
            goto L8d
        L76:
            X.0jmj r1 = X.C1298460jmj.LIZ
            java.lang.String r0 = "enter_personal_detail"
            r1.onEvent(r0, r2)
            goto L8d
        L7e:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.ba.ut.mod3"
            java.lang.String r0 = "jstrthasmaresma"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
        L8d:
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            androidx.fragment.app.FragmentTransaction r3 = r1.beginTransaction()
            java.lang.String r0 = "beginTransaction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r2 = "TeenProfileAuthor"
            androidx.fragment.app.Fragment r1 = r1.findFragmentByTag(r2)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorFragment
            if (r0 == 0) goto Lab
            if (r1 != 0) goto Lc3
        Lab:
            com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorFragment r1 = new com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorFragment
            r1.<init>()
            android.content.Intent r0 = r6.getIntent()
            if (r0 == 0) goto Lba
            android.os.Bundle r4 = r0.getExtras()
        Lba:
            r1.setArguments(r4)
            r0 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            r3.replace(r0, r1, r2)
        Lc3:
            r3.show(r1)
            r3.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileAuthorActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
