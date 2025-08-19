package com.huawei.updatesdk.support.pm;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.huawei.updatesdk.a.a.b.a.a.a;
import com.huawei.updatesdk.a.b.c.b;
import com.huawei.updatesdk.fileprovider.UpdateSdkFileProvider;
import com.huawei.updatesdk.service.c.g;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.io.File;

/* loaded from: classes3.dex */
public class PackageInstallerActivity extends Activity {
    public String a = "";
    public String b = "";
    public int c = -1;

    private Intent a(Context context, String str) {
        Uri uriFromFile;
        if (TextUtils.isEmpty(str) || str.contains("../") || str.contains("..") || str.contains("%00") || str.contains(".\\.\\") || str.contains("./")) {
            throw new IllegalArgumentException("getNomalInstallIntent: Not a standard path");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.INSTALL_PACKAGE");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getApplicationContext().getPackageName());
            sb.append(".updateSdk.fileProvider");
            uriFromFile = UpdateSdkFileProvider.getUriForFile(context, StringBuilderCache.release(sb), new File(str));
        } else {
            uriFromFile = Uri.fromFile(new File(str));
        }
        intent.setData(uriFromFile);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_huawei_updatesdk_support_pm_PackageInstallerActivity__onActivityResult$___twin___(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            super.onActivityResult(r7, r8, r9)
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r0 != r7) goto Le
            if (r8 != 0) goto L12
            r1 = 7
            r0 = 0
            com.huawei.updatesdk.service.c.g.a(r1, r0)
        Le:
            r6.finish()
            return
        L12:
            r5 = -10004(0xffffffffffffd8ec, float:NaN)
            if (r9 == 0) goto L20
            com.huawei.updatesdk.a.b.c.b r1 = com.huawei.updatesdk.a.b.c.b.a(r9)
            java.lang.String r0 = "android.intent.extra.INSTALL_RESULT"
            int r5 = r1.b(r0, r5)
        L20:
            java.lang.String[] r4 = com.huawei.updatesdk.service.c.h.a()
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            r3 = 1
            if (r1 >= r0) goto L3a
            r2 = -3
            if (r2 != r5) goto L3a
            int r1 = r6.c
            int r0 = r4.length
            int r0 = r0 - r3
            if (r1 >= r0) goto L3e
            java.lang.String r0 = r6.b
            com.huawei.updatesdk.service.c.g.a.a(r0, r2, r3)
            goto Le
        L3a:
            if (r5 == 0) goto Le
            if (r5 == r3) goto Le
        L3e:
            r0 = 4
            com.huawei.updatesdk.service.c.g.a(r0, r5)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.support.pm.PackageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onActivityResult$___twin___(int, int, android.content.Intent):void");
    }

    public boolean com_huawei_updatesdk_support_pm_PackageInstallerActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_huawei_updatesdk_support_pm_PackageInstallerActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_huawei_updatesdk_support_pm_PackageInstallerActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_huawei_updatesdk_support_pm_PackageInstallerActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_huawei_updatesdk_support_pm_PackageInstallerActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        requestWindowFeature(1);
        INVOKESPECIAL_com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            str = "PackageInstallerActivity error intent";
        } else {
            b bVarA = b.a(intent);
            this.a = bVarA.a("install_path");
            this.b = bVarA.a("install_packagename");
            if (!TextUtils.isEmpty(this.a)) {
                this.c = bVarA.b("install_change_path_times", -1);
                try {
                    Intent intentA = a(this, this.a);
                    intentA.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                    intentA.putExtra("android.intent.extra.RETURN_RESULT", true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" onCreate filePath:");
                    sb.append(this.a);
                    sb.append(",packageName:");
                    sb.append(this.b);
                    sb.append(",taskId:");
                    sb.append(getTaskId());
                    a.c("PackageInstallerActivity", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intentA, 1000);
                    return;
                } catch (Exception unused) {
                    a.d("PackageInstallerActivity", "can not start install action");
                    g.a(4, -2);
                    finish();
                    return;
                }
            }
            g.a(4, -3);
            finish();
            str = "PackageInstallerActivity can not find filePath.";
        }
        a.d("PackageInstallerActivity", str);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        finishActivity(1000);
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onDestroy removeTaskId:");
        sb.append(this.a);
        a.c("PackageInstallerActivity", StringBuilderCache.release(sb));
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PackageInstallerActivity packageInstallerActivity) {
        packageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(packageInstallerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PackageInstallerActivity packageInstallerActivity) {
        com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(packageInstallerActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(packageInstallerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PackageInstallerActivity packageInstallerActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(packageInstallerActivity);
        packageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onResume$___twin___();
    }

    public static void com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PackageInstallerActivity packageInstallerActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(packageInstallerActivity);
        packageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onStart$___twin___();
    }

    public static void INVOKESPECIAL_com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PackageInstallerActivity packageInstallerActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), packageInstallerActivity.getClass().getName(), null);
        }
        return packageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_huawei_updatesdk_support_pm_PackageInstallerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(PackageInstallerActivity packageInstallerActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(packageInstallerActivity.getClass().getSimpleName());
        }
        packageInstallerActivity.com_huawei_updatesdk_support_pm_PackageInstallerActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
