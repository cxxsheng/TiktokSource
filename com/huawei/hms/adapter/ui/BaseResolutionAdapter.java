package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {
    public WeakReference<Activity> a;
    public String b = "";

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    public final void a() {
        Activity activityB = b();
        if (activityB != null && !activityB.isFinishing()) {
            activityB.finish();
        }
    }

    public final Activity b() {
        WeakReference<Activity> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void c() {
        SystemManager.getInstance().notifyResolutionResult(null, this.b);
        a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) throws IntentSender.SendIntentException {
        this.a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            c();
            return;
        }
        Bundle extras = intent.getExtras();
        this.b = intent.getStringExtra("transaction_id");
        if (extras == null) {
            c();
            return;
        }
        Parcelable parcelable = extras.getParcelable("resolution");
        if (parcelable == null) {
            c();
            return;
        }
        if (parcelable instanceof Intent) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, (Intent) parcelable, 1001);
                return;
            } catch (ActivityNotFoundException unused) {
                c();
                HMSLog.e("BaseResolutionAdapter", "ActivityNotFoundException:exception");
                return;
            }
        }
        if (parcelable instanceof PendingIntent) {
            try {
                activity.startIntentSenderForResult(((PendingIntent) parcelable).getIntentSender(), 1001, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException unused2) {
                c();
                HMSLog.e("BaseResolutionAdapter", "SendIntentException:exception");
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        HMSLog.i("BaseResolutionAdapter", "On key up when resolve conn error");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[PHI: r6
      0x0048: PHI (r6v3 android.content.Intent) = (r6v4 android.content.Intent), (r6v4 android.content.Intent), (r6v0 android.content.Intent) binds: [B:13:0x0031, B:15:0x0037, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onBridgeActivityResult(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            int r0 = r3.getRequestCode()
            if (r4 == r0) goto L8
            r0 = 0
            return r0
        L8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBridgeActivityResult, resultCode: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseResolutionAdapter"
            com.huawei.hms.support.log.HMSLog.i(r0, r1)
            r0 = 1001(0x3e9, float:1.403E-42)
            java.lang.String r1 = "privacy_statement_confirm_result"
            if (r5 == r0) goto L52
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r5 == r0) goto L52
            r0 = -1
            if (r5 == r0) goto L48
        L2b:
            java.lang.String r0 = "kit_update_result"
            boolean r0 = r6.hasExtra(r0)
            if (r0 != 0) goto L48
            boolean r0 = r6.hasExtra(r1)
            if (r0 != 0) goto L48
            com.huawei.hms.adapter.sysobs.SystemManager r2 = com.huawei.hms.adapter.sysobs.SystemManager.getInstance()
            java.lang.String r1 = r3.b
            r0 = 0
            r2.notifyResolutionResult(r0, r1)
        L43:
            r3.a()
            r0 = 1
            return r0
        L48:
            com.huawei.hms.adapter.sysobs.SystemManager r1 = com.huawei.hms.adapter.sysobs.SystemManager.getInstance()
            java.lang.String r0 = r3.b
            r1.notifyResolutionResult(r6, r0)
            goto L43
        L52:
            if (r6 != 0) goto L59
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
        L59:
            r6.putExtra(r1, r5)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.adapter.ui.BaseResolutionAdapter.onBridgeActivityResult(int, int, android.content.Intent):boolean");
    }
}
