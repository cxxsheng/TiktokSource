package com.ss.android.ugc.campaign.coin.pendant;

import X.C013T;
import X.C03AW;
import X.C04C3;
import X.C04C6;
import X.C04C9;
import X.C04CA;
import X.C04CB;
import X.C04CE;
import X.C04CG;
import X.C04CH;
import X.C0CZE;
import X.C0UKK;
import X.C0XNL;
import X.C1025203st;
import X.C1033803uH;
import X.C1034103uK;
import X.C1034203uL;
import X.C1039703vE;
import X.C10739041u;
import X.C1107600eot;
import X.C1107680ep1;
import X.C1107700ep3;
import X.C14HE;
import X.C975103ko;
import X.C975203kp;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107500eoj;
import X.InterfaceC974703kk;
import X.InterpolatorC836940Wld;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS389S0100000_1;
import Y.AUListenerS0S0100002_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.settings.CoinPendantOhrPredictExperiment;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS27S0100001_1;
import kotlin.jvm.internal.ALambdaS37S1300000_2;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS82S0400000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class CoinPendantView extends FloatViewLayout implements InterfaceC1107500eoj, C04CG {
    public LottieAnimationView A;
    public List<Integer> B;
    public String C;
    public String D;
    public List<Integer> E;
    public String F;
    public String G;
    public List<Integer> H;
    public AnimatorSet H0;
    public CoinAnimatorHelper I;

    /* renamed from: J, reason: collision with root package name */
    public String f13768J;
    public boolean K;
    public boolean L;
    public TextView L0;
    public final ImageView M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f13769O;
    public InterfaceC974703kk P;
    public ImageView P0;
    public C04C9 Q;
    public int R;
    public int S;
    public ConstraintLayout T;
    public TextView U;
    public TextView V;
    public ImageView V0;
    public InterfaceC1107450eoe W;
    public long b1;
    public Function1<? super View, Unit> g1;
    public C04CA p1;
    public C04C3 q;
    public LottieAnimationView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f13770t;
    public View u;
    public final float u1;
    public View v;
    public C04CB v1;
    public LinearLayout w;
    public FrameLayout x;
    public Float x1;
    public View y;
    public Float y1;
    public TextView z;

    @Override // X.InterfaceC1107500eoj
    public View getRealView() {
        return this;
    }

    public final ImageView getBusinessClose() {
        return this.V0;
    }

    public final String getColdStartRemainTime() {
        return this.f13768J;
    }

    public final Function1<View, Unit> getContainerClickListener() {
        return this.g1;
    }

    public final int getCurrentFloatingState() {
        return this.S;
    }

    @Override // X.InterfaceC1107500eoj
    public int getCurrentViewState() {
        return this.R;
    }

    public final View getEdgeBackground() {
        return this.y;
    }

    public final TextView getEdgeBonusText() {
        return this.z;
    }

    public final View getEdgeContainer$coin_release() {
        return this.v;
    }

    public final String getEdgeLottieAssetPath$coin_release() {
        return this.G;
    }

    public final List<Integer> getEdgeLottieFrameConfig$coin_release() {
        return this.H;
    }

    public final String getEdgeLottieJsonPath$coin_release() {
        return this.F;
    }

    public final LottieAnimationView getEdgeLottieView() {
        return this.A;
    }

    public final InterfaceC1107450eoe getExecutor() {
        return this.W;
    }

    public final TextView getExpandBonusText() {
        return this.s;
    }

    public final ConstraintLayout getExpandBubbleLayout() {
        return this.T;
    }

    public final ImageView getExpandCloseBtn() {
        return this.f13770t;
    }

    public final View getExpandContainer() {
        return this.u;
    }

    public final LottieAnimationView getExpandLottieView() {
        return this.r;
    }

    public final C04C3 getExpandProgressView() {
        return this.q;
    }

    public final TextView getExpandSubTitleView() {
        return this.V;
    }

    public final ImageView getExpandTimerMask$coin_release() {
        return this.P0;
    }

    public final TextView getExpandTimerTextView$coin_release() {
        return this.L0;
    }

    public final TextView getExpandTitleView() {
        return this.U;
    }

    public final String getExpandedLottieAssetPath$coin_release() {
        return this.D;
    }

    public final List<Integer> getExpandedLottieFrameConfig$coin_release() {
        return this.E;
    }

    public final String getExpandedLottieJsonPath$coin_release() {
        return this.C;
    }

    public final Float getInitPositionX() {
        return this.x1;
    }

    public final Float getInitPositionY() {
        return this.y1;
    }

    public final boolean getInterceptShowBonus() {
        return this.L;
    }

    public AnimatorSet getMBubbleAnimatorSet() {
        return this.H0;
    }

    public final LinearLayout getPendantBusinessContainer$coin_release() {
        return this.w;
    }

    public final FrameLayout getPendantBusinessPreContainer$coin_release() {
        return this.x;
    }

    public final C04CB getPendantLayoutEntryViewMatcher() {
        return this.v1;
    }

    @Override // X.InterfaceC1107500eoj
    public boolean getPlaceHolderShow() {
        return this.N;
    }

    @Override // X.InterfaceC1107500eoj
    public TextView getTimerMask() {
        return this.L0;
    }

    public int getToViewState() {
        return this.f13769O;
    }

    @Override // X.InterfaceC1107500eoj
    public C04C9 getViewStateChangeListener() {
        return this.Q;
    }

    private final int getScreenOutsideOrientation() {
        if (this.S != 1) {
            return 1;
        }
        return 0;
    }

    public final int getScreenInsideOrientation() {
        if (this.S == 1) {
            return 1;
        }
        return 0;
    }

    public final C1034103uK LJIL() {
        return new C1034103uK(this.S, getCurrentViewState(), getToViewState());
    }

    @Override // X.InterfaceC1107590eos
    public String getBodyStatue() {
        if (getCurrentViewState() == 3) {
            return "fold";
        }
        return "open";
    }

    @Override // X.InterfaceC1107500eoj
    public final void LJIIIZ() {
        final CoinAnimatorHelper coinAnimatorHelper = this.I;
        if (coinAnimatorHelper != null) {
            CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "hideTimer");
            CoinPendantView coinPendantView = coinAnimatorHelper.r;
            if (coinPendantView != null) {
                TimonTransmit.android_view_View_post(coinPendantView, new Runnable() { // from class: X.03lb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView expandTimerMask$coin_release;
                        TextView expandTimerTextView$coin_release;
                        TextView expandTimerTextView$coin_release2;
                        TextView expandTimerTextView$coin_release3;
                        CoinPendantView coinPendantView2 = coinAnimatorHelper.r;
                        boolean z = false;
                        if (coinPendantView2 != null && (expandTimerTextView$coin_release3 = coinPendantView2.getExpandTimerTextView$coin_release()) != null && expandTimerTextView$coin_release3.getVisibility() == 0) {
                            z = true;
                        }
                        if (z) {
                            CoinPendantView coinPendantView3 = coinAnimatorHelper.r;
                            if (coinPendantView3 != null && (expandTimerTextView$coin_release2 = coinPendantView3.getExpandTimerTextView$coin_release()) != null) {
                                expandTimerTextView$coin_release2.setText("");
                            }
                            CoinPendantView coinPendantView4 = coinAnimatorHelper.r;
                            if (coinPendantView4 != null && (expandTimerTextView$coin_release = coinPendantView4.getExpandTimerTextView$coin_release()) != null) {
                                expandTimerTextView$coin_release.setVisibility(8);
                            }
                        }
                        CoinPendantView coinPendantView5 = coinAnimatorHelper.r;
                        if (coinPendantView5 != null && (expandTimerMask$coin_release = coinPendantView5.getExpandTimerMask$coin_release()) != null) {
                            expandTimerMask$coin_release.setVisibility(8);
                        }
                    }
                });
            }
        }
    }

    public final void LJIJJ() {
        InterfaceC1107450eoe interfaceC1107450eoe = this.W;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(this, 548));
        }
    }

    @Override // X.InterfaceC1107590eos
    public final boolean isAnimating() {
        LottieAnimationView lottieAnimationView = this.A;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            return true;
        }
        LottieAnimationView lottieAnimationView2 = this.r;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating()) {
            return true;
        }
        return false;
    }

    public final void LJJIIJ() {
        float fFloatValue;
        Float fValueOf;
        LottieAnimationView lottieAnimationView = this.A;
        if (lottieAnimationView != null && (fValueOf = Float.valueOf(lottieAnimationView.getScaleX())) != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        if (!isLeftSide() ? !(!isRightSide() || fFloatValue <= 0.0f) : fFloatValue < 0.0f) {
            fFloatValue = -fFloatValue;
        }
        LottieAnimationView lottieAnimationView2 = this.A;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleX(fFloatValue);
        }
    }

    public final void LJJIIZ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyEdgeToStateChange, toState:");
        sb.append(getToViewState());
        sb.append(", currentState:");
        sb.append(getCurrentViewState());
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (getToViewState() == 0) {
            setToViewState(3);
        }
        setCurrentViewState(getToViewState());
        C04CE.LIZIZ.notifyCoinViewStateChange(getCurrentViewState());
    }

    public final void LJJIIZI() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyExpandToStateChange, toState:");
        sb.append(getToViewState());
        sb.append(", currentState:");
        sb.append(getCurrentViewState());
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (getToViewState() == 3) {
            setToViewState(0);
        }
        setCurrentViewState(getToViewState());
        C04CE.LIZIZ.notifyCoinViewStateChange(getCurrentViewState());
    }

    public final void LJIJJLI() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyEdgeViewForFloatingState ");
        sb.append(this.S);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        int i = this.S;
        Float fValueOf = null;
        if (i != 1) {
            if (i == 2) {
                campaignLogger.i("CoinPendantView", "changeViewToRightState");
                View view = this.y;
                if (view != null) {
                    fValueOf = Float.valueOf(view.getScaleX());
                }
                if (!Intrinsics.areEqual(fValueOf, -1.0f)) {
                    View view2 = this.y;
                    if (view2 != null) {
                        view2.setScaleX(-1.0f);
                    }
                    View view3 = this.v;
                    if (view3 != null) {
                        C1025203st.LIZ(view3, 8388613);
                    }
                    LottieAnimationView lottieAnimationView = this.A;
                    if (lottieAnimationView != null) {
                        C1025203st.LIZ(lottieAnimationView, 8388629);
                    }
                    TextView textView = this.z;
                    if (textView != null) {
                        C1025203st.LIZ(textView, 8388613);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        campaignLogger.d("CoinPendantView", "changeEdgeViewToLeftState");
        View view4 = this.y;
        if (view4 != null) {
            fValueOf = Float.valueOf(view4.getScaleX());
        }
        if (Intrinsics.areEqual(fValueOf, 1.0f)) {
            return;
        }
        View view5 = this.v;
        if (view5 != null) {
            C1025203st.LIZ(view5, 8388611);
        }
        View view6 = this.y;
        if (view6 != null) {
            view6.setScaleX(1.0f);
        }
        LottieAnimationView lottieAnimationView2 = this.A;
        if (lottieAnimationView2 != null) {
            C1025203st.LIZ(lottieAnimationView2, 8388627);
        }
        TextView textView2 = this.z;
        if (textView2 == null) {
            return;
        }
        C1025203st.LIZ(textView2, 8388611);
    }

    public final void LJJII() {
        float fLIZ;
        float fLIZ2;
        Animator animatorLJJIJIL;
        float f;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinPendantView", "edge");
        if (getCurrentViewState() == 0) {
            campaignLogger.d("CoinPendantView", "expanded view change to edge state");
            AnimatorSet animatorSet = new AnimatorSet();
            LottieAnimationView lottieAnimationView = this.r;
            if (lottieAnimationView != null) {
                fLIZ = lottieAnimationView.getWidth();
            } else {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fLIZ = C975103ko.LIZ(context, 48.0f);
            }
            View view = this.v;
            if (view != null) {
                fLIZ2 = view.getWidth();
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                fLIZ2 = C975103ko.LIZ(context2, 43.0f);
            }
            final View view2 = this.u;
            if (view2 != null) {
                LJIJJLI();
                Animator animatorLJJIJIL2 = LJJIJIL(view2, 0.0f, fLIZ, getScreenOutsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03kd
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pendantContainer onAnimationEnd currentState: ");
                        sb.append(this.a.getCurrentViewState());
                        campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                        this.a.LJJIIJ();
                        super.onAnimationEnd(animation);
                        view2.setVisibility(4);
                        View edgeContainer$coin_release = this.a.getEdgeContainer$coin_release();
                        if (edgeContainer$coin_release != null) {
                            edgeContainer$coin_release.setVisibility(0);
                        }
                    }
                });
                final LinearLayout linearLayout = this.w;
                if (linearLayout != null) {
                    LJJIJIL(linearLayout, 0.0f, fLIZ, getScreenOutsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03kc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationCancel(animation);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pendantContainer onAnimationEnd currentState: ");
                            sb.append(this.a.getCurrentViewState());
                            campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                            super.onAnimationEnd(animation);
                            linearLayout.setVisibility(4);
                        }
                    }).start();
                }
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = animatorLJJIJIL2;
                View view3 = this.v;
                if (view3 != null) {
                    if (this.S == 1) {
                        f = -fLIZ2;
                    } else {
                        f = fLIZ2;
                    }
                    animatorLJJIJIL = LJJIJIL(view3, f, fLIZ2, getScreenInsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03kh
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            this.a.LJJIIJ();
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pendantContainer onAnimationEnd currentState: ");
                            sb.append(this.a.getCurrentViewState());
                            campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                            InterfaceC974703kk interfaceC974703kk = this.a.P;
                            if (interfaceC974703kk != null) {
                                interfaceC974703kk.onAnimationEnd();
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            this.a.LJJIIJ();
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pendantContainer onAnimationStart currentState: ");
                            sb.append(this.a.getCurrentViewState());
                            campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                        }
                    });
                } else {
                    animatorLJJIJIL = null;
                }
                animatorArr[1] = animatorLJJIJIL;
                animatorSet.playSequentially(animatorArr);
                animatorSet.start();
                InterfaceC974703kk interfaceC974703kk = this.P;
                if (interfaceC974703kk != null) {
                    interfaceC974703kk.onAnimationStart();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        float fFloatValue;
        float fFloatValue2;
        View view;
        super.onAttachedToWindow();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fLJIILIIL = C14HE.LJIILIIL(context);
        float f = 64.0f;
        if (C013T.LIZ || C03AW.LIZ()) {
            f = 64.0f + 32;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fLIZ = C975103ko.LIZ(context2, f) + fLJIILIIL;
        if (CoinPendantOhrPredictExperiment.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Float f2 = this.x1;
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            Float f3 = this.y1;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = fLIZ;
            }
        } else {
            fFloatValue = fLIZ;
            fFloatValue2 = 0.0f;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantView onAttachedToWindow: margin=");
        sb.append(fLIZ);
        sb.append(" current view state is : ");
        sb.append(getCurrentViewState());
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
        int currentViewState = getCurrentViewState();
        if (currentViewState != 0) {
            if (currentViewState == 3) {
                LJJIJL(fFloatValue2, fFloatValue);
                View view2 = this.u;
                if (view2 != null) {
                    view2.setTranslationX(0.0f);
                }
                View view3 = this.u;
                if (view3 != null) {
                    view3.setVisibility(4);
                }
                LinearLayout linearLayout = this.w;
                if (linearLayout != null) {
                    linearLayout.setVisibility(4);
                }
                LJIJJLI();
                View view4 = this.v;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                LJIJJ();
                return;
            }
            return;
        }
        boolean z2 = C1033803uH.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAttachedToWindow -- interceptExpandShow:");
        sb2.append(z2);
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb2));
        if (!z2 && (view = this.u) != null) {
            view.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.w;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        View view5 = this.v;
        if (view5 != null) {
            view5.setVisibility(4);
        }
        LJJIJL(fFloatValue2, fFloatValue);
        View view6 = this.u;
        if (view6 != null) {
            view6.setTranslationX(0.0f);
        }
        View view7 = this.u;
        if (view7 != null) {
            view7.setAlpha(1.0f);
        }
        LJIJJ();
    }

    public final void LJJIIJZLJL() {
        CoinPendantView coinPendantView;
        ConstraintLayout expandBubbleLayout;
        Integer numValueOf;
        boolean z;
        float fLIZ;
        Integer numValueOf2;
        CoinPendantView coinPendantView2;
        ConstraintLayout expandBubbleLayout2;
        ConstraintLayout expandBubbleLayout3;
        ConstraintLayout expandBubbleLayout4;
        CoinAnimatorHelper coinAnimatorHelper = this.I;
        if (coinAnimatorHelper != null && (coinPendantView = coinAnimatorHelper.r) != null && (expandBubbleLayout = coinPendantView.getExpandBubbleLayout()) != null && expandBubbleLayout.getVisibility() == 0) {
            ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(coinAnimatorHelper, 538);
            ALambdaS832S0100000_1 aLambdaS832S0100000_12 = new ALambdaS832S0100000_1(coinAnimatorHelper, 539);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHideBubbleWithAnimation floatingState: ");
            CoinPendantView coinPendantView3 = coinAnimatorHelper.r;
            if (coinPendantView3 != null) {
                numValueOf = Integer.valueOf(coinPendantView3.getCurrentFloatingState());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb));
            CoinPendantView coinPendantView4 = coinAnimatorHelper.r;
            if (coinPendantView4 != null) {
                int i = coinAnimatorHelper.s;
                if (coinPendantView4.getCurrentFloatingState() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Context context = coinPendantView4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    fLIZ = C975103ko.LIZ(context, 48.0f);
                } else {
                    Context context2 = coinPendantView4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    fLIZ = C975103ko.LIZ(context2, 58.0f);
                }
                Context context3 = coinPendantView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int iLIZ = (int) C975103ko.LIZ(context3, 52.0f);
                Context context4 = coinPendantView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C975203kp c975203kp = new C975203kp(1.0f, 0.0f, i, (int) fLIZ, iLIZ, (int) C975103ko.LIZ(context4, 10.0f), 333L);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bubbleLayout visibility: ");
                CoinPendantView coinPendantView5 = coinAnimatorHelper.r;
                if (coinPendantView5 != null && (expandBubbleLayout4 = coinPendantView5.getExpandBubbleLayout()) != null) {
                    numValueOf2 = Integer.valueOf(expandBubbleLayout4.getVisibility());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb2));
                CoinPendantView coinPendantView6 = coinAnimatorHelper.r;
                if ((coinPendantView6 != null && (expandBubbleLayout3 = coinPendantView6.getExpandBubbleLayout()) != null && expandBubbleLayout3.getVisibility() == 0) || ((coinPendantView2 = coinAnimatorHelper.r) != null && (expandBubbleLayout2 = coinPendantView2.getExpandBubbleLayout()) != null && expandBubbleLayout2.getVisibility() == 4)) {
                    coinAnimatorHelper.f13763t = coinAnimatorHelper.LJI(c975203kp, new ALambdaS526S0200000_1((Function0) null, (Function0<Unit>) coinAnimatorHelper, (CoinAnimatorHelper) 63), new ALambdaS526S0200000_1(coinAnimatorHelper, (CoinAnimatorHelper) aLambdaS832S0100000_1, (Function0<Unit>) 64), new ALambdaS526S0200000_1(coinAnimatorHelper, (CoinAnimatorHelper) aLambdaS832S0100000_12, (Function0<Unit>) 65));
                    return;
                }
                CoinPendantView coinPendantView7 = coinAnimatorHelper.r;
                if (coinPendantView7 != null) {
                    coinPendantView7.LJIJJ();
                }
                aLambdaS832S0100000_12.invoke();
            }
        }
    }

    public final void setBonusPlaying(boolean z) {
        this.K = z;
    }

    public final void setBusinessClose(ImageView imageView) {
        this.V0 = imageView;
    }

    public final void setColdStartRemainTime(String str) {
        this.f13768J = str;
    }

    public final void setContainerClickListener(Function1<? super View, Unit> function1) {
        this.g1 = function1;
    }

    public final void setCurrentFloatingState(int i) {
        this.S = i;
    }

    public final void setDragListener(C04CA c04ca) {
        this.p1 = c04ca;
    }

    public final void setEdgeBackground(View view) {
        this.y = view;
    }

    public final void setEdgeBonusText(TextView textView) {
        this.z = textView;
    }

    public final void setEdgeContainer$coin_release(View view) {
        this.v = view;
    }

    public final void setEdgeLottieView(LottieAnimationView lottieAnimationView) {
        this.A = lottieAnimationView;
    }

    public final void setExecutor(InterfaceC1107450eoe interfaceC1107450eoe) {
        this.W = interfaceC1107450eoe;
    }

    public final void setExpandBonusText(TextView textView) {
        this.s = textView;
    }

    public final void setExpandBubbleLayout(ConstraintLayout constraintLayout) {
        this.T = constraintLayout;
    }

    public final void setExpandCloseBtn(ImageView imageView) {
        this.f13770t = imageView;
    }

    public final void setExpandContainer(View view) {
        this.u = view;
    }

    public final void setExpandLottieView(LottieAnimationView lottieAnimationView) {
        this.r = lottieAnimationView;
    }

    public final void setExpandProgressView(C04C3 c04c3) {
        this.q = c04c3;
    }

    public final void setExpandSubTitleView(TextView textView) {
        this.V = textView;
    }

    public final void setExpandTimerMask$coin_release(ImageView imageView) {
        this.P0 = imageView;
    }

    public final void setExpandTimerTextView$coin_release(TextView textView) {
        this.L0 = textView;
    }

    public final void setExpandTitleView(TextView textView) {
        this.U = textView;
    }

    public final void setInitPositionX(Float f) {
        this.x1 = f;
    }

    public final void setInitPositionY(Float f) {
        this.y1 = f;
    }

    public final void setInterceptShowBonus(boolean z) {
        this.L = z;
    }

    public void setMBubbleAnimatorSet(AnimatorSet animatorSet) {
        this.H0 = animatorSet;
    }

    public final void setPendantBusinessContainer$coin_release(LinearLayout linearLayout) {
        this.w = linearLayout;
    }

    public final void setPendantBusinessPreContainer$coin_release(FrameLayout frameLayout) {
        this.x = frameLayout;
    }

    public final void setPendantLayoutEntryViewMatcher(C04CB c04cb) {
        this.v1 = c04cb;
    }

    public void setStatusAnimationListener(InterfaceC974703kk interfaceC974703kk) {
        this.P = interfaceC974703kk;
    }

    @Override // X.InterfaceC1107500eoj
    public void setViewStateChangeListener(C04C9 c04c9) {
        this.Q = c04c9;
    }

    public final void setEdgeLottieAssetPath$coin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.G = str;
    }

    public final void setEdgeLottieFrameConfig$coin_release(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.H = list;
    }

    public final void setEdgeLottieJsonPath$coin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.F = str;
    }

    public final void setExpandedLottieAssetPath$coin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.D = str;
    }

    public final void setExpandedLottieFrameConfig$coin_release(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.E = list;
    }

    public final void setExpandedLottieJsonPath$coin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.C = str;
    }

    public final void setBusinessClose(boolean z) {
        int i;
        ImageView imageView = this.V0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(imageView, i);
    }

    @Override // X.InterfaceC1107590eos
    public void setProgress(float f) {
        InterfaceC1107450eoe interfaceC1107450eoe = this.W;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS27S0100001_1(this, f, 2));
        }
    }

    @Override // X.InterfaceC1107500eoj
    public final void LIZIZ(boolean z) {
        if (z) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(this, 549));
            return;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = this.W;
        if (interfaceC1107450eoe == null) {
            return;
        }
        interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(this, 550));
    }

    @Override // X.InterfaceC1107500eoj
    public final void LJIIJ(final String str) {
        CoinPendantView coinPendantView;
        final CoinAnimatorHelper coinAnimatorHelper = this.I;
        if (coinAnimatorHelper != null && (coinPendantView = coinAnimatorHelper.r) != null) {
            TimonTransmit.android_view_View_post(coinPendantView, new Runnable() { // from class: X.03la
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    TextView expandTimerTextView$coin_release;
                    TextView expandTimerTextView$coin_release2;
                    ImageView expandTimerMask$coin_release;
                    TextView expandTimerTextView$coin_release3;
                    TextView expandTimerTextView$coin_release4;
                    ImageView expandTimerMask$coin_release2;
                    TextView expandTimerTextView$coin_release5;
                    TextView expandTimerTextView$coin_release6;
                    TextView expandTimerTextView$coin_release7;
                    CoinPendantView coinPendantView2 = coinAnimatorHelper.r;
                    if (coinPendantView2 != null && (expandTimerTextView$coin_release7 = coinPendantView2.getExpandTimerTextView$coin_release()) != null && expandTimerTextView$coin_release7.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = 10.0f;
                    if (z) {
                        String str2 = str;
                        if (str2 != null) {
                            CoinAnimatorHelper coinAnimatorHelper2 = coinAnimatorHelper;
                            CoinPendantView coinPendantView3 = coinAnimatorHelper2.r;
                            if (coinPendantView3 != null && (expandTimerTextView$coin_release6 = coinPendantView3.getExpandTimerTextView$coin_release()) != null) {
                                expandTimerTextView$coin_release6.setText(str2);
                            }
                            CoinPendantView coinPendantView4 = coinAnimatorHelper2.r;
                            if (coinPendantView4 != null && (expandTimerTextView$coin_release5 = coinPendantView4.getExpandTimerTextView$coin_release()) != null) {
                                if (str2.length() < 3) {
                                    f = 12.0f;
                                }
                                expandTimerTextView$coin_release5.setTextSize(1, f);
                            }
                        }
                        CoinPendantView coinPendantView5 = coinAnimatorHelper.r;
                        if (coinPendantView5 != null && (expandTimerMask$coin_release2 = coinPendantView5.getExpandTimerMask$coin_release()) != null) {
                            expandTimerMask$coin_release2.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    CoinPendantView coinPendantView6 = coinAnimatorHelper.r;
                    if (coinPendantView6 != null && (expandTimerTextView$coin_release4 = coinPendantView6.getExpandTimerTextView$coin_release()) != null) {
                        expandTimerTextView$coin_release4.setText("");
                    }
                    CoinPendantView coinPendantView7 = coinAnimatorHelper.r;
                    if (coinPendantView7 != null && (expandTimerTextView$coin_release3 = coinPendantView7.getExpandTimerTextView$coin_release()) != null) {
                        expandTimerTextView$coin_release3.setVisibility(0);
                    }
                    CoinPendantView coinPendantView8 = coinAnimatorHelper.r;
                    if (coinPendantView8 != null && (expandTimerMask$coin_release = coinPendantView8.getExpandTimerMask$coin_release()) != null) {
                        expandTimerMask$coin_release.setVisibility(0);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    final String str3 = str;
                    final CoinAnimatorHelper coinAnimatorHelper3 = coinAnimatorHelper;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03lZ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            TextView expandTimerTextView$coin_release8;
                            float f2;
                            TextView expandTimerTextView$coin_release9;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            String str4 = str3;
                            if (str4 != null) {
                                CoinAnimatorHelper coinAnimatorHelper4 = coinAnimatorHelper3;
                                CoinPendantView coinPendantView9 = coinAnimatorHelper4.r;
                                if (coinPendantView9 != null && (expandTimerTextView$coin_release9 = coinPendantView9.getExpandTimerTextView$coin_release()) != null) {
                                    expandTimerTextView$coin_release9.setText(str4);
                                }
                                CoinPendantView coinPendantView10 = coinAnimatorHelper4.r;
                                if (coinPendantView10 != null && (expandTimerTextView$coin_release8 = coinPendantView10.getExpandTimerTextView$coin_release()) != null) {
                                    if (str4.length() >= 3) {
                                        f2 = 10.0f;
                                    } else {
                                        f2 = 12.0f;
                                    }
                                    expandTimerTextView$coin_release8.setTextSize(1, f2);
                                }
                            }
                            super.onAnimationStart(animation);
                        }
                    });
                    valueAnimatorOfFloat.setDuration(167L);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showTimer text：");
                    sb.append(str);
                    campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb));
                    String str4 = str;
                    if (str4 != null) {
                        CoinAnimatorHelper coinAnimatorHelper4 = coinAnimatorHelper;
                        CoinPendantView coinPendantView9 = coinAnimatorHelper4.r;
                        if (coinPendantView9 != null && (expandTimerTextView$coin_release2 = coinPendantView9.getExpandTimerTextView$coin_release()) != null) {
                            expandTimerTextView$coin_release2.setText(str4);
                        }
                        CoinPendantView coinPendantView10 = coinAnimatorHelper4.r;
                        if (coinPendantView10 != null && (expandTimerTextView$coin_release = coinPendantView10.getExpandTimerTextView$coin_release()) != null) {
                            if (str4.length() < 3) {
                                f = 12.0f;
                            }
                            expandTimerTextView$coin_release.setTextSize(1, f);
                        }
                    }
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(coinAnimatorHelper, 321));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout
    public final void LJIILLIIL(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJIILLIIL(event);
        float y = getY() + this.u1;
        C04CA c04ca = this.p1;
        if (c04ca != null) {
            c04ca.LIZIZ(y);
        }
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout
    public final Pair<Float, Float> LJIJI(Pair<Float, Float> pair) {
        float y = getY() + this.u1;
        C04CA c04ca = this.p1;
        if (c04ca != null) {
            c04ca.LIZ(y);
        }
        return super.LJIJI(pair);
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.pen1.coi12", "com_ss_android_ugc_campaign_coin_pendant_CoinPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setInitRemainTime(long j) {
        if (j < 1) {
            this.f13768J = null;
            return;
        }
        this.f13768J = LJJIJ(j / 1000);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInitRemainTime: ");
        sb.append(j);
        sb.append(", coldStartTime: ");
        sb.append(this.f13768J);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1107590eos
    public void setOnAnimationEndListener(Function0<Unit> function0) {
        if (getCurrentViewState() == 0) {
            LottieAnimationView lottieAnimationView = this.r;
            InterfaceC1107450eoe interfaceC1107450eoe = this.W;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZJ(0L, new ALambdaS526S0200000_1(lottieAnimationView, (LottieAnimationView) function0, (Function0<Unit>) 71));
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.A;
        InterfaceC1107450eoe interfaceC1107450eoe2 = this.W;
        if (interfaceC1107450eoe2 == null) {
            return;
        }
        interfaceC1107450eoe2.LIZJ(0L, new ALambdaS526S0200000_1(lottieAnimationView2, (LottieAnimationView) function0, (Function0<Unit>) 71));
    }

    public void setRemainTime(long j) {
        InterfaceC1107450eoe interfaceC1107450eoe;
        long j2 = j / 1000;
        if (j2 == this.b1) {
            return;
        }
        String strLJJIJ = LJJIJ(j2);
        TextView textView = this.L0;
        if ((textView == null || textView.getVisibility() != 0) && (interfaceC1107450eoe = this.W) != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(this, 551));
        }
        InterfaceC1107450eoe interfaceC1107450eoe2 = this.W;
        if (interfaceC1107450eoe2 != null) {
            interfaceC1107450eoe2.LIZJ(0L, new ALambdaS178S1100000_1(this, strLJJIJ, 39));
        }
    }

    public void setToViewState(int i) {
        this.f13769O = i;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeViewStateTo: toViewState: ");
        sb.append(getToViewState());
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        C04C9 viewStateChangeListener = getViewStateChangeListener();
        if (viewStateChangeListener != null) {
            viewStateChangeListener.LIZ(i);
        }
    }

    @Override // X.InterfaceC1107500eoj
    public final void LIZLLL(int i) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDirectionChange:");
        sb.append(i);
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
        if (1 <= i && i < 3) {
            this.S = i;
            if (getCurrentViewState() == 3) {
                LJIJJLI();
                LJIJJ();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setting wrong direction:");
        sb2.append(i);
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb2));
        LJIJJ();
    }

    public final void LJJIII(final Function0<Unit> function0) {
        final float fLIZ;
        float fLIZ2;
        Animator animatorLJJIJIL;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinPendantView", "expand");
        if (getCurrentViewState() == 3) {
            campaignLogger.d("CoinPendantView", "edge expand");
            AnimatorSet animatorSet = new AnimatorSet();
            LottieAnimationView lottieAnimationView = this.r;
            if (lottieAnimationView != null) {
                fLIZ = lottieAnimationView.getWidth();
            } else {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fLIZ = C975103ko.LIZ(context, 48.0f);
            }
            View view = this.v;
            if (view != null) {
                fLIZ2 = view.getWidth();
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                fLIZ2 = C975103ko.LIZ(context2, 43.0f);
            }
            View view2 = this.v;
            if (view2 != null) {
                animatorLJJIJIL = LJJIJIL(view2, 0.0f, fLIZ2, getScreenOutsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03kB
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("edgeContainer onAnimationEnd , state:");
                        sb.append(this.a.getCurrentViewState());
                        campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                        View edgeContainer$coin_release = this.a.getEdgeContainer$coin_release();
                        if (edgeContainer$coin_release != null) {
                            edgeContainer$coin_release.setVisibility(4);
                        }
                    }
                });
                if (animatorLJJIJIL != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorLJJIJIL, new AnimatorListenerAdapter() { // from class: X.03kj
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            float f;
                            float f2;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            CampaignLogger.INSTANCE.d("CoinPendantView", "edgeContainerAnimation onAnimationEnd ");
                            final LinearLayout pendantBusinessContainer$coin_release = this.a.getPendantBusinessContainer$coin_release();
                            if (pendantBusinessContainer$coin_release != null) {
                                final CoinPendantView coinPendantView = this.a;
                                float f3 = fLIZ;
                                final Function0<Unit> function02 = function0;
                                pendantBusinessContainer$coin_release.clearAnimation();
                                if (coinPendantView.getCurrentFloatingState() == 1) {
                                    f = -f3;
                                } else {
                                    f = f3;
                                }
                                CoinPendantView.LJJIJIL(pendantBusinessContainer$coin_release, f, f3, coinPendantView.getScreenInsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03kX
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                        super.onAnimationCancel(animation2);
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                        super.onAnimationEnd(animation2);
                                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("pendantBusinessContainer onAnimationEnd , state:");
                                        sb.append(coinPendantView.getCurrentViewState());
                                        campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                        super.onAnimationStart(animation2);
                                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("pendantBusinessContainer onAnimationStart , state:");
                                        sb.append(coinPendantView.getCurrentViewState());
                                        campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                                        pendantBusinessContainer$coin_release.setVisibility(0);
                                    }
                                }).start();
                                View expandContainer = coinPendantView.getExpandContainer();
                                if (expandContainer != null) {
                                    expandContainer.clearAnimation();
                                }
                                coinPendantView.LJIJJ();
                                final View expandContainer2 = coinPendantView.getExpandContainer();
                                if (expandContainer2 != null) {
                                    if (coinPendantView.getCurrentFloatingState() == 1) {
                                        f2 = -f3;
                                    } else {
                                        f2 = f3;
                                    }
                                    CoinPendantView.LJJIJIL(expandContainer2, f2, f3, coinPendantView.getScreenInsideOrientation(), new AnimatorListenerAdapter() { // from class: X.03ki
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            super.onAnimationCancel(animation2);
                                            Function0<Unit> function03 = function02;
                                            if (function03 != null) {
                                                function03.invoke();
                                            }
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            super.onAnimationEnd(animation2);
                                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("pendantContainer onAnimationEnd , state:");
                                            sb.append(coinPendantView.getCurrentViewState());
                                            campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                                            InterfaceC974703kk interfaceC974703kk = coinPendantView.P;
                                            if (interfaceC974703kk != null) {
                                                interfaceC974703kk.onAnimationEnd();
                                            }
                                            Function0<Unit> function03 = function02;
                                            if (function03 != null) {
                                                function03.invoke();
                                            }
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            super.onAnimationStart(animation2);
                                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("pendantContainer onAnimationStart , state:");
                                            sb.append(coinPendantView.getCurrentViewState());
                                            campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb));
                                            if (C04CE.LIZIZ.showCenterInExpand()) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("pendantBusinessContainer onAnimationStart , state:");
                                                sb2.append(coinPendantView.getCurrentViewState());
                                                sb2.append(", need show business");
                                                campaignLogger2.d("CoinPendantView", StringBuilderCache.release(sb2));
                                                return;
                                            }
                                            expandContainer2.setVisibility(0);
                                        }
                                    }).start();
                                }
                            }
                        }
                    });
                }
            } else {
                animatorLJJIJIL = null;
            }
            animatorSet.playSequentially(animatorLJJIJIL);
            animatorSet.start();
            InterfaceC974703kk interfaceC974703kk = this.P;
            if (interfaceC974703kk != null) {
                interfaceC974703kk.onAnimationStart();
            }
        }
    }

    public final String LJJIJ(long j) {
        String strValueOf;
        String strValueOf2;
        this.b1 = j;
        if (j < 0) {
            return "";
        }
        long j2 = 60;
        long j3 = j % j2;
        long j4 = j / j2;
        if (j3 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j3);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(j3);
        }
        if (j4 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j4);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(j4);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf2);
        sb3.append(':');
        sb3.append(strValueOf);
        return StringBuilderCache.release(sb3);
    }

    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g1 = new ALambdaS909S0100000_25(listener, 253);
        View view = this.u;
        if (view != null) {
            C1034203uL.LIZJ(2000L, view, new ALambdaS885S0100000_1(this, 332));
        }
        ImageView imageView = this.f13770t;
        if (imageView != null) {
            C1034203uL.LIZJ(2000L, imageView, new ALambdaS474S0200000_1(this, listener, 45));
        }
        ImageView imageView2 = this.V0;
        if (imageView2 != null) {
            C1034203uL.LIZJ(2000L, imageView2, new ALambdaS474S0200000_1(this, listener, 46));
        }
        View view2 = this.v;
        if (view2 != null) {
            C1034203uL.LIZJ(500L, view2, new ALambdaS474S0200000_1(this, listener, 47));
        }
    }

    public void setCurrentViewState(int i) {
        String str;
        this.R = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeViewStateTo:");
        int currentViewState = getCurrentViewState();
        if (currentViewState != 0) {
            if (currentViewState != 3) {
                str = "error";
            } else {
                str = "edge";
            }
        } else {
            str = "expanded";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeViewStateTo: currentViewState: ");
        sb2.append(getCurrentViewState());
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb2));
        C04C9 viewStateChangeListener = getViewStateChangeListener();
        if (viewStateChangeListener != null) {
            viewStateChangeListener.onChange(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CoinPendantView(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.pendant.CoinPendantView.<init>(android.content.Context):void");
    }

    public final void LJJIJL(float f, float f2) {
        clearAnimation();
        if (getTranslationX() == 0.0f) {
            setTranslationX(f);
        }
        if (getTranslationY() == 0.0f) {
            setTranslationY(f2);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("translationTo: x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
    }

    public final void LJJ(final View.OnClickListener onClickListener, final View view) {
        LottieAnimationView lottieAnimationView;
        if (getCurrentViewState() == 0) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEdgeEnabled, expand state, isBonusPlaying: ");
            sb.append(this.K);
            campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
            if (this.K && (lottieAnimationView = this.r) != null && lottieAnimationView.isAnimating()) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                LottieAnimationView lottieAnimationView2 = this.r;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.04C5
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element) {
                                booleanRef2.element = true;
                                CampaignLogger.INSTANCE.d("CoinPendantView", "closeBtn onAnimationCancel");
                                LottieAnimationView expandLottieView = this.getExpandLottieView();
                                if (expandLottieView != null) {
                                    expandLottieView.removeAnimatorListener(this);
                                }
                                this.LJJII();
                                this.LJJIIZ();
                                onClickListener.onClick(view);
                            }
                            super.onAnimationCancel(animation);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element) {
                                booleanRef2.element = true;
                                CampaignLogger.INSTANCE.d("CoinPendantView", "closeBtn onAnimEnd");
                                LottieAnimationView expandLottieView = this.getExpandLottieView();
                                if (expandLottieView != null) {
                                    expandLottieView.removeAnimatorListener(this);
                                }
                                this.LJJII();
                                this.LJJIIZ();
                                onClickListener.onClick(view);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element) {
                                booleanRef2.element = true;
                                CampaignLogger.INSTANCE.d("CoinPendantView", "closeBtn onAnimationRepeat");
                                LottieAnimationView expandLottieView = this.getExpandLottieView();
                                if (expandLottieView != null) {
                                    expandLottieView.removeAnimatorListener(this);
                                }
                                this.LJJII();
                                this.LJJIIZ();
                                onClickListener.onClick(view);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            campaignLogger.d("CoinPendantView", "closeBtn not animating");
            LJJII();
            LJJIIZ();
            onClickListener.onClick(view);
        }
    }

    @Override // X.InterfaceC1107500eoj
    public final void changePendantStatus(int i, String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePendantStatus, status=");
        sb.append(i);
        sb.append(", enterFrom=");
        sb.append(enterFrom);
        campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                campaignLogger.i("CoinPendantView", "changePendantToEdge");
                LJJII();
                LJJIIZ();
            }
        } else {
            campaignLogger.i("CoinPendantView", "changePendantToExpand");
            LJJIII(null);
            LJJIIZI();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (i == 0) {
            str = "open";
        } else {
            str = "fold";
        }
        eventMapBuilderNewBuilder.appendParam("body_status", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_body_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobPendantStatusSwitch", "(ILjava/lang/String;)V", "0");
    }

    public final void LJJIJLIJ(View view, C04CH c04ch) {
        String strLIZJ;
        String strLIZIZ;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinPendantView", "tryShowSnackBar");
        if (c04ch.LIZLLL() == null) {
            return;
        }
        C04C6 c04c6LIZLLL = c04ch.LIZLLL();
        if (c04c6LIZLLL != null) {
            strLIZJ = c04c6LIZLLL.LIZJ();
        } else {
            strLIZJ = null;
        }
        Context context = getContext();
        if (strLIZJ != null && strLIZJ.length() != 0 && (context instanceof FragmentActivity)) {
            C04C6 c04c6LIZLLL2 = c04ch.LIZLLL();
            if (c04c6LIZLLL2 == null || (strLIZIZ = c04c6LIZLLL2.LIZIZ()) == null) {
                strLIZIZ = "gold_pendant_close_snack_bar";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("snack_bar_name", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("position", "feed");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("task_snack_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobTaskSnackBarShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            CoinHideManager.LIZJ(strLIZIZ);
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder((Activity) context, NoticeBizProxy.INSTANCE.LJIIJJI());
            builder.setAutoSwitchDayNight(true);
            builder.setDuration(5000L);
            builder.setLeftIconAttrs(AFLambdaS353S0000000_1.get$arr$(465));
            builder.setLeftTextAttrs(new ALambdaS52S1000000_1(strLIZJ, 23));
            builder.setRightTextAttrs(new ALambdaS885S0100000_1(c04ch, 333));
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(466));
            builder.setPopViewClickAction(new ALambdaS37S1300000_2(this, view, c04ch, strLIZIZ, 4));
            builder.build().show();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowSnackBar, snackBarText=");
        sb.append(strLIZJ);
        campaignLogger.e("CoinPendantView", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1107590eos
    public final void LJIIJJI(String text, final Function0<Unit> function0) {
        final List<Integer> list;
        final LottieAnimationView lottieAnimationView;
        final TextView textView;
        Integer numValueOf;
        float endFrame;
        Intrinsics.checkNotNullParameter(text, "text");
        this.K = true;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playBonusAnim: ");
        sb.append(text);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (getCurrentViewState() != 3 && getCurrentViewState() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playBonusAnim: but not in coin state ,current is ");
            sb2.append(getCurrentViewState());
            campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb2));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (this.L) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("playBonusAnim: but business need interceptShowBonus interceptShowBonus:");
            sb3.append(this.L);
            campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb3));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (getCurrentViewState() == 3) {
            list = this.H;
        } else {
            list = this.B;
        }
        if (getCurrentViewState() == 3) {
            lottieAnimationView = this.A;
        } else {
            lottieAnimationView = this.r;
        }
        if (getCurrentViewState() == 3) {
            textView = this.z;
        } else {
            textView = this.s;
        }
        if (list != null && lottieAnimationView != null && getVisibility() == 0) {
            if (textView != null) {
                textView.setText(text);
                textView.setVisibility(4);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("playBonusAnim: ");
            sb4.append(text);
            sb4.append(" currentViewState: ");
            sb4.append(getCurrentViewState());
            campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb4));
            final CoinAnimatorHelper coinAnimatorHelper = this.I;
            if (coinAnimatorHelper != null) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.removeAllAnimatorListeners();
                lottieAnimationView.removeAllUpdateListeners();
                final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03qL
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        C1107700ep3.LIZLLL("start");
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "playBonusAnim onAnimationCancel");
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            textView2.setAlpha(0.0f);
                        }
                        lottieAnimationView.removeAnimatorListener(this);
                        super.onAnimationCancel(animation);
                        C1107700ep3.LIZLLL("cancel");
                        CoinPendantView coinPendantView = coinAnimatorHelper.r;
                        if (coinPendantView != null) {
                            coinPendantView.setBonusPlaying(false);
                        }
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef3.element) {
                            super.onAnimationEnd(animation);
                            C1107700ep3.LIZLLL("end");
                            booleanRef3.element = true;
                            CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "playBonusAnim onAnimationEnd");
                            lottieAnimationView.pauseAnimation();
                            lottieAnimationView.setMinAndMaxFrame(0, list.get(0).intValue());
                            lottieAnimationView.playAnimation();
                            lottieAnimationView.setFrame(0);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                        CoinPendantView coinPendantView = coinAnimatorHelper.r;
                        if (coinPendantView != null) {
                            coinPendantView.setBonusPlaying(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Ref.BooleanRef booleanRef4 = booleanRef3;
                        if (!booleanRef4.element) {
                            booleanRef4.element = true;
                            super.onAnimationRepeat(animation);
                            C1107700ep3.LIZLLL("repeat");
                            CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "playBonusAnim onAnimationRepeat");
                            lottieAnimationView.pauseAnimation();
                            lottieAnimationView.setMinAndMaxFrame(0, list.get(0).intValue());
                            lottieAnimationView.playAnimation();
                            lottieAnimationView.setFrame(0);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                        CoinPendantView coinPendantView = coinAnimatorHelper.r;
                        if (coinPendantView != null) {
                            coinPendantView.setBonusPlaying(false);
                        }
                    }
                });
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("playBonusAnim is edge: ");
                CoinPendantView coinPendantView = coinAnimatorHelper.r;
                if (coinPendantView != null) {
                    numValueOf = Integer.valueOf(coinPendantView.getCurrentViewState());
                } else {
                    numValueOf = null;
                }
                sb5.append(numValueOf);
                campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb5));
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                final List<Integer> list2 = list;
                final TextView textView2 = textView;
                lottieAnimationView.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03k8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        boolean z;
                        TextView textView3;
                        TextView textView4;
                        Intrinsics.checkNotNullParameter(it, "it");
                        CoinPendantView coinPendantView2 = coinAnimatorHelper.r;
                        if (coinPendantView2 != null && coinPendantView2.getCurrentViewState() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (lottieAnimationView2.getFrame() >= list2.get(1).intValue() && lottieAnimationView2.getFrame() < list2.get(2).intValue()) {
                                TextView textView5 = textView2;
                                if (textView5 != null && textView5.getVisibility() == 4 && (textView4 = textView2) != null) {
                                    textView4.setVisibility(0);
                                }
                                Ref.BooleanRef booleanRef4 = booleanRef;
                                if (!booleanRef4.element) {
                                    booleanRef4.element = true;
                                    CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "lottie frame larger to frameConfig[1] smaller than frameConfig[2]");
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "scaleX", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView2, "scaleY", 0.0f, 1.0f);
                                    objectAnimatorOfFloat3.setDuration(740L);
                                    objectAnimatorOfFloat2.setDuration(740L);
                                    objectAnimatorOfFloat.setDuration(150L);
                                    objectAnimatorOfFloat3.setInterpolator(new Interpolator() { // from class: X.03k9
                                        @Override // android.animation.TimeInterpolator
                                        public final float getInterpolation(float f) {
                                            if (f < 0.0487f) {
                                                return (f / 0.0487f) * 0.323f;
                                            }
                                            if (f < 0.09756f) {
                                                return (((f - 0.0487f) / 0.048860002f) * 0.462f) + 0.323f;
                                            }
                                            if (f < 0.14634f) {
                                                return (((f - 0.09756f) / 0.048779994f) * 0.29000002f) + 0.785f;
                                            }
                                            if (f < 0.19512f) {
                                                return (((f - 0.14634f) / 0.04878001f) * 0.024999976f) + 1.075f;
                                            }
                                            if (f < 0.39024f) {
                                                return (((f - 0.19512f) / 0.19512f) * (-0.12400001f)) + 1.1f;
                                            }
                                            if (f < 0.59349f) {
                                                return (((f - 0.39024f) / 0.20324999f) * 0.02700001f) + 0.976f;
                                            }
                                            if (f < 0.78861f) {
                                                return (((f - 0.59349f) / 0.19511998f) * (-0.004000008f)) + 1.003f;
                                            }
                                            if (f < 0.99186f) {
                                                return (((f - 0.78861f) / 0.20324999f) * (-0.003000021f)) + 1.003f;
                                            }
                                            return 1.0f;
                                        }
                                    });
                                    objectAnimatorOfFloat2.setInterpolator(new Interpolator() { // from class: X.03k9
                                        @Override // android.animation.TimeInterpolator
                                        public final float getInterpolation(float f) {
                                            if (f < 0.0487f) {
                                                return (f / 0.0487f) * 0.323f;
                                            }
                                            if (f < 0.09756f) {
                                                return (((f - 0.0487f) / 0.048860002f) * 0.462f) + 0.323f;
                                            }
                                            if (f < 0.14634f) {
                                                return (((f - 0.09756f) / 0.048779994f) * 0.29000002f) + 0.785f;
                                            }
                                            if (f < 0.19512f) {
                                                return (((f - 0.14634f) / 0.04878001f) * 0.024999976f) + 1.075f;
                                            }
                                            if (f < 0.39024f) {
                                                return (((f - 0.19512f) / 0.19512f) * (-0.12400001f)) + 1.1f;
                                            }
                                            if (f < 0.59349f) {
                                                return (((f - 0.39024f) / 0.20324999f) * 0.02700001f) + 0.976f;
                                            }
                                            if (f < 0.78861f) {
                                                return (((f - 0.59349f) / 0.19511998f) * (-0.004000008f)) + 1.003f;
                                            }
                                            if (f < 0.99186f) {
                                                return (((f - 0.78861f) / 0.20324999f) * (-0.003000021f)) + 1.003f;
                                            }
                                            return 1.0f;
                                        }
                                    });
                                    final TextView textView6 = textView2;
                                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.03ii
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            TextView textView7 = textView6;
                                            if (textView7 != null) {
                                                textView7.setAlpha(0.0f);
                                            }
                                            TextView textView8 = textView6;
                                            if (textView8 != null) {
                                                textView8.setScaleX(0.0f);
                                            }
                                            TextView textView9 = textView6;
                                            if (textView9 != null) {
                                                textView9.setScaleY(0.0f);
                                            }
                                            super.onAnimationStart(animation);
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation, boolean z2) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            onAnimationEnd(animation);
                                        }
                                    });
                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2);
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            if (lottieAnimationView2.getFrame() >= list2.get(2).intValue()) {
                                Ref.BooleanRef booleanRef5 = booleanRef2;
                                if (booleanRef5.element) {
                                    return;
                                }
                                booleanRef.element = false;
                                booleanRef5.element = true;
                                CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "lottie frame larger than frameConfig[2]");
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.0f, 0.0f);
                                objectAnimatorOfFloat6.setDuration(350L);
                                objectAnimatorOfFloat5.setDuration(350L);
                                objectAnimatorOfFloat4.setDuration(200L);
                                objectAnimatorOfFloat6.setInterpolator(new InterpolatorC836940Wld(1.0f, 0.0f, 1.0f, 1.0f));
                                objectAnimatorOfFloat5.setInterpolator(new InterpolatorC836940Wld(1.0f, 0.0f, 1.0f, 1.0f));
                                final TextView textView7 = textView2;
                                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new AnimatorListenerAdapter() { // from class: X.03id
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationEnd(animation);
                                        TextView textView8 = textView7;
                                        if (textView8 != null) {
                                            textView8.setVisibility(4);
                                        }
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        TextView textView8 = textView7;
                                        if (textView8 != null) {
                                            textView8.setAlpha(1.0f);
                                        }
                                        TextView textView9 = textView7;
                                        if (textView9 != null) {
                                            textView9.setScaleX(1.0f);
                                        }
                                        TextView textView10 = textView7;
                                        if (textView10 != null) {
                                            textView10.setScaleY(1.0f);
                                        }
                                        super.onAnimationStart(animation);
                                    }
                                });
                                animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat5);
                                animatorSet2.start();
                                return;
                            }
                            TextView textView8 = textView2;
                            if (textView8 == null) {
                                return;
                            }
                            textView8.setVisibility(4);
                            return;
                        }
                        if (lottieAnimationView2.getFrame() < list2.get(1).intValue()) {
                            TextView textView9 = textView2;
                            if (textView9 != null) {
                                textView9.setAlpha(1.0f);
                            }
                            TextView textView10 = textView2;
                            if (textView10 != null) {
                                textView10.setScaleX(1.0f);
                            }
                            TextView textView11 = textView2;
                            if (textView11 != null) {
                                textView11.setScaleY(1.0f);
                            }
                            TextView textView12 = textView2;
                            if (textView12 == null) {
                                return;
                            }
                            textView12.setVisibility(4);
                            return;
                        }
                        if (lottieAnimationView2.getFrame() < list2.get(2).intValue() && lottieAnimationView2.getFrame() >= list2.get(1).intValue()) {
                            TextView textView13 = textView2;
                            if (textView13 == null || textView13.getVisibility() != 4 || (textView3 = textView2) == null) {
                                return;
                            }
                            textView3.setVisibility(0);
                            return;
                        }
                        TextView textView14 = textView2;
                        if (textView14 == null) {
                            return;
                        }
                        textView14.setVisibility(4);
                    }
                });
                LottieComposition composition = lottieAnimationView.getComposition();
                if (composition != null) {
                    endFrame = composition.getEndFrame();
                } else {
                    endFrame = 10000.0f;
                }
                lottieAnimationView.pauseAnimation();
                lottieAnimationView.setMinAndMaxFrame(list.get(0).intValue(), (int) endFrame);
                lottieAnimationView.setRepeatCount(0);
                lottieAnimationView.setFrame(list.get(0).intValue());
                lottieAnimationView.playAnimation();
                return;
            }
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
        this.K = false;
    }

    public final void LJJIFFI(View.OnClickListener onClickListener, View view) {
        C04CH c04chLIZIZ;
        C1107600eot c1107600eot;
        C0CZE c0czeLIZJ;
        C1107600eot c1107600eot2;
        C1107680ep1 c1107680ep1LIZIZ;
        Integer numLIZJ;
        C1107600eot c1107600eot3;
        C1107680ep1 c1107680ep1LIZIZ2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinPendantView", "onCloseBtnClicked");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        int iIntValue = 1;
        jSONObject.put("is_close_click", true);
        EventCenter.enqueueEvent(new Event("coin_pendant_click_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107600eot3 = (C1107600eot) interfaceC1103330ei0.getValue()) != null && (c1107680ep1LIZIZ2 = c1107600eot3.LIZIZ()) != null) {
            c04chLIZIZ = c1107680ep1LIZIZ2.LIZIZ();
        } else {
            c04chLIZIZ = null;
        }
        if (!C04CE.LIZIZ.interceptCloseClick(view)) {
            if (c04chLIZIZ != null) {
                campaignLogger.i("CoinPendantView", "doPendantClose");
                Integer numLIZ = c04chLIZIZ.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    Integer numLIZIZ = c04chLIZIZ.LIZIZ();
                    if (numLIZIZ != null) {
                        iIntValue = numLIZIZ.intValue();
                    }
                    CoinHideManager.LIZIZ(iIntValue, new ALambdaS82S0400000_1(this, view, c04chLIZIZ, onClickListener, 1), false);
                    return;
                }
                LJJ(onClickListener, view);
                LJJIJLIJ(view, c04chLIZIZ);
                return;
            }
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj3 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj3 instanceof C0UKK)) {
                obj3 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
            if (interfaceC1103330ei02 != null && (c1107600eot2 = (C1107600eot) interfaceC1103330ei02.getValue()) != null && (c1107680ep1LIZIZ = c1107600eot2.LIZIZ()) != null && (numLIZJ = c1107680ep1LIZIZ.LIZJ()) != null && numLIZJ.intValue() == 1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title("确认关闭「看视频赚金币」吗？");
                duxAlertDialogBuilder.message("关闭后，无法继续获得看视频金币收益");
                duxAlertDialogBuilder.positiveButton("确认", new ALambdaS938S0100000_1(this, 27));
                duxAlertDialogBuilder.negativeButton("取消", new ALambdaS938S0100000_1(this, 28));
                duxAlertDialogBuilder.forceHideCloseIcon(true);
                DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                duxAlertDialogBuild.setCanceledOnTouchOutside(false);
                duxAlertDialogBuild.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04CW
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        String strLJI;
                        C1107600eot c1107600eot4;
                        C1039703vE.LIZ.getClass();
                        Object obj4 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                        if (obj4 == null) {
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("inject not found: ");
                            sb3.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                        }
                        if (!(obj4 instanceof C0UKK)) {
                            obj4 = null;
                        }
                        InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj4;
                        if (interfaceC1103330ei03 == null || (c1107600eot4 = (C1107600eot) interfaceC1103330ei03.getValue()) == null || (strLJI = c1107600eot4.LJI()) == null) {
                            strLJI = "";
                        }
                        C1107610eou.LJIIIIZZ(strLJI);
                        this.a.setAlpha(0.5f);
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
                onClickListener.onClick(view);
                return;
            }
            Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj4 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (obj4 instanceof C0UKK) {
                obj2 = obj4;
            }
            InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei03 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei03.getValue()) != null && (c0czeLIZJ = c1107600eot.LIZJ()) != null && true == c0czeLIZJ.LIZ()) {
                LJJ(onClickListener, view);
            } else {
                campaignLogger.d("CoinPendantView", "not isEdgeEnabled, expand state");
                onClickListener.onClick(view);
            }
        }
    }

    @Override // X.InterfaceC1107590eos
    public final void LIZ(final String jsonPath, final String assetDir, final List<Integer> frameConfig) {
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(frameConfig, "frameConfig");
        this.F = jsonPath;
        this.G = assetDir;
        this.H = frameConfig;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEdgeLottieResource: currentViewState=");
        sb.append(getCurrentViewState());
        sb.append(", ");
        sb.append(frameConfig);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (getToViewState() == 0 || getToViewState() == 3) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinPendantView$setEdgeLottieResource$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJJIJIIJI(jsonPath, assetDir, frameConfig, true);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Task.callInBackground(new ACallableS389S0100000_1(function0, 40));
            } else {
                function0.invoke();
            }
        }
    }

    @Override // X.InterfaceC1107590eos
    public final void LJFF(final String jsonPath, final String assetDir, final List<Integer> frameConfig) {
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(frameConfig, "frameConfig");
        this.C = jsonPath;
        this.D = assetDir;
        this.E = frameConfig;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExpandedLottieResource: currentViewState=");
        sb.append(getCurrentViewState());
        sb.append(", toViewState: ");
        sb.append(getToViewState());
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (getToViewState() == 0 || getToViewState() == 3) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03un
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj instanceof InterfaceC1106530enA)) {
                        obj = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                    if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
                        TextView expandTimerTextView$coin_release = this.a.getExpandTimerTextView$coin_release();
                        if (expandTimerTextView$coin_release != null) {
                            expandTimerTextView$coin_release.setText("");
                        }
                        TextView expandTimerTextView$coin_release2 = this.a.getExpandTimerTextView$coin_release();
                        if (expandTimerTextView$coin_release2 != null) {
                            expandTimerTextView$coin_release2.setVisibility(8);
                        }
                        TextView expandTimerTextView$coin_release3 = this.a.getExpandTimerTextView$coin_release();
                        if (expandTimerTextView$coin_release3 != null) {
                            expandTimerTextView$coin_release3.setVisibility(8);
                        }
                    }
                }
            });
            final boolean z = false;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinPendantView$setLottie$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJJIJIIJI(jsonPath, assetDir, frameConfig, z);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Task.callInBackground(new ACallableS389S0100000_1(function0, 40));
            } else {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0fei] */
    public final void LJJIJIIJI(String str, final String str2, final List list, final boolean z) {
        final LottieAnimationView lottieAnimationView;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLottieInner isEdge: ");
        sb.append(z);
        campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
        if (z) {
            lottieAnimationView = this.A;
        } else {
            lottieAnimationView = this.r;
        }
        if (lottieAnimationView == null) {
            return;
        }
        if (list.size() < 3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ordinary lottie frameConfig.size < 3， ");
            sb2.append(list);
            campaignLogger.e("CoinPendantView", StringBuilderCache.release(sb2));
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            if (z) {
                this.H = list;
            } else {
                this.B = list;
            }
            final ?? r8 = new ImageAssetDelegate() { // from class: X.0fei
                @Override // com.airbnb.lottie.ImageAssetDelegate
                public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                    if (lottieImageAsset == null) {
                        return null;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = this.a.getContext().getApplicationContext().getResources().getDisplayMetrics().densityDpi;
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(str2, lottieImageAsset.getFileName()).getPath(), options);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.pen1.CoinPendantView$setLottieInner$delegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                        CampaignLogger.INSTANCE.e("CoinPendantView", "setLottie fetchBitmap: " + e);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    }
                }
            };
            try {
                C1107700ep3.LIZJ("start", "");
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(file), str);
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.03uT
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        final LottieComposition lottieComposition = (LottieComposition) obj;
                        final CoinPendantView coinPendantView = this.LIZ;
                        final boolean z2 = z;
                        final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        final C1139730fei c1139730fei = r8;
                        final List<Integer> list2 = list;
                        TimonTransmit.android_view_View_post(coinPendantView, new Runnable() { // from class: X.03uS
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r4 = this;
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r0 = r1
                                    int r0 = r0.getToViewState()
                                    if (r0 == 0) goto L11
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r0 = r1
                                    int r1 = r0.getToViewState()
                                    r0 = 3
                                    if (r1 != r0) goto Lac
                                L11:
                                    com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "setImageAssetDelegate isEdge:"
                                    r1.append(r0)
                                    boolean r0 = r2
                                    r1.append(r0)
                                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    java.lang.String r0 = "CoinPendantView"
                                    r2.d(r0, r1)
                                    com.airbnb.lottie.LottieAnimationView r1 = r3
                                    X.0fei r0 = r4
                                    r1.setImageAssetDelegate(r0)
                                    com.airbnb.lottie.LottieAnimationView r1 = r3
                                    com.airbnb.lottie.LottieComposition r0 = r5
                                    r1.setComposition(r0)
                                    java.lang.String r1 = "done"
                                    java.lang.String r0 = ""
                                    X.C1107700ep3.LIZJ(r1, r0)
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r1 = r1
                                    int r0 = r1.getToViewState()
                                    r1.setCurrentViewState(r0)
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r0 = r1
                                    com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper r2 = r0.I
                                    if (r2 == 0) goto L86
                                    java.util.List<java.lang.Integer> r3 = r6
                                    boolean r1 = r2
                                    java.lang.String r0 = "frameConfig"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                                    if (r1 == 0) goto Lad
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r0 = r2.r
                                    if (r0 == 0) goto L86
                                    com.airbnb.lottie.LottieAnimationView r2 = r0.getEdgeLottieView()
                                L61:
                                    r1 = 0
                                    if (r2 == 0) goto L86
                                    r2.setRepeatCount(r1)
                                    r2.cancelAnimation()
                                    r2.removeAllAnimatorListeners()
                                    r2.removeAllUpdateListeners()
                                    r2.setFrame(r1)
                                    r2.pauseAnimation()
                                    java.lang.Object r0 = r3.get(r1)
                                    java.lang.Number r0 = (java.lang.Number) r0
                                    int r0 = r0.intValue()
                                    r2.setMinAndMaxFrame(r1, r0)
                                    r2.playAnimation()
                                L86:
                                    r0 = 2
                                    float[] r0 = new float[r0]
                                    r0 = {x00b6: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
                                    android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r0)
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r2 = r1
                                    r0 = 1000(0x3e8, double:4.94E-321)
                                    r3.setDuration(r0)
                                    Y.AUListenerS189S0100000_1 r1 = new Y.AUListenerS189S0100000_1
                                    r0 = 325(0x145, float:4.55E-43)
                                    r1.<init>(r2, r0)
                                    r3.addUpdateListener(r1)
                                    X.03jE r0 = new X.03jE
                                    r0.<init>()
                                    t.TimonTransmit.android_animation_Animator_addListener(r3, r0)
                                    r3.start()
                                Lac:
                                    return
                                Lad:
                                    com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r0 = r2.r
                                    if (r0 == 0) goto L86
                                    com.airbnb.lottie.LottieAnimationView r2 = r0.getExpandLottieView()
                                    goto L61
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1034903uS.run():void");
                            }
                        });
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.03uU
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        Throwable th = (Throwable) obj;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("changeLottieRes: ");
                        sb3.append(th);
                        campaignLogger2.i("CoinPendantView", StringBuilderCache.release(sb3));
                        C1107700ep3.LIZJ("failed", th.toString());
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.pen1.coi12", "selotinn", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Exception when access json file ");
                sb3.append(e);
                campaignLogger2.e("CoinPendantView", StringBuilderCache.release(sb3));
                C1107700ep3.LIZJ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("json file ");
        sb4.append(str);
        sb4.append(" not exist, don't change lottie resource");
        campaignLogger.w("CoinPendantView", StringBuilderCache.release(sb4));
    }

    public final void LJJIJIIJIL(final String str, final String str2, Function0 function0, final Function0 function02) {
        boolean z;
        ConstraintLayout expandBubbleLayout;
        final CoinAnimatorHelper coinAnimatorHelper = this.I;
        if (coinAnimatorHelper != null) {
            CoinPendantView coinPendantView = coinAnimatorHelper.r;
            if (coinPendantView != null && coinPendantView.getCurrentViewState() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "edge bubble not show");
                return;
            }
            if (C04CE.LIZIZ.eventHelper().LJII()) {
                CampaignLogger.INSTANCE.d("CoinAnimatorHelper", "business bubble show, not show this bubble,return");
                return;
            }
            CoinPendantView coinPendantView2 = coinAnimatorHelper.r;
            if (coinPendantView2 != null && (expandBubbleLayout = coinPendantView2.getExpandBubbleLayout()) != null && expandBubbleLayout.getVisibility() == 0) {
                return;
            }
            final ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(coinAnimatorHelper, (CoinAnimatorHelper) function0, (Function0<Unit>) 69);
            final ALambdaS526S0200000_1 aLambdaS526S0200000_12 = new ALambdaS526S0200000_1(coinAnimatorHelper, (CoinAnimatorHelper) function0, (Function0<Unit>) 70);
            final ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(coinAnimatorHelper, 540);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShowBubbleWithAnimation: title=");
            sb.append(str);
            sb.append(" , subTitle=");
            sb.append(str2);
            campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb));
            CoinPendantView coinPendantView3 = coinAnimatorHelper.r;
            if (coinPendantView3 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(coinPendantView3, new Runnable() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper$onShowBubbleWithAnimation$4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fLIZ;
                    CoinPendantView coinPendantView4;
                    ConstraintLayout expandBubbleLayout2;
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2;
                    ViewGroup.LayoutParams layoutParams3;
                    Integer numValueOf;
                    TextView expandSubTitleView;
                    TextView expandTitleView;
                    TextView expandSubTitleView2;
                    TextView expandTitleView2;
                    TextView expandSubTitleView3;
                    TextView expandTitleView3;
                    TextView expandSubTitleView4;
                    TextView expandTitleView4;
                    int measuredWidth;
                    int measuredWidth2;
                    TextView expandSubTitleView5;
                    TextView expandTitleView5;
                    TextView expandSubTitleView6;
                    TextView expandTitleView6;
                    TextView expandSubTitleView7;
                    TextView expandTitleView7;
                    CoinPendantView coinPendantView5 = coinAnimatorHelper.r;
                    if (coinPendantView5 != null && (expandTitleView7 = coinPendantView5.getExpandTitleView()) != null) {
                        C10739041u.LIZ(expandTitleView7, str);
                    }
                    CoinPendantView coinPendantView6 = coinAnimatorHelper.r;
                    if (coinPendantView6 != null && (expandSubTitleView7 = coinPendantView6.getExpandSubTitleView()) != null) {
                        C10739041u.LIZ(expandSubTitleView7, str2);
                    }
                    CoinAnimatorHelper coinAnimatorHelper2 = coinAnimatorHelper;
                    CoinPendantView coinPendantView7 = coinAnimatorHelper2.r;
                    if (coinPendantView7 != null) {
                        Context context = coinPendantView7.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        int iLIZ = (int) C975103ko.LIZ(context, 128.0f);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        CoinPendantView coinPendantView8 = coinAnimatorHelper2.r;
                        if (coinPendantView8 != null && (expandTitleView6 = coinPendantView8.getExpandTitleView()) != null) {
                            expandTitleView6.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        CoinPendantView coinPendantView9 = coinAnimatorHelper2.r;
                        if (coinPendantView9 != null && (expandSubTitleView6 = coinPendantView9.getExpandSubTitleView()) != null) {
                            expandSubTitleView6.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        CoinPendantView coinPendantView10 = coinAnimatorHelper2.r;
                        if (coinPendantView10 != null && (expandTitleView5 = coinPendantView10.getExpandTitleView()) != null) {
                            measuredWidth = expandTitleView5.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                        CoinPendantView coinPendantView11 = coinAnimatorHelper2.r;
                        if (coinPendantView11 != null && (expandSubTitleView5 = coinPendantView11.getExpandSubTitleView()) != null) {
                            measuredWidth2 = expandSubTitleView5.getMeasuredWidth();
                        } else {
                            measuredWidth2 = 0;
                        }
                        int iMax = Math.max(measuredWidth, measuredWidth2);
                        Context context2 = coinPendantView7.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        coinAnimatorHelper2.s = Math.max(iMax + ((int) C975103ko.LIZ(context2, 68.0f)), iLIZ);
                    }
                    CoinAnimatorHelper coinAnimatorHelper3 = coinAnimatorHelper;
                    CoinPendantView coinPendantView12 = coinAnimatorHelper3.r;
                    if (coinPendantView12 != null) {
                        Context context3 = coinPendantView12.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        int iLIZ2 = (int) C975103ko.LIZ(context3, 10.0f);
                        CoinPendantView coinPendantView13 = coinAnimatorHelper3.r;
                        ViewGroup.LayoutParams layoutParams4 = null;
                        if (coinPendantView13 != null && (expandTitleView4 = coinPendantView13.getExpandTitleView()) != null) {
                            layoutParams = expandTitleView4.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                            CoinPendantView coinPendantView14 = coinAnimatorHelper3.r;
                            if (coinPendantView14 != null && (expandSubTitleView4 = coinPendantView14.getExpandSubTitleView()) != null) {
                                layoutParams2 = expandSubTitleView4.getLayoutParams();
                            } else {
                                layoutParams2 = null;
                            }
                            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                                CoinPendantView coinPendantView15 = coinAnimatorHelper3.r;
                                if (coinPendantView15 != null && (expandTitleView3 = coinPendantView15.getExpandTitleView()) != null) {
                                    layoutParams3 = expandTitleView3.getLayoutParams();
                                } else {
                                    layoutParams3 = null;
                                }
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                                CoinPendantView coinPendantView16 = coinAnimatorHelper3.r;
                                if (coinPendantView16 != null && (expandSubTitleView3 = coinPendantView16.getExpandSubTitleView()) != null) {
                                    layoutParams4 = expandSubTitleView3.getLayoutParams();
                                }
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                                CoinPendantView coinPendantView17 = coinAnimatorHelper3.r;
                                if (coinPendantView17 != null && (numValueOf = Integer.valueOf(coinPendantView17.getCurrentFloatingState())) != null) {
                                    if (numValueOf.intValue() == 1) {
                                        if (marginLayoutParams != null) {
                                            marginLayoutParams.setMarginStart(iLIZ2);
                                            marginLayoutParams.setMarginEnd(0);
                                        }
                                        if (marginLayoutParams2 != null) {
                                            marginLayoutParams2.setMarginStart(iLIZ2);
                                            marginLayoutParams2.setMarginEnd(0);
                                        }
                                        CoinPendantView coinPendantView18 = coinAnimatorHelper3.r;
                                        if (coinPendantView18 != null && (expandTitleView2 = coinPendantView18.getExpandTitleView()) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandTitleView2, marginLayoutParams);
                                        }
                                        CoinPendantView coinPendantView19 = coinAnimatorHelper3.r;
                                        if (coinPendantView19 != null && (expandSubTitleView2 = coinPendantView19.getExpandSubTitleView()) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandSubTitleView2, marginLayoutParams2);
                                        }
                                    } else if (numValueOf.intValue() == 2) {
                                        if (marginLayoutParams != null) {
                                            marginLayoutParams.setMarginStart(0);
                                            marginLayoutParams.setMarginEnd(iLIZ2);
                                        }
                                        if (marginLayoutParams2 != null) {
                                            marginLayoutParams2.setMarginStart(0);
                                            marginLayoutParams2.setMarginEnd(iLIZ2);
                                        }
                                        CoinPendantView coinPendantView20 = coinAnimatorHelper3.r;
                                        if (coinPendantView20 != null && (expandTitleView = coinPendantView20.getExpandTitleView()) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandTitleView, marginLayoutParams);
                                        }
                                        CoinPendantView coinPendantView21 = coinAnimatorHelper3.r;
                                        if (coinPendantView21 != null && (expandSubTitleView = coinPendantView21.getExpandSubTitleView()) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(expandSubTitleView, marginLayoutParams2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    CoinAnimatorHelper coinAnimatorHelper4 = coinAnimatorHelper;
                    CoinPendantView coinPendantView22 = coinAnimatorHelper4.r;
                    if (coinPendantView22 != null) {
                        Function0<Unit> function03 = function02;
                        Function0<Unit> function04 = aLambdaS832S0100000_1;
                        Function0<Unit> function05 = aLambdaS526S0200000_1;
                        Function0<Unit> function06 = aLambdaS526S0200000_12;
                        if (coinPendantView22.getCurrentFloatingState() == 1) {
                            Context context4 = coinPendantView22.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            fLIZ = C975103ko.LIZ(context4, 48.0f);
                        } else {
                            Context context5 = coinPendantView22.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            fLIZ = C975103ko.LIZ(context5, 58.0f);
                        }
                        int i = (int) fLIZ;
                        int i2 = coinAnimatorHelper4.s;
                        Context context6 = coinPendantView22.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        int iLIZ3 = (int) C975103ko.LIZ(context6, 10.0f);
                        Context context7 = coinPendantView22.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        C975203kp c975203kp = new C975203kp(0.0f, 1.0f, i, i2, iLIZ3, (int) C975103ko.LIZ(context7, 52.0f), 333L);
                        if (function03 != null && (coinPendantView4 = coinAnimatorHelper4.r) != null && (expandBubbleLayout2 = coinPendantView4.getExpandBubbleLayout()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandBubbleLayout2, new ACListenerS40S0100000_2(function03, 4412));
                        }
                        coinAnimatorHelper4.f13763t = coinAnimatorHelper4.LJI(c975203kp, new ALambdaS526S0200000_1((Function0) function04, (Function0<Unit>) coinAnimatorHelper4, (CoinAnimatorHelper) 66), new ALambdaS526S0200000_1(coinAnimatorHelper4, (CoinAnimatorHelper) function05, (Function0<Unit>) 67), new ALambdaS526S0200000_1(coinAnimatorHelper4, (CoinAnimatorHelper) function06, (Function0<Unit>) 68));
                    }
                }
            });
        }
    }

    public static Animator LJJIJIL(View view, float f, float f2, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        ValueAnimator valueAnimatorOfFloat;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinPendantView", "slide now");
        if (i != 0) {
            if (i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown slide orientation ");
                sb.append(i);
                campaignLogger.i("CoinPendantView", StringBuilderCache.release(sb));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animatorListenerAdapter);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100002_1(f, f2, view, 5));
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.0f, 0.0f, 0.58f, 1.0f));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
