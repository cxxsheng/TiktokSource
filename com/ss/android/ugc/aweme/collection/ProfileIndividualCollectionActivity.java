package com.ss.android.ugc.aweme.collection;

import X.C00D1;
import X.C083800Cz;
import X.C10O2;
import X.C10O3;
import X.C10OQ;
import X.C10P5;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19269610Kd;
import X.C19274310Ly;
import X.C19279610Nz;
import X.C508340Jpt;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.experiment.IndividualCollectionFragmentExp;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabClassificationFragment;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class ProfileIndividualCollectionActivity extends AmeSSActivity {
    public static final /* synthetic */ int g = 0;
    public Fragment a;
    public NormalTitleBar b;
    public String c;
    public String d;
    public int e = -1;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        setResult(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        boolean z = C00D1.LIZ;
        if (C00D1.LIZ) {
            ImmersionBar.with(this).destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ActivityStack.getPreviousActivity() == null) {
                SmartRouter.buildRoute(this, "aweme://land_tab?tabid=homepage_hot").open();
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        CollectTabParentFragment collectTabParentFragment;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (C19274310Ly.LIZ()) {
            Fragment fragment = this.a;
            if ((fragment instanceof CollectTabParentFragment) && (collectTabParentFragment = (CollectTabParentFragment) fragment) != null) {
                collectTabParentFragment.V0(true, IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.color.__res_0x7f060004);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(iIntValue);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void X3() {
        DmtTextView titleView;
        DmtTextView titleView2;
        DmtTextView titleView3;
        if (C19269610Kd.LIZJ()) {
            Drawable drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f085084);
            int iDp2px = DuxUnitExtensionKt.dp2px(16);
            if (drawable != null) {
                drawable.setBounds(0, 0, iDp2px, iDp2px);
            }
            NormalTitleBar normalTitleBar = this.b;
            if (normalTitleBar != null && (titleView3 = normalTitleBar.getTitleView()) != null) {
                titleView3.setCompoundDrawables(null, null, drawable, null);
            }
            NormalTitleBar normalTitleBar2 = this.b;
            if (normalTitleBar2 != null && (titleView2 = normalTitleBar2.getTitleView()) != null) {
                titleView2.setCompoundDrawablePadding(DuxUnitExtensionKt.dp2px(4));
                return;
            }
            return;
        }
        NormalTitleBar normalTitleBar3 = this.b;
        if (normalTitleBar3 == null || (titleView = normalTitleBar3.getTitleView()) == null) {
            return;
        }
        titleView.setCompoundDrawables(null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        CollectTabParentFragment collectTabParentFragment;
        super.onStop();
        if (C19274310Ly.LIZ()) {
            Fragment fragment = this.a;
            if ((fragment instanceof CollectTabParentFragment) && (collectTabParentFragment = (CollectTabParentFragment) fragment) != null) {
                collectTabParentFragment.V0(false, IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE);
            }
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col1.ProfileIndividualCollectionActivity", "com_ss_android_ugc_aweme_collection_ProfileIndividualCollectionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.col1.ProfileIndividualCollectionActivity", "com_ss_android_ugc_aweme_collection_ProfileIndividualCollectionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectOpenEvent(C19279610Nz bean) {
        CollectTabParentFragment collectTabParentFragment;
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (C19274310Ly.LIZ() && bean.LIZ == 16) {
            if (bean.LIZJ) {
                X3();
            }
            if (bean.LIZIZ) {
                Fragment fragment = this.a;
                if ((fragment instanceof CollectTabParentFragment) && (collectTabParentFragment = (CollectTabParentFragment) fragment) != null) {
                    collectTabParentFragment.TV();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        int intExtra;
        boolean booleanExtra;
        boolean z;
        Unit unit;
        boolean booleanExtra2;
        T t2;
        ImageView startBtn;
        ImageView endBtn;
        CollectTabParentFragment collectTabParentFragment;
        C10OQ c10oqJV;
        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData;
        boolean booleanExtra3;
        String name = ProfileIndividualCollectionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2b3c);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.c = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("tab_name");
        } else {
            stringExtra2 = null;
        }
        this.d = stringExtra2;
        Intent intent3 = getIntent();
        int intExtra2 = -1;
        if (intent3 != null) {
            intExtra = intent3.getIntExtra("collection_sub_tab_id", -1);
        } else {
            intExtra = -1;
        }
        this.e = intExtra;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            booleanExtra = intent4.getBooleanExtra("use_pager_style", false);
        } else {
            booleanExtra = false;
        }
        this.f = booleanExtra;
        Intent intent5 = getIntent();
        if (intent5 != null) {
            intent5.getStringExtra("pre_tab_name");
        }
        String str = this.c;
        MyCollectionWidgetAction.f.getClass();
        if (Intrinsics.areEqual(str, MyCollectionWidgetAction.g.getValue())) {
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            ProfileCollectWidgetManager.LIZJ();
        }
        if (((Number) IndividualCollectionFragmentExp.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("collection_fragment");
                if (fragmentFindFragmentByTag != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitNow();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col1.ProfileIndividualCollectionActivity", "infr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (C10O2.LIZIZ) {
            Fragment fragmentFindFragmentByTag2 = getSupportFragmentManager().findFragmentByTag("collection_fragment");
            Fragment fragment = fragmentFindFragmentByTag2;
            if (fragmentFindFragmentByTag2 == null) {
                CollectTabClassificationFragment collectTabClassificationFragment = new CollectTabClassificationFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("use_pager_style", true);
                collectTabClassificationFragment.setArguments(bundle2);
                C10P5 c10p5 = new C10P5();
                c10p5.LIZ = true;
                c10p5.LJ = true;
                c10p5.LJIIL = this.c;
                c10p5.LIZLLL = this.d;
                c10p5.LIZIZ = AccountProxyService.userService().getCurUser();
                Bundle bundle3 = new Bundle();
                if (this.e > 0) {
                    bundle3.putBoolean("collection_to_sub_tab", true);
                    bundle3.putInt("collection_sub_tab_id", this.e);
                }
                Intent intent6 = getIntent();
                if (intent6 != null) {
                    intExtra2 = intent6.getIntExtra("collect_dot_landing_tab", -1);
                }
                bundle3.putInt("collect_dot_landing_tab", intExtra2);
                Intent intent7 = getIntent();
                if (intent7 != null) {
                    booleanExtra3 = intent7.getBooleanExtra("collection_to_folder_sub_tab", false);
                } else {
                    booleanExtra3 = false;
                }
                bundle3.putBoolean("collection_to_folder_sub_tab", booleanExtra3);
                c10p5.LJI = bundle3;
                c10p5.LJIJI = new C10O3() { // from class: X.10O0
                };
                collectTabClassificationFragment.vV(c10p5, true, 16);
                fragment = collectTabClassificationFragment;
            }
            this.a = fragment;
        } else {
            Fragment fragmentFindFragmentByTag3 = getSupportFragmentManager().findFragmentByTag("collection_fragment");
            Fragment fragment2 = fragmentFindFragmentByTag3;
            if (fragmentFindFragmentByTag3 == null) {
                CollectTabParentFragment collectTabParentFragment2 = new CollectTabParentFragment();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("use_pager_style", this.f);
                collectTabParentFragment2.setArguments(bundle4);
                C10P5 c10p52 = new C10P5();
                c10p52.LIZ = true;
                c10p52.LJ = true;
                c10p52.LJIIL = this.c;
                c10p52.LIZLLL = this.d;
                c10p52.LIZIZ = AccountProxyService.userService().getCurUser();
                Bundle bundle5 = new Bundle();
                if (this.e > 0) {
                    bundle5.putBoolean("collection_to_sub_tab", true);
                    bundle5.putInt("collection_sub_tab_id", this.e);
                }
                Intent intent8 = getIntent();
                if (intent8 != null) {
                    intExtra2 = intent8.getIntExtra("collect_dot_landing_tab", -1);
                }
                bundle5.putInt("collect_dot_landing_tab", intExtra2);
                Intent intent9 = getIntent();
                if (intent9 != null) {
                    booleanExtra2 = intent9.getBooleanExtra("collection_to_folder_sub_tab", false);
                } else {
                    booleanExtra2 = false;
                }
                bundle5.putBoolean("collection_to_folder_sub_tab", booleanExtra2);
                c10p52.LJI = bundle5;
                c10p52.LJIJI = new C10O3() { // from class: X.10O1
                };
                collectTabParentFragment2.vV(c10p52, true, 16);
                collectTabParentFragment2.V0(true, IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE);
                fragment2 = collectTabParentFragment2;
            }
            this.a = fragment2;
        }
        Fragment fragment3 = this.a;
        if (fragment3 != null && !fragment3.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.hkp, fragment3, "collection_fragment");
            fragmentTransactionBeginTransaction2.commit();
        }
        if (C083800Cz.LIZ) {
            Fragment fragment4 = this.a;
            if ((fragment4 instanceof CollectTabParentFragment) && (collectTabParentFragment = (CollectTabParentFragment) fragment4) != null && (c10oqJV = collectTabParentFragment.JV()) != null && (mutableLiveData = c10oqJV.LIZJ) != null) {
                mutableLiveData.observe(this, new C508340Jpt(new ALambdaS922S0100000_38(this, 211)));
            }
        }
        NormalTitleBar normalTitleBar = (NormalTitleBar) findViewById(R.id.d7z);
        this.b = normalTitleBar;
        if (normalTitleBar != null) {
            normalTitleBar.setVisibility(0);
        }
        NormalTitleBar normalTitleBar2 = this.b;
        if (normalTitleBar2 != null && (endBtn = normalTitleBar2.getEndBtn()) != null) {
            endBtn.setVisibility(8);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004);
            NormalTitleBar normalTitleBar3 = this.b;
            if (normalTitleBar3 != null) {
                normalTitleBar3.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            View viewFindViewById = findViewById(android.R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.10Hg
                {
                    super(800L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    if (ActivityStack.getPreviousActivity() == null) {
                        SmartRouter.buildRoute(this.a, "aweme://land_tab?tabid=homepage_hot").open();
                    }
                    this.a.finish();
                }
            };
            X3();
            NormalTitleBar normalTitleBar4 = this.b;
            if (normalTitleBar4 != null && (startBtn = normalTitleBar4.getStartBtn()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, debounceOnClickListener);
                t2 = Unit.INSTANCE;
            } else {
                t2 = 0;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b48102", (String) null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileIndividualCollectionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
