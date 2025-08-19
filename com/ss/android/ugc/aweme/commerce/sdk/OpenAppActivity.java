package com.ss.android.ugc.aweme.commerce.sdk;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298480jml;
import android.content.Intent;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes22.dex */
public final class OpenAppActivity extends AppCompatActivity {
    public static boolean i = true;
    public static boolean j;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Long f;
    public boolean g;
    public boolean h;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        j = false;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.OpenAppActivity", "com_ss_android_ugc_aweme_commerce_sdk_OpenAppActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.OpenAppActivity", "com_ss_android_ugc_aweme_commerce_sdk_OpenAppActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (i) {
            SmartRouter.buildRoute(this, "aweme://main").open();
        } else if (this.h && j) {
            C1298480jml c1298480jml = new C1298480jml();
            c1298480jml.LJ = this.a;
            c1298480jml.LJFF = this.b;
            c1298480jml.LJI = this.c;
            c1298480jml.LJII = this.d;
            c1298480jml.LJIIIIZZ = this.e;
            if (this.g) {
                str = "click_button";
            } else {
                str = "change_app";
            }
            c1298480jml.LJIIIZ = str;
            Long l = this.f;
            if (l != null) {
                long jLongValue = l.longValue();
                long jCurrentTimeMillis = 0;
                if (jLongValue > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                }
                c1298480jml.LJIIJ = Long.valueOf(jCurrentTimeMillis);
            }
            c1298480jml.LJI();
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        this.g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry.onExportedActivityInlet(r3)
            java.lang.Class<com.ss.android.ugc.aweme.commerce.sdk.OpenAppActivity> r0 = com.ss.android.ugc.aweme.commerce.sdk.OpenAppActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L24
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L24
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L24:
            super.onCreate(r4)
            android.content.Intent r0 = r3.getIntent()
            r1 = 0
            if (r0 == 0) goto L86
            android.os.Bundle r2 = r0.getExtras()
            if (r2 == 0) goto L87
            java.lang.String r0 = "commodity_id"
            java.lang.String r0 = r2.getString(r0)
        L3a:
            r3.a = r0
            if (r2 == 0) goto L84
            java.lang.String r0 = "commodity_type"
            java.lang.String r0 = r2.getString(r0)
        L44:
            r3.b = r0
            if (r2 == 0) goto L82
            java.lang.String r0 = "group_id"
            java.lang.String r0 = r2.getString(r0)
        L4e:
            r3.c = r0
            if (r2 == 0) goto L80
            java.lang.String r0 = "author_id"
            java.lang.String r0 = r2.getString(r0)
        L58:
            r3.d = r0
            if (r2 == 0) goto L7e
            java.lang.String r0 = "previous_page"
            java.lang.String r0 = r2.getString(r0)
        L62:
            r3.e = r0
            if (r2 == 0) goto L70
            java.lang.String r0 = "start_time"
            long r0 = r2.getLong(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L70:
            r3.f = r1
            r1 = 0
            if (r2 == 0) goto L7b
            java.lang.String r0 = "post_event"
            boolean r1 = r2.getBoolean(r0, r1)
        L7b:
            r3.h = r1
            return
        L7e:
            r0 = r1
            goto L62
        L80:
            r0 = r1
            goto L58
        L82:
            r0 = r1
            goto L4e
        L84:
            r0 = r1
            goto L44
        L86:
            r2 = r1
        L87:
            r0 = r1
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.OpenAppActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OpenAppActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
