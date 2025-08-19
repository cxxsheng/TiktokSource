package com.ss.android.ugc.pendant_base.quick;

import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.pendant.IEcomPendant;
import com.ss.android.ugc.pendant.MainPendantStyle;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class QuickDemoActivity extends FragmentActivity implements QViewModelOwner {
    public Map<Integer, View> a = new LinkedHashMap();
    public final ViewModelProvider.NewInstanceFactory b = new ViewModelProvider.NewInstanceFactory();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.b;
    }

    public QuickDemoActivity() {
        new QUIManager();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.q.QuickDemoActivity", "com_ss_android_ugc_pendant_base_quick_QuickDemoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.pen.q.QuickDemoActivity", "com_ss_android_ugc_pendant_base_quick_QuickDemoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void startCount(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EcomPendantImpl.LJIIL().startPendantCount();
    }

    public final void stopCount(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EcomPendantImpl.LJIIL().stopPendantCount();
    }

    public final void showExtendArea(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EcomPendantImpl.LJIIL().LJI("我是标题", "我是文案", 3, true);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = QuickDemoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d014b);
        EcomPendantImpl.LJIIL().LJII(AFLambdaS297S0000000_1.get$arr$(949));
        EcomPendantImpl.LJIIL().LIZJ(MainPendantStyle.ECOM, this);
    }

    public final void updateBottomText(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        IEcomPendant iEcomPendantLJIIL = EcomPendantImpl.LJIIL();
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.b_q_res_0x7f0a1309));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.b_q_res_0x7f0a1309);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.b_q_res_0x7f0a1309), viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        iEcomPendantLJIIL.LIZLLL(((EditText) viewFindViewById).getText().toString());
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), QuickDemoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
