package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C06SA;
import X.C0FY2;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1847060y3Z;
import X.InterfaceC398260Fcj;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupSettingsFragmentContainerActivity extends C0FY2 implements C06SA, InterfaceC398260Fcj {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(214));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 216));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_information";
    }

    @Override // X.C0FY2
    public final IMBaseFragment Y3() {
        return (IMBaseFragment) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0FY2
    public final void X3() {
        IMBaseFragment iMBaseFragment;
        IMBaseFragment iMBaseFragmentY3 = Y3();
        if (iMBaseFragmentY3 != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            String fragmentTag = iMBaseFragmentY3.getFragmentTag();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(fragmentTag);
            if ((fragmentFindFragmentByTag instanceof IMBaseFragment) && (iMBaseFragment = (IMBaseFragment) fragmentFindFragmentByTag) != null) {
                iMBaseFragmentY3 = iMBaseFragment;
            }
            iMBaseFragmentY3.setArguments(Z3());
            iMBaseFragmentY3.e = this;
            if (iMBaseFragmentY3.isAdded()) {
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.gif, iMBaseFragmentY3, fragmentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // X.C0FY2
    public final Bundle Z3() {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "fragment_args");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSettingsFragmentContainerActivity initFragmentArguments: ");
        sb.append(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
            return new Bundle();
        }
        return bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
    }

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupSettingsFragmentContainerActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupSettingsFragmentContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupSettingsFragmentContainerActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupSettingsFragmentContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(((Number) this.e.getValue()).intValue());
        immersionBarWith.navigationBarColor(((Number) this.e.getValue()).intValue());
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS184S1100000_8(this, name, 6));
    }

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = GroupSettingsFragmentContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        findViewById(R.id.gif).setBackgroundResource(((Number) this.e.getValue()).intValue());
    }

    @Override // X.C06SA
    public final void x(int i, Object obj) {
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupSettingsFragmentContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
