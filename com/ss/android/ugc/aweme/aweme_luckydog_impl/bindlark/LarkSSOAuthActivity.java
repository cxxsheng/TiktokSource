package com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C460710HvG;
import X.C460740HvJ;
import X.InterfaceC460730HvI;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.ILarkSSOAuthCallback;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.bindlark.LarkSSOAuthActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class LarkSSOAuthActivity extends AppCompatActivity {
    public static ILarkSSOAuthCallback a;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C460740HvJ.LIZ.LJIILJJIL(this, getIntent());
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.bin11.lar14", "com_ss_android_ugc_aweme_aweme_luckydog_impl_bindlark_LarkSSOAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.awe1.bin11.lar14", "com_ss_android_ugc_aweme_aweme_luckydog_impl_bindlark_LarkSSOAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        C460740HvJ.LIZ.LJIILJJIL(this, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = LarkSSOAuthActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data != null) {
            string = data.toString();
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add("contact:user.email:readonly");
                int appId = AppContextManager.INSTANCE.getAppId();
                String str = "cli_a6f3d46c8b78d00b";
                if (appId != 1128) {
                    if (appId != 2329) {
                        if (appId == 8663) {
                            str = "cli_a64810d328f1900d";
                        }
                    } else {
                        str = "cli_a64816c021d15013";
                    }
                }
                C460710HvG c460710HvG = new C460710HvG();
                c460710HvG.LIZ = str;
                c460710HvG.LIZIZ = "Feishu";
                c460710HvG.LIZLLL = "zh";
                c460710HvG.LJFF = true;
                c460710HvG.LJI = arrayList;
                c460710HvG.LIZ(this);
                C460740HvJ.LIZ.LJIILL(c460710HvG, new InterfaceC460730HvI() { // from class: X.0HvK
                    @Override // X.InterfaceC460730HvI
                    public final void LIZ(C460770HvM c460770HvM) {
                        ILarkSSOAuthCallback iLarkSSOAuthCallback = LarkSSOAuthActivity.a;
                        if (iLarkSSOAuthCallback != null) {
                            iLarkSSOAuthCallback.onFailed(c460770HvM.LIZ);
                        }
                    }

                    @Override // X.InterfaceC460730HvI
                    public final void LIZIZ(C460770HvM c460770HvM) {
                        ILarkSSOAuthCallback iLarkSSOAuthCallback = LarkSSOAuthActivity.a;
                        if (iLarkSSOAuthCallback != null) {
                            iLarkSSOAuthCallback.onSuccess(c460770HvM.LIZ);
                        }
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.bin11.lar14", "com_ss_android_ugc_aweme_aweme_luckydog_impl_bindlark_LarkSSOAuthActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ILarkSSOAuthCallback iLarkSSOAuthCallback = a;
                if (iLarkSSOAuthCallback != null) {
                    iLarkSSOAuthCallback.onFailed(null);
                    return;
                }
                return;
            }
        }
        ILarkSSOAuthCallback iLarkSSOAuthCallback2 = a;
        if (iLarkSSOAuthCallback2 != null) {
            iLarkSSOAuthCallback2.onFailed("-3");
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LarkSSOAuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("LarkSSOAuthActivity");
        }
        super.onActivityResult(i, i2, intent);
        C460740HvJ.LIZ.LJIILJJIL(this, getIntent());
        finish();
        SceneContextTracker.pop(zPush);
    }
}
