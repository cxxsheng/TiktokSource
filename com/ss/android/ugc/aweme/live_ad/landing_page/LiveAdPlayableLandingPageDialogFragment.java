package com.ss.android.ugc.aweme.live_ad.landing_page;

import X.C0BUN;
import X.C1552700qOn;
import X.C19EV;
import X.C19EY;
import X.C19FI;
import X.C19FW;
import X.C19HM;
import X.C19HN;
import X.C19HO;
import X.C21546919Ea;
import X.C928880aAd;
import X.InterfaceC1552830qP0;
import X.InterfaceC1566460qkz;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS198S0100000_13;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.live_ad.common.view.LiveAdLandingPageDialog;
import com.ss.android.ugc.aweme.live_ad.common.view.LiveAdPlayableConstraintLayout;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveAdPlayableLandingPageDialogFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes40.dex */
public final class LiveAdPlayableLandingPageDialogFragment extends BottomSheetDialogFragment implements C19FW, SceneInterface {
    public static final C19HN Companion = new Object() { // from class: X.19HN
    };
    public C19HO callback;
    public C19EV liveWindowSessionHolder;
    public BottomSheetBehavior<View> mBehavior;
    public LiveAdLandingPageDialog mDialog;
    public InterfaceC1566460qkz mRifleFragment;
    public LiveAdPlayableConstraintLayout mRootView;
    public final Lazy mTitleBarView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 408));
    public final Lazy mTitleView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 409));
    public final Lazy mCollapseView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 407));
    public final Lazy mWebViewContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 410));
    public final Lazy bgWithRadius$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 406));
    public final Lazy bgWithoutRadius$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(712));
    public int currentBottomSheetBehaviorState = 4;

    public final C19HO getCallback() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live_ad/landing_page/LiveAdPlayableLandingPageDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveAdPlayableLandingPageDialogFragment";
    }

    public final void setCallback(C19HO c19ho) {
    }

    public void show() {
    }

    public void dismissPage() {
        dismissAllowingStateLoss();
    }

    public Bundle getParams() {
        return getArguments();
    }

    private final GradientDrawable getBgWithRadius() {
        return (GradientDrawable) this.bgWithRadius$delegate.getValue();
    }

    private final GradientDrawable getBgWithoutRadius() {
        return (GradientDrawable) this.bgWithoutRadius$delegate.getValue();
    }

    private final boolean getFullScreen() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("full_screen", false);
    }

    private final ImageView getMCollapseView() {
        return (ImageView) this.mCollapseView$delegate.getValue();
    }

    private final View getMTitleBarView() {
        return (View) this.mTitleBarView$delegate.getValue();
    }

    private final TextView getMTitleView() {
        return (TextView) this.mTitleView$delegate.getValue();
    }

    private final FrameLayout getMWebViewContainer() {
        return (FrameLayout) this.mWebViewContainer$delegate.getValue();
    }

    private final boolean getScrollAbility() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return true;
        }
        return arguments.getBoolean("scroll_ability", true);
    }

    private final int getWebViewCollapsedHeight() {
        return (int) (C0BUN.LIZ(getContext()) * 0.73f);
    }

    private final boolean isNeedHideNav() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("hide_nav_bar", false);
    }

    private final void initDialog() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        LiveAdLandingPageDialog liveAdLandingPageDialog = new LiveAdLandingPageDialog(context, R.style.__res_0x7f120596);
        this.mDialog = liveAdLandingPageDialog;
        liveAdLandingPageDialog.getOnBackPressedListener().add(new C19HM() { // from class: X.19HG
            @Override // X.C19HM
            public final boolean onBackPressed() {
                Window window;
                Window window2;
                LiveAdPlayableLandingPageDialogFragment liveAdPlayableLandingPageDialogFragment = this.a;
                if (liveAdPlayableLandingPageDialogFragment.currentBottomSheetBehaviorState != 3) {
                    return false;
                }
                BottomSheetBehavior<View> bottomSheetBehavior = liveAdPlayableLandingPageDialogFragment.mBehavior;
                if (bottomSheetBehavior == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
                    bottomSheetBehavior = null;
                }
                bottomSheetBehavior.setState(4);
                FragmentActivity activity = this.a.getActivity();
                if (activity != null && (window2 = activity.getWindow()) != null && window2.getStatusBarColor() == -1) {
                    this.a.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && (window = activity2.getWindow()) != null && window.getStatusBarColor() == -1) {
                    this.a.setUnLightStatusBar();
                }
                return true;
            }
        });
    }

    private final void initHolders() {
        C19EV liveWindowSessionHolder;
        C19FI c19fi = C928880aAd.LIZ.LIZ;
        if (c19fi != null && (liveWindowSessionHolder = c19fi.getLiveWindowSessionHolder()) != null) {
            this.liveWindowSessionHolder = liveWindowSessionHolder;
            return;
        }
        throw new IllegalArgumentException("empty live window session holder");
    }

    private final void setLightStatusBar() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 9216);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19EV c19ev = this.liveWindowSessionHolder;
        if (c19ev != null) {
            c19ev.release();
        }
        C19EY.LIZ = null;
        C19EV c19ev2 = this.liveWindowSessionHolder;
        if (c19ev2 != null) {
            c19ev2.LIZLLL();
        }
        InterfaceC1566460qkz interfaceC1566460qkz = this.mRifleFragment;
        if (interfaceC1566460qkz != null) {
            interfaceC1566460qkz.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.currentBottomSheetBehaviorState == 3) {
            setStatusBarColor(-1);
            setLightStatusBar();
            C19EV c19ev = this.liveWindowSessionHolder;
            if (c19ev != null) {
                c19ev.LIZIZ();
            }
        }
    }

    public final void setUnLightStatusBar() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        }
    }

    private final int getWebViewExpandedHeight() {
        if (isNeedHideNav()) {
            return C0BUN.LIZ(getContext());
        }
        return C0BUN.LIZ(getContext()) - getMTitleBarView().getLayoutParams().height;
    }

    private final void initBehavior() {
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout = this.mRootView;
        BottomSheetBehavior<View> bottomSheetBehavior = null;
        if (liveAdPlayableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            liveAdPlayableConstraintLayout = null;
        }
        Object parent = liveAdPlayableConstraintLayout.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        view.setBackgroundColor(0);
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        this.mBehavior = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setPeekHeight(getWebViewCollapsedHeight());
        BottomSheetBehavior<View> bottomSheetBehavior2 = this.mBehavior;
        if (bottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            bottomSheetBehavior2 = null;
        }
        bottomSheetBehavior2.setHideable(true);
        if (getFullScreen()) {
            BottomSheetBehavior<View> bottomSheetBehavior3 = this.mBehavior;
            if (bottomSheetBehavior3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
                bottomSheetBehavior3 = null;
            }
            bottomSheetBehavior3.setState(3);
            onStateExpanded();
        }
        BottomSheetBehavior<View> bottomSheetBehavior4 = this.mBehavior;
        if (bottomSheetBehavior4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior4;
        }
        bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.19HF
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slideOffset = ");
                sb.append(f);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state = ");
                sb.append(C928910aAg.LIZ(i));
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current state = ");
                sb2.append(C928910aAg.LIZ(i));
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LIZ.getCallback();
                                this.LIZ.dismissAllowingStateLoss();
                                return;
                            }
                            return;
                        }
                        this.LIZ.onStateCollapsed();
                        return;
                    }
                    this.LIZ.onStateExpanded();
                    return;
                }
                this.LIZ.onStateDragging();
            }
        });
    }

    public final void onStateDragging() {
        Window window;
        Window window2;
        if (this.currentBottomSheetBehaviorState == 3) {
            BottomSheetBehavior<View> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
                bottomSheetBehavior = null;
            }
            bottomSheetBehavior.setState(3);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && window2.getStatusBarColor() == -1) {
            setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null && window.getStatusBarColor() == -1) {
            setUnLightStatusBar();
        }
        if (getMCollapseView().getVisibility() != 8) {
            getMCollapseView().setVisibility(8);
        }
    }

    private final void initFragment() {
        Long longOrNull;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        arguments.putBoolean("hide_nav_bar", true);
        arguments.putInt("bundle_app_ad_from", 8);
        arguments.putLong("id", arguments.getLong("ad_id"));
        String string = arguments.getString("playableUrl");
        if (this.mRifleFragment == null) {
            String string2 = arguments.getString("aweme_creative_id");
            if (string2 != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string2);
            } else {
                longOrNull = null;
            }
            IAdLandPageService iAdLandPageServiceLIZ = AdLandPageServiceImpl.LIZ();
            C1552700qOn c1552700qOn = new C1552700qOn();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            c1552700qOn.LIZ = activity;
            ContainerType containerType = ContainerType.FRAGMENT;
            Intrinsics.checkNotNullParameter(containerType, "<set-?>");
            c1552700qOn.LIZIZ = containerType;
            c1552700qOn.LIZJ = longOrNull;
            c1552700qOn.LIZLLL = arguments.getString("bundle_download_app_log_extra");
            c1552700qOn.LJ = arguments.getString("playable_style");
            this.mRifleFragment = iAdLandPageServiceLIZ.getPlayableRifleFragment(c1552700qOn);
        }
        InterfaceC1566460qkz interfaceC1566460qkz = this.mRifleFragment;
        if (interfaceC1566460qkz != null) {
            interfaceC1566460qkz.LIZ(C0BUN.LIZIZ(getContext()), getWebViewExpandedHeight());
            interfaceC1566460qkz.LJFF(C0BUN.LIZIZ(getContext()), getWebViewCollapsedHeight(), false);
            interfaceC1566460qkz.LIZLLL(!getFullScreen());
            interfaceC1566460qkz.LIZIZ(string, arguments, false, new InterfaceC1552830qP0() { // from class: X.19HJ
                @Override // X.InterfaceC1552830qP0
                public final void LIZ(AbsFragment fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    FragmentTransaction fragmentTransactionBeginTransaction = this.LIZ.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.o0f, fragment);
                    fragmentTransactionBeginTransaction.commit();
                }
            }, null, null);
            interfaceC1566460qkz.onShow();
        }
    }

    private final void initView() {
        int i;
        int webViewExpandedHeight;
        String string;
        FrameLayout mWebViewContainer;
        View mTitleBarView = getMTitleBarView();
        if (isNeedHideNav()) {
            i = 8;
        } else {
            i = 0;
        }
        mTitleBarView.setVisibility(i);
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout = this.mRootView;
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout2 = null;
        if (liveAdPlayableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            liveAdPlayableConstraintLayout = null;
        }
        liveAdPlayableConstraintLayout.setBackgroundDrawable(getBgWithRadius());
        if (isNeedHideNav() && (mWebViewContainer = getMWebViewContainer()) != null) {
            mWebViewContainer.setBackgroundDrawable(getBgWithRadius());
        }
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout3 = this.mRootView;
        if (liveAdPlayableConstraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            liveAdPlayableConstraintLayout3 = null;
        }
        liveAdPlayableConstraintLayout3.setNeedInterceptTouchEvent(new ALambdaS833S0100000_2(this, 340));
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout4 = this.mRootView;
        if (liveAdPlayableConstraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            liveAdPlayableConstraintLayout2 = liveAdPlayableConstraintLayout4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveAdPlayableConstraintLayout2, new ACListenerS40S0100000_2(this, 3060));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCollapseView(), new ACListenerS40S0100000_2(this, 3061));
        ViewGroup.LayoutParams layoutParams = getMWebViewContainer().getLayoutParams();
        if (!getScrollAbility()) {
            webViewExpandedHeight = getWebViewCollapsedHeight();
        } else {
            webViewExpandedHeight = getWebViewExpandedHeight();
        }
        layoutParams.height = webViewExpandedHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMWebViewContainer(), layoutParams);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(MiPushMessage.KEY_TITLE)) != null) {
            getMTitleView().setText(string);
        }
    }

    public final void onStateCollapsed() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FrameLayout mWebViewContainer;
        if (getMCollapseView().getVisibility() != 8) {
            getMCollapseView().setVisibility(8);
        }
        if (this.currentBottomSheetBehaviorState != 4) {
            this.currentBottomSheetBehaviorState = 4;
            C19EV c19ev = this.liveWindowSessionHolder;
            if (c19ev != null) {
                c19ev.release();
            }
            C19EV c19ev2 = this.liveWindowSessionHolder;
            if (c19ev2 != null) {
                c19ev2.LIZLLL();
            }
            LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout = this.mRootView;
            if (liveAdPlayableConstraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                liveAdPlayableConstraintLayout = null;
            }
            liveAdPlayableConstraintLayout.setBackgroundDrawable(getBgWithRadius());
            if (isNeedHideNav() && (mWebViewContainer = getMWebViewContainer()) != null) {
                mWebViewContainer.setBackgroundDrawable(getBgWithRadius());
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        }
        InterfaceC1566460qkz interfaceC1566460qkz = this.mRifleFragment;
        if (interfaceC1566460qkz != null) {
            interfaceC1566460qkz.setMute(true);
            interfaceC1566460qkz.LJFF(C0BUN.LIZIZ(getContext()), getWebViewCollapsedHeight(), true);
            interfaceC1566460qkz.LJ(C0BUN.LIZIZ(getContext()) - getWebViewCollapsedHeight());
        }
    }

    public final void onStateExpanded() {
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout = null;
        BottomSheetBehavior<View> bottomSheetBehavior = null;
        if (!getScrollAbility()) {
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.mBehavior;
            if (bottomSheetBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            } else {
                bottomSheetBehavior = bottomSheetBehavior2;
            }
            bottomSheetBehavior.setState(4);
            return;
        }
        setStatusBarColor(-1);
        setLightStatusBar();
        if (getMCollapseView().getVisibility() != 0) {
            getMCollapseView().setVisibility(0);
        }
        if (this.currentBottomSheetBehaviorState != 3) {
            this.currentBottomSheetBehaviorState = 3;
            FrameLayout mWebViewContainer = getMWebViewContainer();
            if (mWebViewContainer != null) {
                mWebViewContainer.setBackgroundDrawable(getBgWithoutRadius());
            }
            LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout2 = this.mRootView;
            if (liveAdPlayableConstraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                liveAdPlayableConstraintLayout2 = null;
            }
            liveAdPlayableConstraintLayout2.setBackgroundDrawable(getBgWithoutRadius());
            C19EV c19ev = this.liveWindowSessionHolder;
            if (c19ev != null) {
                c19ev.LIZIZ();
            }
        }
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout3 = this.mRootView;
        if (liveAdPlayableConstraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            liveAdPlayableConstraintLayout = liveAdPlayableConstraintLayout3;
        }
        liveAdPlayableConstraintLayout.requestDisallowInterceptTouchEvent(true);
        InterfaceC1566460qkz interfaceC1566460qkz = this.mRifleFragment;
        if (interfaceC1566460qkz != null) {
            interfaceC1566460qkz.setMute(false);
            interfaceC1566460qkz.LJFF(C0BUN.LIZIZ(getContext()), getWebViewExpandedHeight(), true);
            interfaceC1566460qkz.LJ(C0BUN.LIZIZ(getContext()) - getWebViewExpandedHeight());
        }
    }

    @Override // X.C19FW
    public void setParams(Bundle bundle) {
        setArguments(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initView();
        initFragment();
        initBehavior();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C21546919Ea.LIZ--;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        initHolders();
        initDialog();
        LiveAdLandingPageDialog liveAdLandingPageDialog = this.mDialog;
        if (liveAdLandingPageDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDialog");
            return null;
        }
        return liveAdLandingPageDialog;
    }

    public final void setStatusBarColor(int i) {
        Integer numValueOf;
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        } else {
            numValueOf = null;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), numValueOf, Integer.valueOf(i));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS198S0100000_13(this, 21));
        valueAnimatorOfObject.setDuration(100L).setStartDelay(0L);
        valueAnimatorOfObject.start();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ff1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live_ad.common.view.LiveAdPlayableConstraintLayout");
        LiveAdPlayableConstraintLayout liveAdPlayableConstraintLayout = (LiveAdPlayableConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.mRootView = liveAdPlayableConstraintLayout;
        if (liveAdPlayableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return liveAdPlayableConstraintLayout;
    }
}
