package com.bytedance.bdturing;

import X.AbstractC825440WJn;
import X.C0WBV;
import X.C0WC0;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class BdTuringWebLiveActivity extends BdTuringVerifyActivity {
    public static final /* synthetic */ int v = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f7449t;
    public boolean u;

    @Override // com.bytedance.bdturing.BdTuringVerifyActivity
    public final boolean W3() {
        AbstractC825440WJn abstractC825440WJn = this.a;
        if (abstractC825440WJn != null && !abstractC825440WJn.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdturing.BdTuringVerifyActivity
    public final void initView() {
        super.initView();
        this.h.setImageResource(R.drawable.__res_0x7f0809fa);
        this.i.getSettings().setMediaPlaybackRequiresUserGesture(false);
        this.i.setWebChromeClient(new WebChromeClient() { // from class: X.0WCm
            /* JADX WARN: Removed duplicated region for block: B:49:0x0165  */
            @Override // android.webkit.WebChromeClient
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPermissionRequest(android.webkit.PermissionRequest r25) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 406
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C823610WCm.onPermissionRequest(android.webkit.PermissionRequest):void");
            }
        });
    }

    @Override // com.bytedance.bdturing.BdTuringVerifyActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() throws JSONException {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Y3(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.bdturing.BdTuringVerifyActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() throws JSONException {
        super.onStop();
        Y3(false);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.BdTuringWebLiveActivity", "com_bytedance_bdturing_BdTuringWebLiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.BdTuringWebLiveActivity", "com_bytedance_bdturing_BdTuringWebLiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("visibility", i);
            String strLIZIZ = C0WC0.LIZIZ("bytedcert.visibility_change", jSONObject, "bytedcert.visibility_change");
            C0WBV c0wbv = this.l;
            if (c0wbv != null) {
                c0wbv.LIZ(strLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringWebLiveActivity", "noticeVisibilityChange", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.bdturing.BdTuringVerifyActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.f7449t = System.currentTimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 8192, 8192);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
