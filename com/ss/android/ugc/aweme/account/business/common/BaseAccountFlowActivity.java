package com.ss.android.ugc.aweme.account.business.common;

import X.C0V5N;
import X.C0V5P;
import X.C0VK1;
import X.C0VK3;
import X.C0VW1;
import X.C0VW3;
import X.C0VWO;
import Y.ACListenerS252S0200000_19;
import Y.AObjectS146S0100000_6;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.experiment.AccountRestartSMSLoginSettings;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginAnimationOptExp;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginRemoveAnimationOptExp;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.goldbooster.retain_dialog.impl.RpRetainDialogStyleServiceDefaultImpl;
import com.ss.android.ugc.aweme.goldbooster_api.retain_dialog.IRpRetainDialogStyleService;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseAccountFlowActivity extends AbsActivity {
    public boolean b;
    public BaseAccountFlowFragment c;
    public boolean f;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 107));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 106));

    public boolean h4() {
        return false;
    }

    public abstract void j4(Bundle bundle);

    public abstract void k4(Bundle bundle);

    public void n4() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, com.bytedance.ies.uikit.base.IComponent
    public final boolean isViewValid() {
        return !this.b;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar.with(this).init();
    }

    public final BaseAccountFlowFragment d4() {
        return (BaseAccountFlowFragment) getSupportFragmentManager().findFragmentById(R.id.hkp);
    }

    public final String Z3() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            return "";
        }
        return stringExtra;
    }

    public final String a4() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_method")) == null) {
            return "";
        }
        return stringExtra;
    }

    public final Bundle c4() {
        return ((C0V5P) ViewModelProviders.of(this).get(C0V5P.class)).a.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.b = true;
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.com.BaseAccountFlowActivity", "com_ss_android_ugc_aweme_account_business_common_BaseAccountFlowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent;
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null && baseAccountFlowFragmentD4.onBackPressed()) {
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            if (X3()) {
                return;
            }
            if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && (intent = getIntent()) != null) {
                intent.putExtra("extra_close_type", LoginPageInteractionAction.ON_BACK_PRESSED.getValue());
            }
            Intent intent2 = getIntent();
            if (intent2 != null) {
                intent2.putExtra("is_closing_by_manual", true);
            }
            finish();
            return;
        }
        o4(false, false);
        n4();
    }

    public final boolean X3() {
        Function0<Unit> function0ZV;
        int intExtra;
        IRpRetainDialogStyleService iRpRetainDialogStyleServiceLIZ;
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null) {
            function0ZV = baseAccountFlowFragmentD4.zV();
        } else {
            function0ZV = null;
        }
        if (!((Boolean) this.d.getValue()).booleanValue() || this.f || function0ZV == null) {
            return false;
        }
        this.f = true;
        if (((Boolean) this.e.getValue()).booleanValue()) {
            Intent intent = getIntent();
            if (intent != null) {
                intExtra = intent.getIntExtra("retain_dialog_img", 0);
            } else {
                intExtra = 0;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRpRetainDialogStyleService.class, false);
            if (serviceFromMap != null) {
                iRpRetainDialogStyleServiceLIZ = (IRpRetainDialogStyleService) serviceFromMap;
            } else {
                iRpRetainDialogStyleServiceLIZ = RpRetainDialogStyleServiceDefaultImpl.LIZ();
            }
            if (iRpRetainDialogStyleServiceLIZ != null) {
                iRpRetainDialogStyleServiceLIZ.showNewInterceptDialog(this, intExtra);
            }
        } else {
            C0VW3 c0vw3 = C0VW3.LIZ;
            String strZ3 = Z3();
            String strA4 = a4();
            final C0VK1 c0vk1 = new C0VK1(strZ3, strA4);
            c0vw3.getClass();
            if (!isFinishing() && !isDestroyed()) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
                duxAlertDialogBuilder.title(R.string.__res_0x7f11089b);
                duxAlertDialogBuilder.message(R.string.__res_0x7f110896);
                duxAlertDialogBuilder.forceHideCloseIcon(true);
                duxAlertDialogBuilder.body(new StyleController() { // from class: X.03n4
                    @Override // com.bytedance.dux.dialog.alert.StyleController
                    public final void attachToDialog(DuxAlertDialog dialog) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                    }

                    @Override // com.bytedance.dux.dialog.alert.StyleController
                    public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("趣味评论", Integer.valueOf(R.drawable.__res_0x7f080781)), TuplesKt.to("好友分享", Integer.valueOf(R.drawable.__res_0x7f080780)), TuplesKt.to("点赞收藏", Integer.valueOf(R.drawable.__res_0x7f08077f))});
                        LinearLayout linearLayout = new LinearLayout(parent.getContext());
                        linearLayout.setOrientation(0);
                        linearLayout.setHorizontalGravity(1);
                        int i = 0;
                        for (Object obj : listListOf) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) obj;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03d9, linearLayout, false);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
                            if (textView != null) {
                                textView.setText((CharSequence) pair.getFirst());
                            }
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h2__res_0x7f0a37df);
                            if (imageView != null) {
                                imageView.setImageResource(((Number) pair.getSecond()).intValue());
                            }
                            linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            if (i < listListOf.size() - 1) {
                                linearLayout.addView(new Space(parent.getContext()), new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1));
                            }
                            i = i2;
                        }
                        parent.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                    }
                });
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110895, new ACListenerS252S0200000_19(function0ZV, c0vk1, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110897, new ACListenerS252S0200000_19(this, c0vk1, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0VJz
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        C0VW3 c0vw32 = C0VW3.LIZ;
                        C0VK1 c0vk12 = c0vk1;
                        c0vw32.getClass();
                        C0VW3.LIZ("exit", c0vk12);
                    }
                });
                duxAlertDialogBuilder.cancelable(true);
                duxAlertDialogBuilder.show();
                AwemeAccountStrategyService.LIZ.getClass();
                C0VW1.LIZ().LJ(new C0VWO("common_logout", "stay", strZ3, strA4, true, 16));
                return true;
            }
        }
        return true;
    }

    public final void l4(int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(i);
        }
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            C0VK3.LIZ(window2, z);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.hkp));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.hkp);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.hkp), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d038a);
        ((C0V5P) ViewModelProviders.of(this).get(C0V5P.class)).a.observe(this, new AObjectS157S0100000_19(this, 6));
        ((C0V5P) ViewModelProviders.of(this).get(C0V5P.class)).b.observe(this, new AObjectS157S0100000_19(this, 7));
        ((C0V5N) ViewModelProviders.of(this).get(C0V5N.class)).a.observe(this, new AObjectS157S0100000_19(this, 8));
        ((C0V5N) ViewModelProviders.of(this).get(C0V5N.class)).b.observe(this, new AObjectS146S0100000_6(this, 108));
        if (h4()) {
            EventBusWrapper.register(this);
        }
    }

    public final void W3(BaseAccountFlowFragment fragment, Bundle argument) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Y3(fragment, argument, true);
    }

    public final void q4(BaseAccountFlowFragment fragment, Bundle argument) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Y3(fragment, argument, false);
    }

    public final void o4(boolean z, boolean z2) {
        final FrameLayout frameLayout;
        if (!isActive()) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String panelType = null;
        if (!z) {
            int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
            int backStackEntryCount2 = supportFragmentManager.getBackStackEntryCount() - 2;
            if (backStackEntryCount2 >= 0 && backStackEntryCount2 < backStackEntryCount) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(supportFragmentManager.getBackStackEntryCount() - 2).getName());
                if ((fragmentFindFragmentByTag instanceof BaseAccountFlowFragment) && fragmentFindFragmentByTag != null) {
                    fragmentFindFragmentByTag.setUserVisibleHint(true);
                }
            }
        }
        if (z2 && supportFragmentManager.getBackStackEntryCount() > 1) {
            BaseAccountFlowFragment baseAccountFlowFragment = this.c;
            if (baseAccountFlowFragment != null) {
                panelType = baseAccountFlowFragment.getPanelType();
            }
            if (Intrinsics.areEqual(panelType, "fullscreen") && (frameLayout = (FrameLayout) _$_findCachedViewById(R.id.hkp)) != null) {
                frameLayout.setBackgroundColor(-1);
                TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0VK0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        frameLayout.setBackgroundColor(0);
                    }
                }, 500L);
            }
        }
        BaseAccountFlowFragment baseAccountFlowFragment2 = this.c;
        if (baseAccountFlowFragment2 != null) {
            baseAccountFlowFragment2.setUserVisibleHint(false);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null) {
            baseAccountFlowFragmentD4.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void Y3(BaseAccountFlowFragment baseAccountFlowFragment, Bundle bundle, boolean z) {
        int i;
        int i2;
        BaseAccountLoginFragment baseAccountLoginFragment;
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        boolean z2 = bundle.getBoolean("before_jump_finish_current", false);
        if (!bundle.getBoolean("clear_back_stack", false)) {
            if (z2 || (baseAccountFlowFragment.PV() && !z)) {
                backStackEntryCount--;
                bundle.putBoolean("before_jump_finish_current", false);
                o4(true, true);
            }
        } else {
            while (true) {
                i = backStackEntryCount - 1;
                if (backStackEntryCount <= 0) {
                    break;
                }
                o4(true, true);
                backStackEntryCount = i;
            }
            if (((Boolean) AccountRestartSMSLoginSettings.LIZ.getValue()).booleanValue()) {
                bundle.remove("clear_back_stack");
            }
            backStackEntryCount = i;
        }
        BaseAccountFlowFragment baseAccountFlowFragment2 = this.c;
        if (baseAccountFlowFragment2 != null) {
            baseAccountFlowFragment2.setUserVisibleHint(false);
        }
        this.c = baseAccountFlowFragment;
        baseAccountFlowFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (backStackEntryCount > 0) {
            if (bundle.getBoolean("open_page_without_animation", true)) {
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.__res_0x7f01005e, R.anim.slide_in_left, R.anim.__res_0x7f01005f);
            }
        } else if (backStackEntryCount == 0 && bundle.getBoolean("replace_from_start_fragment", false) && AccountLoginAnimationOptExp.LIZ()) {
            if (((Boolean) AccountLoginRemoveAnimationOptExp.LIZ.getValue()).booleanValue()) {
                i2 = 0;
            } else {
                i2 = R.anim.__res_0x7f010430;
            }
            fragmentTransactionBeginTransaction.setCustomAnimations(i2, R.anim.__res_0x7f01005e, R.anim.slide_in_left, R.anim.__res_0x7f01005f);
            bundle.remove("replace_from_start_fragment");
        }
        if (Intrinsics.areEqual(baseAccountFlowFragment.getPanelType(), "halfscreen")) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_bottom, R.anim.slide_out_bottom, R.anim.slide_in_bottom, R.anim.slide_out_bottom);
        } else if (Intrinsics.areEqual(baseAccountFlowFragment.getPanelType(), "window") && (baseAccountFlowFragment instanceof BaseAccountLoginFragment) && (baseAccountLoginFragment = (BaseAccountLoginFragment) baseAccountFlowFragment) != null && baseAccountLoginFragment.eW() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f01044f, R.anim.__res_0x7f010450, R.anim.__res_0x7f01044f, R.anim.__res_0x7f010450);
        }
        if (z) {
            fragmentTransactionBeginTransaction.add(R.id.hkp, baseAccountFlowFragment, baseAccountFlowFragment.VV());
        } else {
            fragmentTransactionBeginTransaction.replace(R.id.hkp, baseAccountFlowFragment, baseAccountFlowFragment.VV());
        }
        baseAccountFlowFragment.setUserVisibleHint(true);
        fragmentTransactionBeginTransaction.addToBackStack(baseAccountFlowFragment.VV());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
