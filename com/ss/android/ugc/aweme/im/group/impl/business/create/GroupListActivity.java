package com.ss.android.ugc.aweme.im.group.impl.business.create;

import X.AbstractActivityC1297010jkO;
import X.C1228070hxC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754270vdu;
import X.C1839270xr0;
import X.C1842280xvr;
import X.InterfaceC1837500xo9;
import X.InterfaceC1840010xsC;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GroupListActivity extends AbstractActivityC1297010jkO {
    public static Callback<RelationPanelData> d;
    public static Callback<C1842280xvr> e;
    public static IImShareCallback f;
    public static InterfaceC1840010xsC g;
    public static SharePackage h;
    public Fragment a;
    public EnterRelationParams b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(357));

    public final InterfaceC1837500xo9 X3() {
        return (InterfaceC1837500xo9) this.c.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!X3().LJFF(this.a)) {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        EnterRelationParams enterRelationParams = this.b;
        if (enterRelationParams != null) {
            if (enterRelationParams.f10894Y == 0) {
                overridePendingTransition(0, 0);
            } else {
                if (enterRelationParams.f10894Y != 1) {
                    return;
                }
                getWindow().setExitTransition(null);
                overridePendingTransition(0, R.anim.__res_0x7f0101b8);
            }
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.cre44.gro57", "com_ss_android_ugc_aweme_im_group_impl_business_create_GroupListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.cre44.gro57", "com_ss_android_ugc_aweme_im_group_impl_business_create_GroupListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EnterRelationParams enterRelationParams;
        int i;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C1839270xr0.LIZIZ.LJIL()) {
            getIntent().setExtrasClassLoader(getClass().getClassLoader());
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            enterRelationParams = (EnterRelationParams) extras.getParcelable("key_enter_relation_select_params");
        } else {
            enterRelationParams = null;
        }
        this.b = enterRelationParams;
        SharePackage sharePackage = h;
        if (sharePackage != null && enterRelationParams != null) {
            enterRelationParams.b = sharePackage;
        }
        if (enterRelationParams != null && enterRelationParams.f10894Y >= 0) {
            setTheme(R.style.__res_0x7f1201a8);
        }
        super.onCreate(bundle);
        LayoutInflater layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(this);
        if (layoutInflaterLIZ != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, layoutInflaterLIZ.inflate(R.layout.__res_0x7f0d1646, (ViewGroup) null));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1646);
        }
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        EnterRelationParams enterRelationParams2 = this.b;
        if (enterRelationParams2 != null) {
            if (enterRelationParams2.f10894Y == 0) {
                overridePendingTransition(0, 0);
            } else if (enterRelationParams2.f10894Y == 1) {
                getWindow().setEnterTransition(null);
                overridePendingTransition(R.anim.__res_0x7f0101b7, 0);
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GROUP_FRAGMENT_TAG");
        if (fragmentFindFragmentByTag == null) {
            EnterRelationParams enterRelationParams3 = this.b;
            if (enterRelationParams3 != null) {
                i = enterRelationParams3.d;
            } else {
                i = 15;
            }
            fragmentFindFragmentByTag = X3().LIZLLL(i, this.b);
        }
        this.a = fragmentFindFragmentByTag;
        if (X3().LIZIZ(this.a)) {
            X3().LJ(this.a, d);
            X3().LIZJ(this.a, e);
        }
        if (X3().LJI(this.a)) {
            X3().LIZ(this.a, e);
        }
        Fragment fragment = this.a;
        if (fragment != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("key_enter_relation_select_params", this.b);
            fragment.setArguments(bundle2);
            fragmentTransactionBeginTransaction.replace(R.id.gif, fragment, "GROUP_FRAGMENT_TAG");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        EnterRelationParams enterRelationParams4 = this.b;
        if (enterRelationParams4 != null && enterRelationParams4.f10894Y >= 0) {
            C1228070hxC.LIZ(this);
            findViewById(R.id.root_view).setBackground(null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        Fragment fragment = this.a;
        if (fragment != null) {
            fragment.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
