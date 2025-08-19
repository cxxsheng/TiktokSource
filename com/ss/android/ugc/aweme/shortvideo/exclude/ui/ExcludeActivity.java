package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.C0RZT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1403605Up;
import X.C414760G7z;
import X.C706770RhA;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS149S0100000_9;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeActivity;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExcludeActivity extends AppCompatActivity {
    public static final /* synthetic */ int j = 0;
    public C1403605Up b;
    public ExcludeListFragment c;
    public ExcludeSearchFragment d;
    public Map<Integer, View> a = new LinkedHashMap();
    public final List<User> e = new ArrayList();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 221));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 223));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 222));
    public final CompositeDisposable i = new CompositeDisposable();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.i.dispose();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.exc7.ui.ExcludeActivity", "com_ss_android_ugc_aweme_shortvideo_exclude_ui_ExcludeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.exc7.ui.ExcludeActivity", "com_ss_android_ugc_aweme_shortvideo_exclude_ui_ExcludeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        ExcludeListFragment excludeListFragment;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("list_fragment");
        C1403605Up c1403605Up = null;
        if (!(fragmentFindFragmentByTag instanceof ExcludeListFragment) || (excludeListFragment = (ExcludeListFragment) fragmentFindFragmentByTag) == null) {
            String str = (String) this.f.getValue();
            excludeListFragment = new ExcludeListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("extra_aweme_id", str);
            excludeListFragment.setArguments(bundle);
        }
        this.c = excludeListFragment;
        X3(excludeListFragment, "list_fragment");
        C1403605Up c1403605Up2 = this.b;
        if (c1403605Up2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
        } else {
            c1403605Up = c1403605Up2;
        }
        c1403605Up.b.setValue("list_fragment");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ExcludeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f8);
        C1403605Up c1403605Up = (C1403605Up) ViewModelProviders.of(this).get(C1403605Up.class);
        this.b = c1403605Up;
        C1403605Up c1403605Up2 = null;
        if (c1403605Up == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up = null;
        }
        c1403605Up.d.observe(this, new AObjectS149S0100000_9(this, 12));
        C1403605Up c1403605Up3 = this.b;
        if (c1403605Up3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up3 = null;
        }
        c1403605Up3.c.observe(this, new AObjectS149S0100000_9(this, 13));
        C1403605Up c1403605Up4 = this.b;
        if (c1403605Up4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up4 = null;
        }
        c1403605Up4.g.observe(this, new AObjectS149S0100000_9(this, 14));
        C1403605Up c1403605Up5 = this.b;
        if (c1403605Up5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up5 = null;
        }
        c1403605Up5.h.observe(this, new AObjectS149S0100000_9(this, 15));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Main5Activity: mExcludeViewModel is ");
        C1403605Up c1403605Up6 = this.b;
        if (c1403605Up6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up6 = null;
        }
        sb.append(c1403605Up6);
        StringBuilderCache.release(sb);
        W3();
        ((SearchHeadListView) _$_findCachedViewById(R.id.w98)).setOnSearchKeywordChangeListener(new ALambdaS893S0100000_9(this, 530));
        ((SearchHeadListView) _$_findCachedViewById(R.id.w98)).setOnAvatarClickListener(new ALambdaS886S0100000_2(this, 354));
        ((SearchHeadListView) _$_findCachedViewById(R.id.w98)).setOnDelKeyClickListener(new ALambdaS833S0100000_2(this, 403));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 3930));
        _$_findCachedViewById(R.id.space).setMinimumHeight(C0RZT.LIZ(this));
        BottomSheetBehaviorWithStatusView bottomSheetBehaviorWithStatusView = new BottomSheetBehaviorWithStatusView();
        bottomSheetBehaviorWithStatusView.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0Gap
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    ExcludeActivity excludeActivity = this.LIZ;
                    excludeActivity.finish();
                    excludeActivity.overridePendingTransition(0, 0);
                }
            }
        });
        bottomSheetBehaviorWithStatusView.setHideable(true);
        bottomSheetBehaviorWithStatusView.setPeekHeight(ScreenUtils.getScreenHeight(this) + C706770RhA.LJFF(this));
        bottomSheetBehaviorWithStatusView.setSkipCollapsed(true);
        bottomSheetBehaviorWithStatusView.setState(3);
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.ehu).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(bottomSheetBehaviorWithStatusView);
        List<? extends User> list = C414760G7z.LIZ;
        C414760G7z.LIZ = null;
        if (list != null) {
            for (Object obj : list) {
                if (obj != null) {
                    ((ArrayList) this.e).add(obj);
                }
            }
        }
        C1403605Up c1403605Up7 = this.b;
        if (c1403605Up7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
        } else {
            c1403605Up2 = c1403605Up7;
        }
        List<User> list2 = this.e;
        ((ArrayList) c1403605Up2.a).clear();
        if (list2 != null) {
            ((ArrayList) c1403605Up2.a).addAll(list2);
        }
        c1403605Up2.c.setValue(c1403605Up2.a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ExcludeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(Fragment fragment, String str) {
        ExcludeListFragment excludeListFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.fade_in, R.anim.__res_0x7f01048f);
        if (Intrinsics.areEqual(str, "list_fragment")) {
            ExcludeSearchFragment excludeSearchFragment = this.d;
            if (excludeSearchFragment != null) {
                fragmentTransactionBeginTransaction.hide(excludeSearchFragment);
            }
        } else if (Intrinsics.areEqual(str, "search_fragment") && (excludeListFragment = this.c) != null) {
            fragmentTransactionBeginTransaction.hide(excludeListFragment);
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }
}
