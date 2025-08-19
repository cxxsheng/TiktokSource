package com.bytedance.ies.safemode;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1302040jsV;
import X.C1302770jtg;
import X.C2370771HkW;
import X.C759102r4;
import Y.ACListenerS2S2101000_28;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class SafeModeActivity extends Activity {
    public static final /* synthetic */ int b = 0;
    public Map<Integer, View> a = new LinkedHashMap();

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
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
                CatcherTrace.reportThrowable(th, "c.b.ie.sa.saf21", "com_bytedance_ies_safemode_SafeModeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.sa.saf21", "com_bytedance_ies_safemode_SafeModeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf21", "INVOKESPECIAL_com_bytedance_ies_safemode_SafeModeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        try {
            requestWindowFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.saf21", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("SafeModeActivity", th, "requestWindowFeature failed: ", new Object[0]);
            setTheme(R.style.__res_0x7f120ce3);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0152);
        String stringExtra = getIntent().getStringExtra("crashType");
        String stringExtra2 = getIntent().getStringExtra("crashStack");
        int intExtra = getIntent().getIntExtra("reachType", -1);
        C1302040jsV c1302040jsVLIZIZ = C1302040jsV.LIZIZ(stringExtra, stringExtra2);
        Gson gson = C2370771HkW.LIZ;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reachType", intExtra);
            jSONObject.put("crash", c1302040jsVLIZIZ.LIZLLL());
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "rdis", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_dialog_show_v2", jSONObject);
        C1302770jtg.LIZIZ(System.currentTimeMillis());
        C759102r4 c759102r4 = C759102r4.LIZIZ;
        int iAlertTextResId = c759102r4.alertTextResId();
        int iAlertTitleResId = c759102r4.alertTitleResId();
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setMessage(getApplicationContext().getString(iAlertTextResId));
        builder.setTitle(getApplicationContext().getString(iAlertTitleResId));
        builder.setPositiveButton(getApplicationContext().getString(R.string.__res_0x7f11055a), new ACListenerS2S2101000_28(intExtra, this, c1302040jsVLIZIZ, stringExtra, stringExtra2, 0));
        builder.setNegativeButton(getApplicationContext().getString(R.string.__res_0x7f11055b), new ACListenerS2S2101000_28(intExtra, this, c1302040jsVLIZIZ, stringExtra, stringExtra2, 1));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SafeModeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
