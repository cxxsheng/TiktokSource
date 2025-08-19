package com.ss.android.ugc.aweme.choosemusic.scene;

import X.AbstractC1228950hyc;
import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0QOS;
import X.C0R63;
import X.C0R66;
import X.C1234190i74;
import X.C1344890kzc;
import X.C1882500yyj;
import X.C1DMC;
import X.C2135008Hx;
import X.C21420018lP;
import X.C2259121DNr;
import X.C2268861DkX;
import X.C2275051DuW;
import X.C305430BrO;
import X.C673800QOh;
import X.InterfaceC2258911DMw;
import Y.ACListenerS29S0200000_16;
import Y.AObjectS183S0100000_48;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPickerDiscoveryRefactor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicScene extends AbstractC2274651Dts implements C1DMC, C0GR3, C0GR4 {
    public static final Lazy<Integer> k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(72));
    public final NavigationScene a;
    public final C0GX3 b;
    public final Fragment c;
    public DmtTextView d;
    public RelativeLayout e;
    public ViewPagerBottomSheetBehavior<?> f;
    public C2259121DNr g;
    public String h;
    public String i;
    public ChooseMusicSceneViewModel j;

    public final void finish() {
        KeyboardUtils.dismissKeyboard(this.d);
        KeyboardUtils.dismissKeyboard(this.d);
        View view = getView();
        if (view != null) {
            view.setEnabled(false);
        }
        this.a.remove(this);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().step("tool_performance_open_choose_music_panel", "onResume");
    }

    public final void LLJJIJIIJIL() {
        Class<?> cls;
        Scene sceneLLJZIJLIL = this.a.LLJZIJLIL();
        ChooseMusicSceneViewModel chooseMusicSceneViewModel = null;
        if (sceneLLJZIJLIL != null) {
            cls = sceneLLJZIJLIL.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls, ChooseMusicScene.class)) {
            NavigationScene navigationScene = this.a;
            C0QOS c0qos = new C0QOS();
            C2275051DuW c2275051DuW = new C2275051DuW();
            c0qos.LIZ = c2275051DuW;
            navigationScene.LLLIILIL(new C673800QOh(c2275051DuW, c0qos.LIZIZ));
            ChooseMusicSceneViewModel chooseMusicSceneViewModel2 = this.j;
            if (chooseMusicSceneViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                chooseMusicSceneViewModel = chooseMusicSceneViewModel2;
            }
            chooseMusicSceneViewModel.Yk1();
        }
    }

    @Override // X.C1DMC
    public final InterfaceC2258911DMw LLLLLJIL() {
        FragmentManager supportFragmentManager;
        Fragment fragment = this.c;
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        ActivityResultCaller activityResultCallerFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
        if (activityResultCallerFindFragmentById instanceof ChooseMusicFragment) {
            return (InterfaceC2258911DMw) activityResultCallerFindFragmentById;
        }
        "no SearchHost".toString();
        throw new IllegalStateException("no SearchHost");
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        IAVPerformance iAVPerformanceProvideAVPerformance = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        iAVPerformanceProvideAVPerformance.pause(activityRequireActivity, "music_select", this.h, this.i);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        FragmentManager supportFragmentManager;
        super.onDestroyView();
        IAVPerformance iAVPerformanceProvideAVPerformance = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        iAVPerformanceProvideAVPerformance.leave(activityRequireActivity, "music_select");
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.f;
        if (viewPagerBottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            viewPagerBottomSheetBehavior = null;
        }
        C2259121DNr c2259121DNr = this.g;
        if (c2259121DNr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehaviorCallback");
            viewPagerBottomSheetBehavior.getClass();
        } else {
            ((ArrayList) viewPagerBottomSheetBehavior.q).remove(c2259121DNr);
        }
        KeyboardUtils.dismissKeyboard(this.d);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            c0gx3.X(this);
            c0gx3.LJJIJIIJIL(this);
        } else {
            C0GX3 c0gx32 = this.b;
            if (c0gx32 != null) {
                c0gx32.X(this);
            }
            C0GX3 c0gx33 = this.b;
            if (c0gx33 != null) {
                c0gx33.LJJIJIIJIL(this);
            }
        }
        Fragment fragment = this.c;
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            Activity activityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            supportFragmentManager = ((FragmentActivity) activityRequireActivity2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.ixt);
        if (fragmentFindFragmentById != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
        }
        Fragment fragmentFindFragmentById2 = supportFragmentManager.findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById2 != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById2);
        }
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0hyc, X.1DNr] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        Serializable serializable;
        FragmentManager supportFragmentManager;
        ViewTreeObserver viewTreeObserver;
        View viewFindViewById;
        int iLIZIZ;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(ChooseMusicRequest.class.getName());
        } else {
            serializable = null;
        }
        final ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) serializable;
        if (chooseMusicRequest != null) {
            this.h = chooseMusicRequest.getCreationId();
            this.i = chooseMusicRequest.getShootWay();
            Fragment fragment = this.c;
            if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
            ChooseMusicFragment chooseMusicFragment = new ChooseMusicFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(ChooseMusicRequest.class.getName(), chooseMusicRequest);
            chooseMusicFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.hkp, chooseMusicFragment);
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.tv_title);
            this.d = dmtTextView;
            if (dmtTextView != null) {
                dmtTextView.setFontType(FontName.BOLD);
            }
            this.e = (RelativeLayout) findViewById(R.id.title_bar);
            View viewFindViewById2 = findViewById(R.id.space);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setMinimumHeight(ScreenUtils.getStatusBarHeight());
            }
            if (!C1344890kzc.LIZ() && (viewFindViewById = findViewById(R.id.h5h)) != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams != null) {
                    if (MusicPickerDiscoveryRefactor.LIZ()) {
                        iLIZIZ = 0;
                    } else {
                        Context context = viewFindViewById.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iLIZIZ = (C305430BrO.LIZIZ(context) / 10) - ScreenUtils.getStatusBarHeight();
                    }
                    layoutParams.height = iLIZIZ;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                viewFindViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS29S0200000_16(this, chooseMusicRequest, 32));
            }
            ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(findViewById(R.id.ivt));
            Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
            this.f = viewPagerBottomSheetBehaviorFrom;
            ?? r0 = new AbstractC1228950hyc() { // from class: X.1DNr
                @Override // X.AbstractC1228950hyc
                public final void LIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.AbstractC1228950hyc
                public final void LIZIZ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.a.LLJJIJIIJIL();
                        this.a.LLJJIJIL(chooseMusicRequest, "slide");
                    }
                }
            };
            this.g = r0;
            viewPagerBottomSheetBehaviorFrom.LJFF(r0);
            viewPagerBottomSheetBehaviorFrom.setHideable(true);
            viewPagerBottomSheetBehaviorFrom.setPeekHeight(ScreenUtils.getScreenHeight(requireActivity()) + ScreenUtils.getNavigationBarHeight(requireActivity()));
            View viewFindViewById3 = findViewById(R.id.back_btn);
            if (viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS29S0200000_16(this, chooseMusicRequest, 33));
            }
            Activity activityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ChooseMusicDataModel chooseMusicDataModelLIZIZ = C21420018lP.LIZIZ((FragmentActivity) activityRequireActivity2, this);
            ((LiveData) chooseMusicDataModelLIZIZ.B.getValue()).observe(this, new AObjectS183S0100000_48(this, 15));
            chooseMusicDataModelLIZIZ.fl1().observe(this, new C1882500yyj(new ALambdaS900S0100000_16(this, 226)));
            chooseMusicDataModelLIZIZ.jl1().observe(this, new C1882500yyj(new ALambdaS932S0100000_48(this, 69)));
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0zd8
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    View view = this.a.getView();
                    if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            View view = getView();
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, onPreDrawListener);
                return;
            }
            return;
        }
        finish();
    }

    public final void LLJJIJIL(ChooseMusicRequest chooseMusicRequest, String str) {
        C1234190i74.LIZ.LJFF().LJII(chooseMusicRequest.getCreationId(), chooseMusicRequest.getContentType(), chooseMusicRequest.getContentSource(), chooseMusicRequest.getShootWay(), chooseMusicRequest.getEnterFrom(), str);
    }

    @Override // X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        FragmentManager supportFragmentManager;
        Serializable serializable;
        if (i != 4) {
            return false;
        }
        Fragment fragment = this.c;
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById instanceof NewMusicDiscoveryFragment) {
            supportFragmentManager.popBackStack();
            return true;
        }
        if (fragmentFindFragmentById instanceof ChooseMusicFragment) {
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
                View viewFindViewById = findViewById(R.id.back_btn);
                if (viewFindViewById != null) {
                    viewFindViewById.performClick();
                }
            } else {
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = ((ChooseMusicFragment) fragmentFindFragmentById).B;
                if (searchMusicIntermediateWrapper != null) {
                    searchMusicIntermediateWrapper.LIZ();
                    return true;
                }
            }
            return true;
        }
        finish();
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(ChooseMusicRequest.class.getName());
        } else {
            serializable = null;
        }
        ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) serializable;
        if (chooseMusicRequest != null) {
            LLJJIJIL(chooseMusicRequest, "click_back_key");
        }
        return true;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    public ChooseMusicScene(NavigationScene mNavigationScene, C0GX3 c0gx3, Fragment fragment) {
        Intrinsics.checkNotNullParameter(mNavigationScene, "mNavigationScene");
        this.a = mNavigationScene;
        this.b = c0gx3;
        this.c = fragment;
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        FragmentManager supportFragmentManager;
        String stringExtra;
        MusicPassThroughResult musicPassThroughResult;
        MusicBuzModel selectMusic;
        if (i == 10086) {
            if (i2 == -1 && intent != null) {
                Serializable serializableExtra = intent.getSerializableExtra(MusicPassThroughResult.class.getName());
                if ((serializableExtra instanceof MusicPassThroughResult) && (selectMusic = (musicPassThroughResult = (MusicPassThroughResult) serializableExtra).getSelectMusic()) != null) {
                    ChooseMusicDResult chooseMusicDResult = new ChooseMusicDResult();
                    chooseMusicDResult.setSelectMusic(selectMusic);
                    chooseMusicDResult.setStartTime(musicPassThroughResult.getStartTime());
                    chooseMusicDResult.setMusicOrigin(musicPassThroughResult.getMusicOrigin());
                    ChooseMusicSceneViewModel chooseMusicSceneViewModel = this.j;
                    if (chooseMusicSceneViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        chooseMusicSceneViewModel = null;
                    }
                    chooseMusicSceneViewModel.a = chooseMusicDResult;
                    View view = getView();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    LLJJIJIIJIL();
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i == 2201 && i2 == -1) {
            Fragment fragment = this.c;
            if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
            if ((fragmentFindFragmentById instanceof ChooseMusicFragment) && intent != null && (stringExtra = intent.getStringExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null) {
                ((ChooseMusicFragment) fragmentFindFragmentById).vV(stringExtra);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideAVPerformance().step("tool_performance_open_choose_music_panel", "choose_music_onCreate");
        IAVPerformance iAVPerformanceProvideAVPerformance = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideAVPerformance();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        iAVPerformanceProvideAVPerformance.enter(activityRequireActivity, "music_select");
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            c0gx3.LLIIZ(this);
            c0gx3.LJL(this);
        } else {
            C0GX3 c0gx32 = this.b;
            if (c0gx32 != null) {
                c0gx32.LLIIZ(this);
            }
            C0GX3 c0gx33 = this.b;
            if (c0gx33 != null) {
                c0gx33.LJJLIL(this);
            }
        }
        Activity activityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.j = (ChooseMusicSceneViewModel) C0R63.LIZLLL(this, (FragmentActivity) activityRequireActivity2, null).get(ChooseMusicSceneViewModel.class);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d00df, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final class Companion {
        public static void LIZ(FragmentActivity activity, ViewGroup rootView, Object navigationScene, C0GX3 c0gx3, Fragment fragment, Bundle bundle, Function2 resultCallback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            NavigationScene navigationScene2 = (NavigationScene) navigationScene;
            ChooseMusicScene chooseMusicScene = new ChooseMusicScene(navigationScene2, c0gx3, fragment);
            chooseMusicScene.setArguments(bundle);
            chooseMusicScene.disableSupportRestore();
            ChooseMusicSceneViewModel chooseMusicSceneViewModel = (ChooseMusicSceneViewModel) C0R63.LIZ(rootView, activity, null).get(ChooseMusicSceneViewModel.class);
            C2268861DkX c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZJ = new C2135008Hx(AFLambdaS346S0000000_48.get$arr$(73), new ALambdaS860S0100000_29(chooseMusicSceneViewModel, 148));
            c2268861DkX.LIZ = true;
            navigationScene2.LLLILZLLLI(chooseMusicScene, c2268861DkX.LIZ());
            LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(rootView, activity);
            ((LiveData) chooseMusicSceneViewModel.b.getValue()).observe(lifecycleOwnerLIZLLL, new C1882500yyj(new ALambdaS252S0300000_29(chooseMusicSceneViewModel, (ChooseMusicSceneViewModel) lifecycleOwnerLIZLLL, (LifecycleOwner) resultCallback, (Function2<? super Integer, ? super Intent, Unit>) 1)));
        }
    }
}
