package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide;

import X.AbstractC1445805eX;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1455105g2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.TeenNewUserIntroPageActivity;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingRespV2;
import com.ss.android.ugc.aweme.compliance.protection.viewmodel.api.TeenNewUserOutApi;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS156S1200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenNewUserIntroPageActivity extends C0XE4 {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0a36;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        hide();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_right, R.anim.slide_in_right, R.anim.slide_out_right);
        C1455105g2 c1455105g2 = new C1455105g2();
        X3(c1455105g2);
        fragmentTransactionBeginTransaction.add(R.id.ith, c1455105g2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getWindowToken(), 0);
    }

    public final void hide() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.hide(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee83.gu.TeenNewUserIntroPageActivity", "com_ss_android_ugc_aweme_compliance_protection_teenintropage_guide_TeenNewUserIntroPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tee83.gu.TeenNewUserIntroPageActivity", "com_ss_android_ugc_aweme_compliance_protection_teenintropage_guide_TeenNewUserIntroPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getFragments().size() > 1) {
            Fragment fragment = getSupportFragmentManager().getFragments().get(getSupportFragmentManager().getFragments().size() - 2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.show(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Fragment fragment2 = (Fragment) CollectionsKt___CollectionsKt.last((List) fragments);
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_right, R.anim.slide_in_right, R.anim.slide_out_right);
            fragmentTransactionBeginTransaction2.remove(fragment2);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            return;
        }
        super.onBackPressed();
    }

    public final void X3(AmeBaseFragment ameBaseFragment) {
        Intrinsics.checkNotNullParameter(ameBaseFragment, "<this>");
        Bundle bundle = new Bundle();
        bundle.putBoolean("from_reset", this.a);
        ameBaseFragment.setArguments(bundle);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenNewUserIntroPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.init();
        this.a = getIntent().getBooleanExtra("from_reset", false);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        TeenNewUserPasswordV3Fragment teenNewUserPasswordV3Fragment = new TeenNewUserPasswordV3Fragment();
        X3(teenNewUserPasswordV3Fragment);
        fragmentTransactionBeginTransaction.replace(R.id.ith, teenNewUserPasswordV3Fragment);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenNewUserIntroPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(final TeenNewUserIntroPageActivity teenNewUserIntroPageActivity, String str, String str2, Integer num, Function0 function0, Function0 function02, Function0 function03, String str3, final TokenEnum token, int i) {
        Integer num2;
        final String tag = str3;
        final Function0 function04 = function02;
        final Function0 function05 = function0;
        final Function0 function06 = null;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = -1;
        } else {
            num2 = null;
        }
        if ((i & 16) != 0) {
            function05 = null;
        }
        if ((i & 32) != 0) {
            function04 = null;
        }
        if ((i & 64) == 0) {
            function06 = function03;
        }
        if ((i & 128) != 0) {
            tag = "";
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(token, "token");
        Lazy lazy = TeenNewUserOutApi.LIZ;
        TeenNewUserOutApi.LIZ().enterMode(str, str2, num, num2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1445805eX<MinorSettingRespV2>() { // from class: X.05gJ
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function0<Unit> function07 = function06;
                if (function07 != null) {
                    function07.invoke();
                }
                try {
                    if (e instanceof ApiServerException) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        TeenNewUserIntroPageActivity teenNewUserIntroPageActivity2 = teenNewUserIntroPageActivity;
                        String errorMsg = ((ApiServerException) e).getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "网络错误，请重试";
                        }
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, teenNewUserIntroPageActivity2, errorMsg, null, null, 0, false, null, false, 252, null);
                        return;
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, teenNewUserIntroPageActivity, "网络错误，请重试", null, null, 0, false, null, false, 252, null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee83.gu.TeenNewUserIntroPageActivity$enter$1", "oer", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                Integer numLJJLIIIJLJLI;
                MinorSettingRespV2 t2 = (MinorSettingRespV2) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                Function0<Unit> function07 = function05;
                if (function07 != null) {
                    function07.invoke();
                }
                if (t2.status_code == 0 && (numLJJLIIIJLJLI = t2.LJJLIIIJLJLI()) != null && numLJJLIIIJLJLI.intValue() == 0) {
                    Function0<Unit> function08 = function04;
                    if (function08 != null) {
                        function08.invoke();
                    }
                    Lazy lazy2 = TeenageEERefactorExp.LIZ;
                    TeenageEERefactorExp.LIZ(new ALambdaS156S1200000_28(teenNewUserIntroPageActivity, token, tag, 1), new ALambdaS156S1200000_28(teenNewUserIntroPageActivity, token, tag, 2));
                    teenNewUserIntroPageActivity.finish();
                    return;
                }
                try {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, teenNewUserIntroPageActivity, t2.status_msg, null, null, 0, false, null, false, 252, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.gu.TeenNewUserIntroPageActivity$enter$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
