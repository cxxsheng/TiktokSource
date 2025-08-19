package com.ss.android.ugc.aweme.live_ad.landing_page;

import X.C0BUN;
import X.C1508580pFd;
import X.C1919390zwE;
import X.C19574011bL;
import X.C19586611dN;
import X.C19EV;
import X.C19EY;
import X.C19FI;
import X.C19FV;
import X.C19FW;
import X.C19HH;
import X.C19HM;
import X.C19HP;
import X.C21546919Ea;
import X.C928880aAd;
import X.InterfaceC1551010qM4;
import X.ViewOnTouchListenerC1550940qLx;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS191S0100000_3;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.DragRelativeLayout;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live_ad.ab.WindmillLandingPageLiveWindowExp;
import com.ss.android.ugc.aweme.live_ad.common.view.LiveAdLandingPageDialog;
import com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RifleLiveAdLandingPageDialogFragment extends BottomSheetDialogFragment implements C19HM, View.OnTouchListener, C19FW, SceneInterface {
    public BottomSheetBehavior<View> behavior;
    public final Lazy bgWithRadius$delegate;
    public final Lazy bgWithoutRadius$delegate;
    public final Lazy calcBottomMargin$delegate;
    public C19HP callback;
    public boolean canChangeCollapsible;
    public final Lazy closeViewBtn$delegate;
    public int currentBottomSheetBehaviorState;
    public final Lazy detailAreaLayout$delegate;
    public LiveAdLandingPageDialog dialog;
    public final String gamePromoteDetailSchema;
    public boolean hasLiveWindow;
    public boolean hasPauseLivePlay;
    public final boolean isLiveFloatWindowOptEnable;
    public boolean isTouchingLiveView;
    public boolean isTouchingWebView;
    public boolean isWebViewScrollReachTop;
    public final ILiveVideoFloatWindowService liveFloatWindowService;
    public C19EV liveWindowSessionHolder;
    public ViewGroup mDownloadBar;
    public ViewGroup rootView;
    public float touchDownY;
    public C19HH webViewHolder;
    public boolean willWebViewScrollDown;

    public final C19HP getCallback() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live_ad/landing_page/RifleLiveAdLandingPageDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RifleLiveAdLandingPageDialogFragment";
    }

    public final void setCallback(C19HP c19hp) {
    }

    public void show() {
    }

    public void dismissPage() {
        dismissAllowingStateLoss();
    }

    public Bundle getParams() {
        return getArguments();
    }

    private final LinearLayout getDetailAreaLayout() {
        return (LinearLayout) this.detailAreaLayout$delegate.getValue();
    }

    private final boolean getNeedShowDetailArea() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("show_detail_area_enable", false);
    }

    private final boolean isNeedHideNav() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("hide_nav_bar", false);
    }

    public final GradientDrawable getBgWithRadius() {
        return (GradientDrawable) this.bgWithRadius$delegate.getValue();
    }

    public final GradientDrawable getBgWithoutRadius() {
        return (GradientDrawable) this.bgWithoutRadius$delegate.getValue();
    }

    public final int getCalcBottomMargin() {
        return ((Number) this.calcBottomMargin$delegate.getValue()).intValue();
    }

    public final ImageView getCloseViewBtn() {
        return (ImageView) this.closeViewBtn$delegate.getValue();
    }

    public final boolean getScrollAbility() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return true;
        }
        return arguments.getBoolean("scroll_ability", true);
    }

    private final void initHolders() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.setBackground(getBgWithoutRadius());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseViewBtn(), new ACListenerS42S0100000_4(this, 391));
    }

    private final boolean isFromGamePromote() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("open_from");
        } else {
            string = null;
        }
        return TextUtils.equals("game_promote", string);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.onHide();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.hasLiveWindow && !ActivityStack.isAppBackGround()) {
            C19EV c19ev = this.liveWindowSessionHolder;
            if (c19ev != null) {
                c19ev.onPause();
            }
            this.hasPauseLivePlay = true;
        }
    }

    private final void initBehavior() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setPeekHeight(getWebViewCollapsedHeight());
        BottomSheetBehavior<View> bottomSheetBehavior3 = this.behavior;
        if (bottomSheetBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior3 = null;
        }
        bottomSheetBehavior3.setHideable(true);
        BottomSheetBehavior<View> bottomSheetBehavior4 = this.behavior;
        if (bottomSheetBehavior4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
        } else {
            bottomSheetBehavior2 = bottomSheetBehavior4;
        }
        bottomSheetBehavior2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.19HE
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slideOffset = ");
                sb.append(f);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ViewGroup viewGroup = this.LIZ.mDownloadBar;
                if (viewGroup != null && f + 1 < viewGroup.getMeasuredHeight() / r3.getWebViewCollapsedHeight()) {
                    viewGroup.setVisibility(8);
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) {
                Window window;
                Window window2;
                String strValueOf;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                FrameLayout frameLayout;
                RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment;
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                BottomSheetBehavior<View> bottomSheetBehavior5 = null;
                ViewGroup viewGroup = null;
                BottomSheetBehavior<View> bottomSheetBehavior6 = null;
                ViewGroup viewGroup2 = null;
                BottomSheetBehavior<View> bottomSheetBehavior7 = null;
                BottomSheetBehavior<View> bottomSheetBehavior8 = null;
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LIZ.getCallback();
                                this.LIZ.dismissAllowingStateLoss();
                                ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = this.LIZ.liveFloatWindowService;
                                if (iLiveVideoFloatWindowService2 != null) {
                                    iLiveVideoFloatWindowService2.stopShowFloat();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.LIZ.getCloseViewBtn().setVisibility(8);
                        RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment2 = this.LIZ;
                        if (rifleLiveAdLandingPageDialogFragment2.currentBottomSheetBehaviorState != 4 && rifleLiveAdLandingPageDialogFragment2.willWebViewScrollDown) {
                            BottomSheetBehavior<View> bottomSheetBehavior9 = rifleLiveAdLandingPageDialogFragment2.behavior;
                            if (bottomSheetBehavior9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("behavior");
                                bottomSheetBehavior9 = null;
                            }
                            bottomSheetBehavior9.setState(4);
                        }
                        RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment3 = this.LIZ;
                        if (rifleLiveAdLandingPageDialogFragment3.currentBottomSheetBehaviorState == 4) {
                            return;
                        }
                        rifleLiveAdLandingPageDialogFragment3.getCallback();
                        RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment4 = this.LIZ;
                        rifleLiveAdLandingPageDialogFragment4.currentBottomSheetBehaviorState = 4;
                        C19EV c19ev = rifleLiveAdLandingPageDialogFragment4.liveWindowSessionHolder;
                        if (c19ev != null) {
                            c19ev.release();
                        }
                        C19EV c19ev2 = this.LIZ.liveWindowSessionHolder;
                        if (c19ev2 != null) {
                            c19ev2.LIZLLL();
                        }
                        ILiveVideoFloatWindowService iLiveVideoFloatWindowService3 = this.LIZ.liveFloatWindowService;
                        if (iLiveVideoFloatWindowService3 != null) {
                            iLiveVideoFloatWindowService3.stopShowFloat();
                        }
                        ViewGroup viewGroup3 = this.LIZ.rootView;
                        if (viewGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        } else {
                            viewGroup = viewGroup3;
                        }
                        viewGroup.setBackground(this.LIZ.getBgWithRadius());
                        RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment5 = this.LIZ;
                        rifleLiveAdLandingPageDialogFragment5.adjustRifleContainerLayout(-1, rifleLiveAdLandingPageDialogFragment5.getWebViewCollapsedHeight());
                        this.LIZ.setStatusBar(false);
                        this.LIZ.hasLiveWindow = false;
                        return;
                    }
                    if (!this.LIZ.getScrollAbility()) {
                        BottomSheetBehavior<View> bottomSheetBehavior10 = this.LIZ.behavior;
                        if (bottomSheetBehavior10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("behavior");
                        } else {
                            bottomSheetBehavior6 = bottomSheetBehavior10;
                        }
                        bottomSheetBehavior6.setState(4);
                        return;
                    }
                    this.LIZ.setStatusBarColor(-1);
                    this.LIZ.setStatusBar(true);
                    this.LIZ.getCloseViewBtn().setVisibility(0);
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment6 = this.LIZ;
                    if (rifleLiveAdLandingPageDialogFragment6.currentBottomSheetBehaviorState == 3) {
                        return;
                    }
                    rifleLiveAdLandingPageDialogFragment6.getCallback();
                    final RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment7 = this.LIZ;
                    rifleLiveAdLandingPageDialogFragment7.currentBottomSheetBehaviorState = 3;
                    C19EV c19ev3 = rifleLiveAdLandingPageDialogFragment7.liveWindowSessionHolder;
                    if (c19ev3 != null) {
                        c19ev3.LIZJ(new InterfaceC291870BPi() { // from class: X.19HI
                            @Override // X.InterfaceC291870BPi
                            public final void onShow() {
                                rifleLiveAdLandingPageDialogFragment7.hasLiveWindow = true;
                            }

                            @Override // X.InterfaceC291870BPi
                            public final void onClickClose() {
                                C19EV c19ev4 = rifleLiveAdLandingPageDialogFragment7.liveWindowSessionHolder;
                                if (c19ev4 != null) {
                                    c19ev4.release();
                                }
                                rifleLiveAdLandingPageDialogFragment7.hasLiveWindow = false;
                            }

                            @Override // X.InterfaceC291870BPi
                            public final void onClick() {
                                BottomSheetBehavior<View> bottomSheetBehavior11 = rifleLiveAdLandingPageDialogFragment7.behavior;
                                BottomSheetBehavior<View> bottomSheetBehavior12 = null;
                                if (bottomSheetBehavior11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                                    bottomSheetBehavior11 = null;
                                }
                                bottomSheetBehavior11.setHideable(true);
                                BottomSheetBehavior<View> bottomSheetBehavior13 = rifleLiveAdLandingPageDialogFragment7.behavior;
                                if (bottomSheetBehavior13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                                } else {
                                    bottomSheetBehavior12 = bottomSheetBehavior13;
                                }
                                bottomSheetBehavior12.setState(5);
                            }

                            @Override // X.InterfaceC291870BPi
                            public final void LIZ(boolean z) {
                                rifleLiveAdLandingPageDialogFragment7.isTouchingLiveView = z;
                            }
                        });
                    }
                    C19EV c19ev4 = this.LIZ.liveWindowSessionHolder;
                    if (c19ev4 != null) {
                        c19ev4.LIZIZ();
                    }
                    InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment8 = this.LIZ;
                    innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Windmill);
                    innerFloatExtra.setEnableExtParams(true);
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("position_type", "0");
                    if (((C1919390zwE) WindmillLandingPageLiveWindowExp.LIZIZ.getValue()).LIZIZ()) {
                        strValueOf = String.valueOf(rifleLiveAdLandingPageDialogFragment8.getCalcBottomMargin());
                    } else {
                        strValueOf = "380";
                    }
                    pairArr[1] = TuplesKt.to("margin", strValueOf);
                    innerFloatExtra.setExtParams(MapsKt__MapsKt.hashMapOf(pairArr));
                    LiveAdLandingPageDialog liveAdLandingPageDialog = this.LIZ.dialog;
                    if (liveAdLandingPageDialog == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialog");
                        liveAdLandingPageDialog = null;
                    }
                    Window window3 = liveAdLandingPageDialog.getWindow();
                    if (window3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) && (frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null && (iLiveVideoFloatWindowService = (rifleLiveAdLandingPageDialogFragment = this.LIZ).liveFloatWindowService) != null) {
                        iLiveVideoFloatWindowService.startShowFloat(rifleLiveAdLandingPageDialogFragment, frameLayout, innerFloatExtra);
                    }
                    ViewGroup viewGroup4 = this.LIZ.rootView;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        viewGroup2 = viewGroup4;
                    }
                    viewGroup2.setBackground(this.LIZ.getBgWithoutRadius());
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment9 = this.LIZ;
                    rifleLiveAdLandingPageDialogFragment9.adjustRifleContainerLayout(-1, rifleLiveAdLandingPageDialogFragment9.getWebViewExpandedHeight());
                    return;
                }
                if (!this.LIZ.getScrollAbility()) {
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment10 = this.LIZ;
                    if (rifleLiveAdLandingPageDialogFragment10.currentBottomSheetBehaviorState == 4 && !rifleLiveAdLandingPageDialogFragment10.willWebViewScrollDown) {
                        BottomSheetBehavior<View> bottomSheetBehavior11 = rifleLiveAdLandingPageDialogFragment10.behavior;
                        if (bottomSheetBehavior11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("behavior");
                        } else {
                            bottomSheetBehavior7 = bottomSheetBehavior11;
                        }
                        bottomSheetBehavior7.setState(4);
                        return;
                    }
                }
                if (!this.LIZ.getScrollAbility()) {
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment11 = this.LIZ;
                    if (rifleLiveAdLandingPageDialogFragment11.currentBottomSheetBehaviorState == 4 && !rifleLiveAdLandingPageDialogFragment11.isWebViewScrollReachTop && rifleLiveAdLandingPageDialogFragment11.willWebViewScrollDown) {
                        BottomSheetBehavior<View> bottomSheetBehavior12 = rifleLiveAdLandingPageDialogFragment11.behavior;
                        if (bottomSheetBehavior12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("behavior");
                        } else {
                            bottomSheetBehavior8 = bottomSheetBehavior12;
                        }
                        bottomSheetBehavior8.setState(4);
                        return;
                    }
                }
                RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment12 = this.LIZ;
                if ((rifleLiveAdLandingPageDialogFragment12.currentBottomSheetBehaviorState != 3 || !rifleLiveAdLandingPageDialogFragment12.isTouchingWebView || (rifleLiveAdLandingPageDialogFragment12.isWebViewScrollReachTop && rifleLiveAdLandingPageDialogFragment12.willWebViewScrollDown)) && !rifleLiveAdLandingPageDialogFragment12.isTouchingLiveView) {
                    FragmentActivity activity = rifleLiveAdLandingPageDialogFragment12.getActivity();
                    if (activity != null && (window2 = activity.getWindow()) != null && window2.getStatusBarColor() == -1) {
                        this.LIZ.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    if (activity2 != null && (window = activity2.getWindow()) != null && window.getStatusBarColor() == -1) {
                        this.LIZ.setStatusBar(false);
                    }
                    this.LIZ.getCloseViewBtn().setVisibility(8);
                    return;
                }
                BottomSheetBehavior<View> bottomSheetBehavior13 = rifleLiveAdLandingPageDialogFragment12.behavior;
                if (bottomSheetBehavior13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                } else {
                    bottomSheetBehavior5 = bottomSheetBehavior13;
                }
                bottomSheetBehavior5.setState(this.LIZ.currentBottomSheetBehaviorState);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19HL] */
    private final void initWebView() {
        if (getContext() == null) {
            return;
        }
        C19HH c19hh = this.webViewHolder;
        C19HH c19hh2 = 0;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.LIZJ(this);
        C19HH c19hh3 = this.webViewHolder;
        if (c19hh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh3 = null;
        }
        c19hh3.LJ(getScrollAbility());
        C19HH c19hh4 = this.webViewHolder;
        if (c19hh4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
        } else {
            c19hh2 = c19hh4;
        }
        c19hh2.LIZIZ(new InterfaceC1551010qM4() { // from class: X.19HL
            @Override // X.InterfaceC1551010qM4
            public final void LIZ(int i, int i2, int i3) {
                boolean z;
                boolean z2 = true;
                if (i3 > 0) {
                    RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment = this.LIZ;
                    if (i > 0 || i2 > 0) {
                        z2 = false;
                    }
                    rifleLiveAdLandingPageDialogFragment.isWebViewScrollReachTop = z2;
                    return;
                }
                if (i3 != 0 || i2 != 0) {
                    return;
                }
                RifleLiveAdLandingPageDialogFragment rifleLiveAdLandingPageDialogFragment2 = this.LIZ;
                if (!rifleLiveAdLandingPageDialogFragment2.canChangeCollapsible) {
                    return;
                }
                if (i < 0) {
                    z = true;
                } else {
                    z = false;
                }
                rifleLiveAdLandingPageDialogFragment2.canChangeCollapsible = z;
                if (!z) {
                    return;
                }
                if (i >= 0) {
                    z2 = false;
                }
                rifleLiveAdLandingPageDialogFragment2.isWebViewScrollReachTop = z2;
            }
        });
    }

    public final int getWebViewCollapsedHeight() {
        float fLIZ;
        float f;
        if (!isFromGamePromote()) {
            fLIZ = C0BUN.LIZ(getContext());
            f = 0.73f;
        } else {
            fLIZ = C0BUN.LIZ(getContext());
            f = 0.7f;
        }
        return (int) (fLIZ * f);
    }

    public final int getWebViewExpandedHeight() {
        if (isNeedHideNav()) {
            return C0BUN.LIZ(getContext());
        }
        int iLIZ = C0BUN.LIZ(getContext());
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        return iLIZ - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o0e).getHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19EY.LIZ = null;
        C19FV.LIZ = null;
        C19FV.LIZIZ = null;
        C19FV.LIZJ = null;
        C19EV c19ev = this.liveWindowSessionHolder;
        if (c19ev != null) {
            c19ev.release();
        }
        C19EV c19ev2 = this.liveWindowSessionHolder;
        if (c19ev2 != null) {
            c19ev2.LIZLLL();
        }
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = this.liveFloatWindowService;
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.currentBottomSheetBehaviorState == 3) {
            C19EV c19ev = this.liveWindowSessionHolder;
            if (c19ev != null) {
                c19ev.LIZIZ();
            }
            setStatusBarColor(-1);
            setStatusBar(true);
        }
        if (this.hasLiveWindow && this.hasPauseLivePlay) {
            C19EV c19ev2 = this.liveWindowSessionHolder;
            if (c19ev2 != null) {
                c19ev2.onResume();
            }
            this.hasPauseLivePlay = false;
        }
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.onShow();
    }

    public RifleLiveAdLandingPageDialogFragment() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        boolean z;
        if (((C1919390zwE) WindmillLandingPageLiveWindowExp.LIZIZ.getValue()).LIZ()) {
            iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        } else {
            iLiveVideoFloatWindowService = null;
        }
        this.liveFloatWindowService = iLiveVideoFloatWindowService;
        if (iLiveVideoFloatWindowService != null) {
            z = true;
        } else {
            z = false;
        }
        this.isLiveFloatWindowOptEnable = z;
        this.closeViewBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 413));
        this.detailAreaLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 414));
        this.bgWithRadius$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 412));
        this.bgWithoutRadius$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(713));
        this.calcBottomMargin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 527));
        this.gamePromoteDetailSchema = "sslocal://webcast_gamecp_audience_detail";
        this.isWebViewScrollReachTop = true;
        this.currentBottomSheetBehaviorState = 4;
        this.canChangeCollapsible = true;
    }

    private final void initLiveView() {
        Context context;
        DragRelativeLayout dragRelativeLayoutLIZ;
        if (this.isLiveFloatWindowOptEnable || (context = getContext()) == null) {
            return;
        }
        C19EV c19ev = this.liveWindowSessionHolder;
        ViewGroup viewGroup = null;
        if (c19ev != null) {
            dragRelativeLayoutLIZ = c19ev.LIZ(context);
        } else {
            dragRelativeLayoutLIZ = null;
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.rightToRight = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) UIUtils.dip2Px(getContext(), 53.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        viewGroup2.addView(dragRelativeLayoutLIZ, layoutParams);
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup = viewGroup3;
        }
        viewGroup.requestLayout();
    }

    public final Uri getOpenGameDetailSchema() throws JSONException {
        String string;
        Uri.Builder builderBuildUpon = Uri.parse(this.gamePromoteDetailSchema).buildUpon();
        Bundle params = getParams();
        if (params != null) {
            string = params.getString("game_id");
        } else {
            string = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("game_id", string).appendQueryParameter("enter_from", "orange_detail_page");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("previous_page", "orange_activity");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("view_detail");
        jSONObject2.put("previous_module", jSONArray);
        jSONObject.put("route", jSONObject2);
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("report_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // X.C19HM
    public boolean onBackPressed() {
        Window window;
        Window window2;
        if (this.currentBottomSheetBehaviorState != 3) {
            return false;
        }
        BottomSheetBehavior<View> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setState(4);
        FragmentActivity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && window2.getStatusBarColor() == -1) {
            setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null && window.getStatusBarColor() == -1) {
            setStatusBar(false);
        }
        return true;
    }

    private final void logStarAtlasLandingPageShow() throws JSONException {
        Serializable serializable;
        HashMap map;
        Bundle params = getParams();
        if (params != null && params.getSerializable("dygame_info") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle params2 = getParams();
            String string = null;
            if (params2 != null) {
                serializable = params2.getSerializable("dygame_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Bundle params3 = getParams();
            if (params3 != null) {
                string = params3.getString("route");
            }
            linkedHashMap.put("route", string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_page", "orange_activity");
            jSONObject.put("current_module", "");
            linkedHashMap.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("module_name", "view_detail");
            linkedHashMap.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_show", linkedHashMap, "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment", "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment", "logStarAtlasLandingPageShow", "()V", "0");
        }
    }

    public final void logStarAtlasLandingPageClick() {
        Serializable serializable;
        HashMap map;
        Bundle params = getParams();
        if (params != null && params.getSerializable("dygame_info") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle params2 = getParams();
            String string = null;
            if (params2 != null) {
                serializable = params2.getSerializable("dygame_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Bundle params3 = getParams();
            if (params3 != null) {
                string = params3.getString("route");
            }
            linkedHashMap.put("route", string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_page", "orange_activity");
            jSONObject.put("current_module", "");
            linkedHashMap.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("module_name", "view_detail");
            linkedHashMap.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_click", linkedHashMap, "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment", "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandingPageDialogFragment", "logStarAtlasLandingPageClick", "()V", "0");
        }
    }

    @Override // X.C19FW
    public void setParams(Bundle bundle) {
        setArguments(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C21546919Ea.LIZ--;
    }

    public final void setStatusBar(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        LiveAdLandingPageDialog liveAdLandingPageDialog = null;
        if (z) {
            LiveAdLandingPageDialog liveAdLandingPageDialog2 = this.dialog;
            if (liveAdLandingPageDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                liveAdLandingPageDialog = liveAdLandingPageDialog2;
            }
            Window window = liveAdLandingPageDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 9216);
                return;
            }
            return;
        }
        LiveAdLandingPageDialog liveAdLandingPageDialog3 = this.dialog;
        if (liveAdLandingPageDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            liveAdLandingPageDialog = liveAdLandingPageDialog3;
        }
        Window window2 = liveAdLandingPageDialog.getWindow();
        if (window2 == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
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
        valueAnimatorOfObject.addUpdateListener(new AUListenerS191S0100000_3(this, 44));
        valueAnimatorOfObject.setDuration(100L).setStartDelay(0L);
        valueAnimatorOfObject.start();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws JSONException {
        int i;
        C19EV liveWindowSessionHolder;
        IAdDownloadService impl;
        View view;
        String string;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("pre_render_key")) != null) {
            Intrinsics.areEqual(string, (Object) null);
        }
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
        }
        ViewOnTouchListenerC1550940qLx viewOnTouchListenerC1550940qLxLJIIZILJ = iAdContainerServiceLIZIZ.LJIIZILJ(context, arguments2, true, new C1508580pFd(new WeakReference(context)));
        this.webViewHolder = viewOnTouchListenerC1550940qLxLJIIZILJ;
        if (viewOnTouchListenerC1550940qLxLJIIZILJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            viewOnTouchListenerC1550940qLxLJIIZILJ = null;
        }
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this, 415);
        viewOnTouchListenerC1550940qLxLJIIZILJ.getClass();
        viewOnTouchListenerC1550940qLxLJIIZILJ.u = aLambdaS875S0100000_44;
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        ViewGroup viewGroupLJI = c19hh.LJI();
        this.rootView = viewGroupLJI;
        if (viewGroupLJI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroupLJI = null;
        }
        int i2 = 8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJI, R.id.oz_).setVisibility(8);
        LiveAdLandingPageDialog liveAdLandingPageDialog = new LiveAdLandingPageDialog(context, R.style.__res_0x7f120596);
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        liveAdLandingPageDialog.setContentView(viewGroup);
        liveAdLandingPageDialog.getOnBackPressedListener().add(this);
        this.dialog = liveAdLandingPageDialog;
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.o0e);
        if (isNeedHideNav()) {
            i = 8;
        } else {
            i = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        LinearLayout detailAreaLayout = getDetailAreaLayout();
        if (getNeedShowDetailArea()) {
            i2 = 0;
        }
        detailAreaLayout.setVisibility(i2);
        logStarAtlasLandingPageShow();
        if (getNeedShowDetailArea()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getDetailAreaLayout(), new ACListenerS17S0200000_3(this, context, 76));
        }
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        ViewParent parent = viewGroup3.getParent().getParent().getParent();
        if (parent != null && (parent instanceof FrameLayout) && (impl = AdDownloadServiceProvider.getIMPL()) != null) {
            C19574011bL c19574011bL = new C19574011bL();
            c19574011bL.LIZ = (ViewGroup) parent;
            c19574011bL.LIZIZ = 1;
            C19586611dN c19586611dNLJI = impl.LJI(c19574011bL);
            if (c19586611dNLJI != null && (view = c19586611dNLJI.LIZ) != null) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                this.mDownloadBar = (ViewGroup) view;
                C19HH c19hh2 = this.webViewHolder;
                if (c19hh2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
                    c19hh2 = null;
                }
                c19hh2.LJFF(this.mDownloadBar);
            }
        }
        ViewGroup viewGroup4 = this.rootView;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup4 = null;
        }
        Object parent2 = viewGroup4.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent2;
        view2.setBackgroundColor(0);
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(view2);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "let(...)");
        this.behavior = bottomSheetBehaviorFrom;
        if (!this.isLiveFloatWindowOptEnable) {
            C19FI c19fi = C928880aAd.LIZ.LIZ;
            if (c19fi != null) {
                liveWindowSessionHolder = c19fi.getLiveWindowSessionHolder();
            } else {
                liveWindowSessionHolder = null;
            }
            Intrinsics.checkNotNull(liveWindowSessionHolder);
            this.liveWindowSessionHolder = liveWindowSessionHolder;
        }
        initHolders();
        initBehavior();
        initWebView();
        initLiveView();
        C19HH c19hh3 = this.webViewHolder;
        if (c19hh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh3 = null;
        }
        C19EY.LIZ = c19hh3.load();
        adjustRifleContainerLayout(-1, getWebViewCollapsedHeight());
        ViewGroup viewGroup5 = this.rootView;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup5 = null;
        }
        viewGroup5.setBackground(getBgWithRadius());
        LiveAdLandingPageDialog liveAdLandingPageDialog2 = this.dialog;
        if (liveAdLandingPageDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            return null;
        }
        return liveAdLandingPageDialog2;
    }

    public final void adjustRifleContainerLayout(int i, int i2) {
        View rifleView;
        IRifleContainerViewHandler iRifleContainerViewHandler = C19EY.LIZ;
        if (iRifleContainerViewHandler != null && (rifleView = iRifleContainerViewHandler.getRifleView()) != null) {
            ViewGroup.LayoutParams layoutParams = rifleView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            } else {
                layoutParams = new ViewGroup.LayoutParams(i, i2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rifleView, layoutParams);
            rifleView.requestLayout();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebView rawX = ");
        sb.append(motionEvent.getRawX());
        sb.append(" rawY = ");
        sb.append(motionEvent.getRawY());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    this.isTouchingWebView = true;
                    if (rawY - this.touchDownY <= 0.0f) {
                        z = false;
                    }
                    this.willWebViewScrollDown = z;
                    return false;
                }
            }
            this.isTouchingWebView = false;
            return false;
        }
        this.touchDownY = rawY;
        this.canChangeCollapsible = true;
        this.isTouchingWebView = true;
        this.isWebViewScrollReachTop = false;
        return false;
    }
}
