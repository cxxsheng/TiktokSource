package com.minigame.merge.miniapp.business.extra.launchapp;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes3.dex */
public final class LaunchAppMiddleActivity extends AppCompatActivity {
    public String a;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.ext15.lau6.lau13", "com_minigame_merge_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.bu.ext15.lau6.lau13", "com_minigame_merge_miniapp_business_extra_launchapp_LaunchAppMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) {
        /*
            r12 = this;
            java.lang.Class<com.minigame.merge.miniapp.business.extra.launchapp.LaunchAppMiddleActivity> r0 = com.minigame.merge.miniapp.business.extra.launchapp.LaunchAppMiddleActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r12.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            java.lang.String r4 = "LaunchAppMiddleActivity"
            super.onCreate(r13)
            android.content.Intent r1 = r12.getIntent()
            java.lang.String r0 = "bdp_launch_app_scheme"
            java.lang.String r11 = r1.getStringExtra(r0)
            android.content.Intent r1 = r12.getIntent()
            java.lang.String r0 = "bdp_launch_app_package_ame"
            java.lang.String r1 = r1.getStringExtra(r0)
            android.net.Uri r0 = android.net.Uri.parse(r11)
            com.tt.miniapphost.process.helper.AsyncIpcHandler r3 = com.tt.miniapphost.util.ProcessIpcUtil.generateAsyncIpcHandlerFromUri(r0)
            java.lang.String r9 = "1"
            java.lang.String r8 = "lauapp"
            java.lang.String r7 = "c.mi.me.m.bu.ext15.lau6.lau13"
            r5 = 3
            r6 = 1
            r2 = 0
            android.content.Intent r10 = new android.content.Intent     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            r10.<init>()     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            java.lang.String r0 = "android.intent.action.VIEW"
            r10.setAction(r0)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            java.lang.String r0 = "start_only_for_android"
            r10.putExtra(r0, r6)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r10.addFlags(r0)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            android.net.Uri r0 = android.net.Uri.parse(r11)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            r10.setData(r0)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            if (r1 == 0) goto L6c
            r10.setPackage(r1)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
        L6c:
            android.content.Context r11 = r12.getApplicationContext()     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            r0 = 30
            if (r1 < r0) goto L7e
            java.lang.String r0 = "android.permission.QUERY_ALL_PACKAGES"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r11, r0)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            if (r0 != 0) goto L8b
        L7e:
            android.content.pm.PackageManager r1 = r12.getPackageManager()     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            r0 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r0 = r1.resolveActivity(r10, r0)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            if (r0 != 0) goto L8b
            goto Lab
        L8b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r12, r10)     // Catch: java.lang.Exception -> L8f java.lang.RuntimeException -> L9e
            goto Lad
        L8f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r0, r9)
            r0 = 5
            java.lang.String r0 = com.bytedance.bdp.bdpbase.util.StackUtil.getStackInfoFromThrowable(r1, r2, r0)
            r12.a = r0
            r1 = 3
            goto Lae
        L9e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/RuntimeException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r0, r9)
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r2] = r1
            com.tt.miniapphost.AppBrandLogger.e(r4, r0)
        Lab:
            r1 = 2
            goto Lae
        Lad:
            r1 = 1
        Lae:
            if (r3 == 0) goto Ld3
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r0 = "result"
            r2.putInt(r0, r1)
            if (r1 != r5) goto Lcc
            java.lang.String r0 = r12.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lcc
            java.lang.String r1 = "errMsg"
            java.lang.String r0 = r12.a
            r2.putString(r1, r0)
        Lcc:
            r3.callback(r2)
        Lcf:
            r12.finish()
            return
        Ld3:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "asyncIpcHandler ==null"
            r1[r2] = r0
            X.C0JTV.LIZLLL(r4, r1)
            goto Lcf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.extra.launchapp.LaunchAppMiddleActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LaunchAppMiddleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
