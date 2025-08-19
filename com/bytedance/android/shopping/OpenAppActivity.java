package com.bytedance.android.shopping;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298560jmt;
import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes22.dex */
public final class OpenAppActivity extends Activity {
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

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        j = false;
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
                CatcherTrace.reportThrowable(th, "c.b.a.sh.OpenAppActivity", "com_bytedance_android_shopping_OpenAppActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.OpenAppActivity", "com_bytedance_android_shopping_OpenAppActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        String str;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (i) {
            ECRouterService.INSTANCE.openMainPage(this);
        } else if (this.h && j) {
            C1298560jmt c1298560jmt = new C1298560jmt();
            c1298560jmt.a = this.a;
            c1298560jmt.b = this.b;
            c1298560jmt.c = this.c;
            c1298560jmt.d = this.d;
            c1298560jmt.e = this.e;
            if (this.g) {
                str = "click_button";
            } else {
                str = "change_app";
            }
            c1298560jmt.f = str;
            Long l = this.f;
            if (l != null) {
                long jLongValue = l.longValue();
                long jCurrentTimeMillis = 0;
                if (jLongValue > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                }
                c1298560jmt.g = Long.valueOf(jCurrentTimeMillis);
            }
            c1298560jmt.post(null, null);
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        this.g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry.onExportedActivityInlet(r5)
            super.onCreate(r6)
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r1 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()     // Catch: java.lang.ClassCastException -> L20
            android.content.res.Resources r0 = r5.getResources()     // Catch: java.lang.ClassCastException -> L20
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.ClassCastException -> L20
            r1.setOrientationForBehind(r5, r0)     // Catch: java.lang.ClassCastException -> L20
            goto L33
        L20:
            r4 = move-exception
            java.lang.String r3 = "java/lang/ClassCastException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.OpenAppActivity"
            java.lang.String r0 = "INVOKESPECIAL_com_bytedance_android_shopping_OpenAppActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "PadLancet"
            java.lang.String r0 = "setOrientationForBehind error:can't cast to Activity"
            com.ss.android.agilelogger.ALog.e(r1, r0)
        L33:
            android.content.Intent r0 = r5.getIntent()
            r1 = 0
            if (r0 == 0) goto L92
            android.os.Bundle r2 = r0.getExtras()
            if (r2 == 0) goto L93
            java.lang.String r0 = "commodity_id"
            java.lang.String r0 = r2.getString(r0)
        L46:
            r5.a = r0
            if (r2 == 0) goto L90
            java.lang.String r0 = "commodity_type"
            java.lang.String r0 = r2.getString(r0)
        L50:
            r5.b = r0
            if (r2 == 0) goto L8e
            java.lang.String r0 = "group_id"
            java.lang.String r0 = r2.getString(r0)
        L5a:
            r5.c = r0
            if (r2 == 0) goto L8c
            java.lang.String r0 = "author_id"
            java.lang.String r0 = r2.getString(r0)
        L64:
            r5.d = r0
            if (r2 == 0) goto L8a
            java.lang.String r0 = "previous_page"
            java.lang.String r0 = r2.getString(r0)
        L6e:
            r5.e = r0
            if (r2 == 0) goto L7c
            java.lang.String r0 = "start_time"
            long r0 = r2.getLong(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L7c:
            r5.f = r1
            r1 = 0
            if (r2 == 0) goto L87
            java.lang.String r0 = "post_event"
            boolean r1 = r2.getBoolean(r0, r1)
        L87:
            r5.h = r1
            return
        L8a:
            r0 = r1
            goto L6e
        L8c:
            r0 = r1
            goto L64
        L8e:
            r0 = r1
            goto L5a
        L90:
            r0 = r1
            goto L50
        L92:
            r2 = r1
        L93:
            r0 = r1
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.OpenAppActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OpenAppActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
