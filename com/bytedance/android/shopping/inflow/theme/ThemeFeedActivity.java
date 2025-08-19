package com.bytedance.android.shopping.inflow.theme;

import X.C1261510ip8;
import X.C1261570ipE;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class ThemeFeedActivity extends AbsActivity {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.the.ThemeFeedActivity", "com_bytedance_android_shopping_inflow_theme_ThemeFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.inf6.the.ThemeFeedActivity", "com_bytedance_android_shopping_inflow_theme_ThemeFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, androidx.fragment.app.Fragment, com.bytedance.android.shopping.inflow.theme.ThemeListStyleFeedFragment] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, androidx.fragment.app.Fragment, com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        String sourceBtmToken;
        Serializable serializable2;
        String string;
        InFeedParams inFeedParams;
        InFeedParams inFeedParams2;
        String name = ThemeFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            serializable = extras.getSerializable("inflow_feed_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof InFeedParams) && (inFeedParams2 = (InFeedParams) serializable) != null) {
            sourceBtmToken = inFeedParams2.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b59251", sourceBtmToken);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3458);
        ImmersionBar.with(this).init();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            serializable2 = extras2.getSerializable("inflow_feed_params");
        } else {
            serializable2 = null;
        }
        if (serializable2 != null) {
            InFeedParams inFeedParams3 = (InFeedParams) serializable2;
            if (inFeedParams3.getDisplay() == 0) {
                Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.gif);
                boolean z = fragmentFindFragmentById instanceof ThemeFeedFragment;
                T t2 = fragmentFindFragmentById;
                if (!z) {
                    t2 = 0;
                }
                objectRef.element = t2;
                if (t2 == 0) {
                    ?? themeFeedFragment = new ThemeFeedFragment();
                    themeFeedFragment.setArguments(getIntent().getExtras());
                    objectRef.element = themeFeedFragment;
                }
            } else if (inFeedParams3.getDisplay() == 1) {
                ?? themeListStyleFeedFragment = new ThemeListStyleFeedFragment();
                themeListStyleFeedFragment.setArguments(getIntent().getExtras());
                objectRef.element = themeListStyleFeedFragment;
            }
        }
        if (objectRef.element == 0) {
            if (!(serializable2 instanceof InFeedParams) || (inFeedParams = (InFeedParams) serializable2) == null || (string = Integer.valueOf(inFeedParams.getDisplay()).toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ThemeFeedActivity");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedParams.display=");
            sb.append(string);
            eCLoggerTag.i(StringBuilderCache.release(sb));
        }
        Fragment fragment = (Fragment) objectRef.element;
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.gif, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ThemeFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
