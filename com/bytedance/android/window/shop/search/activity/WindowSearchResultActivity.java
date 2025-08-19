package com.bytedance.android.window.shop.search.activity;

import X.ActivityC612480NtT;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.window.shop.search.fragment.WindowSearchResultFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.ActivityTransUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchResultActivity extends ActivityC612480NtT {
    public static final /* synthetic */ int c = 0;

    public WindowSearchResultActivity() {
        super(0);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        if (immersionBarWith != null) {
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        }
    }

    @Override // X.ActivityC612480NtT, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.sea.act.WindowSearchResultActivity", "com_bytedance_android_window_shop_search_activity_WindowSearchResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.sea.act.WindowSearchResultActivity", "com_bytedance_android_window_shop_search_activity_WindowSearchResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = WindowSearchResultActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b7881", getIntent().getStringExtra("source_btm_token"));
        super.onCreate(bundle);
        ActivityTransUtils.startActivityAnim(this, 1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f2b);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        WindowSearchResultFragment windowSearchResultFragment = new WindowSearchResultFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("search_param", intent.getSerializableExtra("search_param"));
        bundle2.putBoolean("is_from_search_activity", intent.getBooleanExtra("is_from_search_activity", true));
        bundle2.putBoolean("isStore", intent.getBooleanExtra("isStore", false));
        bundle2.putString("uri", intent.getStringExtra("uri"));
        bundle2.putString("source_btm_token", intent.getStringExtra("source_btm_token"));
        windowSearchResultFragment.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R.id._4_g_res_0x7f0acae5, windowSearchResultFragment);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        ECUIExtensionsKt.makeStatusBarTransparent(window);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WindowSearchResultActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
