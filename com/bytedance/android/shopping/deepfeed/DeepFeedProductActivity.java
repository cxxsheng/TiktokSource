package com.bytedance.android.shopping.deepfeed;

import X.C0D5I;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class DeepFeedProductActivity extends AbsActivity {
    public static final Lazy<IMallDeepFeedAnimationService> b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(367));
    public boolean a;

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        IMallDeepFeedAnimationService iMallDeepFeedAnimationServiceLIZ = C0D5I.LIZ();
        if (iMallDeepFeedAnimationServiceLIZ != null) {
            iMallDeepFeedAnimationServiceLIZ.clear();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        if (!this.a) {
            this.a = true;
            try {
                if (C0D5I.LIZ().LJI(this)) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.DeepFeedProductActivity", "dosca1exitra6", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
            }
        }
        super.finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.DeepFeedProductActivity", "com_bytedance_android_shopping_deepfeed_DeepFeedProductActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.deepfeed.DeepFeedProductActivity", "com_bytedance_android_shopping_deepfeed_DeepFeedProductActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        DeepFeedQueryParam deepFeedQueryParam;
        Bundle extras;
        String name = DeepFeedProductActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        Intent intent = getIntent();
        String sourceBtmToken = null;
        if (intent != null && (extras = intent.getExtras()) != null) {
            serializable = extras.getSerializable("deep_feed_query_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof DeepFeedQueryParam) {
            deepFeedQueryParam = (DeepFeedQueryParam) serializable;
        } else {
            deepFeedQueryParam = null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (deepFeedQueryParam != null) {
            sourceBtmToken = deepFeedQueryParam.getSourceBtmToken();
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b811296.c0.d0", sourceBtmToken);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3415);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentNavigationBar();
        immersionBarWith.init();
        try {
            C0D5I.LIZ().LIZIZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.DeepFeedProductActivity", "initAnimation", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.gif);
        if (!(fragmentFindFragmentById instanceof DeepFeedProductFragment) || fragmentFindFragmentById == null) {
            fragmentFindFragmentById = new DeepFeedProductFragment();
            fragmentFindFragmentById.setArguments(getIntent().getExtras());
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.gif, fragmentFindFragmentById);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DeepFeedProductActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
