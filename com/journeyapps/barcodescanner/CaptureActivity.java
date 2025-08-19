package com.journeyapps.barcodescanner;

import X.C0H0K;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1775360wBv;
import android.app.Activity;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class CaptureActivity extends Activity {
    public C1775360wBv a;
    public DecoratedBarcodeView b;

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1775360wBv c1775360wBv = this.a;
        c1775360wBv.LJ = true;
        C0H0K c0h0k = c1775360wBv.LJFF;
        QmiHandler.removeCallbacksAndMessages2(c0h0k.LIZLLL, null);
        if (c0h0k.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c0h0k.LIZ, c0h0k.LIZIZ);
            c0h0k.LIZJ = false;
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C1775360wBv c1775360wBv = this.a;
        c1775360wBv.LIZIZ.a.LIZIZ();
        C0H0K c0h0k = c1775360wBv.LJFF;
        QmiHandler.removeCallbacksAndMessages2(c0h0k.LIZLLL, null);
        if (c0h0k.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c0h0k.LIZ, c0h0k.LIZIZ);
            c0h0k.LIZJ = false;
        }
        c1775360wBv.LJI.close();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1775360wBv c1775360wBv = this.a;
        if (ContextCompat.checkSelfPermission(c1775360wBv.LIZ, "android.permission.CAMERA") == 0) {
            c1775360wBv.LIZIZ.a.LIZLLL();
        } else if (!c1775360wBv.LJIIIZ) {
            ActivityCompat.requestPermissions(c1775360wBv.LIZ, new String[]{"android.permission.CAMERA"}, 250);
            c1775360wBv.LJIIIZ = true;
        }
        c1775360wBv.LJI.LIZJ();
        C0H0K c0h0k = c1775360wBv.LJFF;
        if (!c0h0k.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c0h0k.LIZ, c0h0k.LIZIZ, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            c0h0k.LIZJ = true;
        }
        QmiHandler.removeCallbacksAndMessages2(c0h0k.LIZLLL, null);
        if (c0h0k.LJFF) {
            c0h0k.LIZLLL.postDelayed(c0h0k.LJ, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.a.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.AbstractCollection, java.util.EnumSet] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CaptureActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        if (!this.b.onKeyDown(i, keyEvent) && !super.onKeyDown(i, keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        C1775360wBv c1775360wBv = this.a;
        c1775360wBv.getClass();
        if (i == 250) {
            if (iArr.length > 0 && iArr[0] == 0) {
                c1775360wBv.LIZIZ.a.LIZLLL();
            } else {
                c1775360wBv.LIZ();
            }
        }
    }
}
