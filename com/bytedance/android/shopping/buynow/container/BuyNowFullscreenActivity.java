package com.bytedance.android.shopping.buynow.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C337620D5h;
import X.C352810Dlc;
import X.C353740Dn7;
import X.InterfaceC352620DlJ;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class BuyNowFullscreenActivity extends AbsActivity implements InterfaceC352620DlJ {
    public static final /* synthetic */ int b = 0;
    public BuyNowFragment a;

    @Override // X.InterfaceC352620DlJ
    public final Window getDiaLogWindow() {
        return null;
    }

    @Override // X.InterfaceC352620DlJ
    public final Window getPageWindow() {
        return getWindow();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // X.InterfaceC352620DlJ
    public final View getActivityDecorView() {
        Window window = getWindow();
        if (window != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // X.InterfaceC352620DlJ
    public final View getDecorView() {
        Window window = getWindow();
        if (window != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // X.InterfaceC352620DlJ
    public final void close() {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        BuyNowFragment buyNowFragment = this.a;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowFullscreenActivity-close", new ALambdaS838S0100000_7(this, 493));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        BuyNowFragment buyNowFragment = this.a;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowFullscreenActivity-onDestroy", new ALambdaS838S0100000_7(this, 494));
        super.onDestroy();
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
                CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.con.BuyNowFullscreenActivity", "com_bytedance_android_shopping_buynow_container_BuyNowFullscreenActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.buy.con.BuyNowFullscreenActivity", "com_bytedance_android_shopping_buynow_container_BuyNowFullscreenActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.setStatusBarColor();
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 496);
        long jCurrentTimeMillis = System.currentTimeMillis();
        aLambdaS838S0100000_7.invoke();
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append("setStatusBarColor");
        sb.append(" duration: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        BuyNowLog.LIZ("setStatusBarColor", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BuyNowLog.LIZ("BuyNowFullscreenActivity", "onSaveInstanceState");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        String name = BuyNowFullscreenActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        BuyNowFragment buyNowFragment = this.a;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowFullscreenActivity-onCreate", new ALambdaS532S0200000_7(bundle, this, 87));
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        BuyNowLog.LIZ("BuyNowFullscreenActivity", "onSaveInstanceState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Boolean boolValueOf;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), BuyNowFullscreenActivity.class.getName(), null);
        }
        if (i == 4 && keyEvent != null && keyEvent.getAction() == 0) {
            BuyNowFragment buyNowFragment = this.a;
            if (buyNowFragment != null) {
                boolValueOf = Boolean.valueOf(buyNowFragment.AV());
            } else {
                boolValueOf = null;
            }
            if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
