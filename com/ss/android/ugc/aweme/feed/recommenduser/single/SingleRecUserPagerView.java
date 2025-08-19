package com.ss.android.ugc.aweme.feed.recommenduser.single;

import X.AbstractC19387810mP;
import X.C0B5I;
import X.C0ULU;
import X.C0XNL;
import X.C1025120cfr;
import X.C14HE;
import X.C19360410hz;
import X.C19387110mI;
import X.C19387210mJ;
import X.C19387310mK;
import X.C19442610vF;
import X.C1FRZ;
import X.C1I11;
import X.C20218513x6;
import X.C202386140v;
import X.C23542094f;
import X.C439301ga;
import X.C779650UbQ;
import X.C847820X7p;
import X.C920003bv;
import X.InterfaceC1297170jke;
import X.InterfaceC1382030lxW;
import X.InterfaceC1653140t0n;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS75S0100000_38;
import Y.AConsumerS125S0100000_38;
import Y.AObjectS175S0100000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommenduser.RecUserCardApi;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import com.ss.android.ugc.aweme.feed.recommenduser.single.SingleCardsLayoutManager;
import com.ss.android.ugc.aweme.feed.recommenduser.single.SingleRecUserPagerView;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RemoveScene;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class SingleRecUserPagerView extends FrameLayout implements InterfaceC1653140t0n {
    public final Lazy A;
    public boolean B;
    public Fragment C;
    public long D;
    public Aweme a;
    public final int b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f10074m;
    public int n;
    public User o;
    public Observer<C1I11> p;
    public ValueAnimator q;
    public SingleCardsLayoutManager r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public String f10075t;
    public String u;
    public Fragment v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC1653140t0n
    public final void onRecycle() {
    }

    @Override // X.InterfaceC1653140t0n
    public final void LJ() {
        getSingleViewModel().getClass();
    }

    private final C202386140v getFollowSkylightViewModel() {
        return (C202386140v) this.x.getValue();
    }

    private final ViewTreeObserver.OnGlobalLayoutListener getGlobalLayoutListener() {
        return (ViewTreeObserver.OnGlobalLayoutListener) this.A.getValue();
    }

    private final C23542094f getLiveStatusViewModel() {
        return (C23542094f) this.y.getValue();
    }

    private final DmtStatusView getMStatusView() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    private final DuxButton getMSwapBtn() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    private final ObjectAnimator getMTopTextAnim() {
        return (ObjectAnimator) this.h.getValue();
    }

    public final void LJI() {
        getMStatusView().reset();
        getMCardLayout().setVisibility(0);
    }

    public final DuxImageView getMBackground() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxImageView) value;
    }

    public final ConstraintLayout getMCardLayout() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final C19360410hz getMCardsAdapter() {
        return (C19360410hz) this.z.getValue();
    }

    public final RecyclerView getMCardsRecyclerView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final C19442610vF getMFollowBlock() {
        return (C19442610vF) this.s.getValue();
    }

    public final InterfaceC1382030lxW getMFollowBtn() {
        return (InterfaceC1382030lxW) this.k.getValue();
    }

    public final FrameLayout getMRootLayout() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final DuxTextView getMTopText() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final RecUserSingleCardViewModel getSingleViewModel() {
        return (RecUserSingleCardViewModel) this.w.getValue();
    }

    @Override // X.InterfaceC1653140t0n
    public final void LIZJ() {
        MutableLiveData<Boolean> mutableLiveData = getFollowSkylightViewModel().f;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        LJII();
        getSingleViewModel().f.setValue(new Pair<>(Boolean.TRUE, bool));
    }

    @Override // X.InterfaceC1653140t0n
    public final void LJIIIZ() {
        LJII();
        getSingleViewModel().f.setValue(new Pair<>(Boolean.TRUE, Boolean.FALSE));
    }

    @Override // X.InterfaceC1653140t0n
    public final void unbind() {
        getSingleViewModel().f.setValue(new Pair<>(Boolean.FALSE, Boolean.TRUE));
    }

    @Override // X.InterfaceC1653140t0n
    public final void LIZIZ() {
        MutableLiveData<Boolean> mutableLiveData = getFollowSkylightViewModel().f;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        this.D = System.currentTimeMillis();
        getSingleViewModel().f.setValue(new Pair<>(bool, bool));
        String str = this.u;
        String str2 = C20218513x6.LIZ;
        if (TextUtils.equals(str, C20218513x6.LIZ(RecUserTrigger.EMPTY_UNREAD_DATA))) {
            FollowFeedIndicatorReporter.LIZ(2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Observer<C1I11> observer;
        super.onDetachedFromWindow();
        this.B = false;
        if (ViewLeakFixV3.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getMCardsRecyclerView().getViewTreeObserver(), getGlobalLayoutListener());
        }
        if (PadCoreSceneSplitScreenFixExperiment.LIZ() && (observer = this.p) != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.p = null;
        }
    }

    public final void LJII() {
        User user;
        if (this.D > 0 && (user = this.o) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.D;
            String str = this.f10074m;
            int i = this.n;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
            eventMapBuilderNewBuilder.appendParam("previous_page", "");
            eventMapBuilderNewBuilder.appendParam("rec_uid", user.getUid());
            eventMapBuilderNewBuilder.appendParam("impr_order", i);
            eventMapBuilderNewBuilder.appendParam("req_id", user.getRequestId());
            eventMapBuilderNewBuilder.appendParam("rec_reason", str);
            eventMapBuilderNewBuilder.appendParam("rec_user_fans_num", String.valueOf(user.getFollowerCount()));
            eventMapBuilderNewBuilder.appendParam("module_name", "single_image");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_user_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "mobCardDuration", "(JLcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;I)V", "0");
        }
        this.D = -1L;
    }

    public final void LJIIJ() {
        AbstractC19387810mP value = getSingleViewModel().b.getValue();
        if (value instanceof C19387110mI) {
            getMStatusView().showEmpty();
        } else if (value instanceof C19387310mK) {
            getMStatusView().showLoading();
        } else if (value instanceof C19387210mJ) {
            getMStatusView().showError();
        }
        getMBackground().setAlpha(0.5f);
        setBackgroundColor(0);
        getMCardLayout().setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int iLJFF;
        Object objCreateFailure;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getMRootLayout().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ) {
            iLJFF = C14HE.LJFF(getContext());
        } else {
            iLJFF = 0;
        }
        layoutParams2.bottomMargin = iLJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMRootLayout(), layoutParams2);
        if (!this.B) {
            this.B = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getMCardsRecyclerView().getViewTreeObserver(), getGlobalLayoutListener());
        }
        Lazy lazy = PadCoreSceneSplitScreenFixExperiment.LIZJ;
        if (((C779650UbQ) lazy.getValue()).LIZ() && ((C779650UbQ) lazy.getValue()).LIZJ()) {
            int statusBarHeight = StatusBarUtil.getStatusBarHeight();
            try {
                objCreateFailure = Integer.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rec18.sin.SingleRecUserPagerView", "addWindowSizeObserver", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            final int iIntValue = statusBarHeight + ((Number) objCreateFailure).intValue();
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 152, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            FrameLayout mRootLayout = getMRootLayout();
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.10mF
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    int i2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    ViewGroup.LayoutParams layoutParams3 = this.LIZ.getMCardsRecyclerView().getLayoutParams();
                    if (layoutParams3 != null && (i2 = layoutParams3.height) > 0) {
                        int i3 = i2 + iRoundToInt2;
                        int i4 = (windowSizeUpdate.LIZIZ.LIZLLL - iIntValue) - (iRoundToInt * 2);
                        if (i3 - iRoundToInt3 > i4) {
                            ViewGroup.LayoutParams layoutParams4 = this.LIZ.getMCardLayout().getLayoutParams();
                            if (layoutParams4 != null) {
                                SingleRecUserPagerView singleRecUserPagerView = this.LIZ;
                                if (layoutParams4.height != i3) {
                                    layoutParams4.height = i3;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(singleRecUserPagerView.getMCardLayout(), layoutParams4);
                                }
                            }
                            float f = i4 / (i3 - iRoundToInt3);
                            SingleRecUserPagerView singleRecUserPagerView2 = this.LIZ;
                            int i5 = iRoundToInt;
                            singleRecUserPagerView2.getMCardLayout().setScaleX(f);
                            singleRecUserPagerView2.getMCardLayout().setScaleY(f);
                            singleRecUserPagerView2.getMCardLayout().setTranslationY(((windowSizeUpdate.LIZIZ.LIZLLL - (i3 * f)) / 2) - i5);
                            return;
                        }
                    }
                    ViewGroup.LayoutParams layoutParams5 = this.LIZ.getMCardLayout().getLayoutParams();
                    if (layoutParams5 != null) {
                        SingleRecUserPagerView singleRecUserPagerView3 = this.LIZ;
                        if (layoutParams5.height != -2) {
                            layoutParams5.height = -2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(singleRecUserPagerView3.getMCardLayout(), layoutParams5);
                        }
                    }
                    this.LIZ.getMCardLayout().setTranslationY(0.0f);
                    this.LIZ.getMCardLayout().setScaleX(1.0f);
                    this.LIZ.getMCardLayout().setScaleY(1.0f);
                }
            };
            duxWindowAdaptManager.getClass();
            this.p = DuxWindowAdaptManager.LIZLLL(mRootLayout, 2, true, interfaceC1297170jke);
        }
    }

    @Override // X.InterfaceC1653140t0n
    public final void LIZLLL(boolean z) {
        this.D = System.currentTimeMillis();
        getSingleViewModel().f.setValue(new Pair<>(Boolean.TRUE, Boolean.valueOf(z)));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.sin.SingleRecUserPagerView", "com_ss_android_ugc_aweme_feed_recommenduser_single_SingleRecUserPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(RemoveScene removeScene) {
        final boolean z;
        final View view;
        if (getMCardsAdapter().getItemCount() == 0) {
            return;
        }
        ValueAnimator valueAnimator = this.q;
        final boolean z2 = false;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        int[] iArr = C0ULU.LIZ;
        if (iArr[removeScene.ordinal()] == 1) {
            z = false;
        } else {
            z = true;
        }
        if (iArr[removeScene.ordinal()] == 2) {
            z2 = true;
        }
        SingleCardsLayoutManager singleCardsLayoutManager = this.r;
        if (singleCardsLayoutManager != null && (view = singleCardsLayoutManager.a) != null) {
            final int width = getLayoutParams().width + view.getWidth();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 4.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0OBx
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    View view2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean z3 = z;
                    float animatedFraction = it.getAnimatedFraction();
                    float f = width;
                    View view3 = view;
                    SingleCardsLayoutManager singleCardsLayoutManager2 = this.r;
                    if (singleCardsLayoutManager2 != null) {
                        view2 = singleCardsLayoutManager2.b;
                    } else {
                        view2 = null;
                    }
                    float f2 = f * animatedFraction;
                    if (z3) {
                        view3.setTranslationX(-f2);
                        view3.setRotation((-animatedFraction) * 30.0f);
                    } else {
                        view3.setTranslationX(f2);
                        view3.setRotation(30.0f * animatedFraction);
                    }
                    view3.setTranslationY(-f2);
                    if (view2 != null) {
                        view2.setAlpha(Math.abs(animatedFraction) * 1.0f);
                        float fAbs = ((Math.abs(animatedFraction) - 1.0f) * 0.1f) + 1.0f;
                        view2.setScaleX(fAbs);
                        view2.setScaleY(fAbs);
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.10mH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    C439301ga c439301gaRemove;
                    boolean z3;
                    int iIntValue;
                    Integer integer;
                    String uid;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SingleRecUserPagerView singleRecUserPagerView = this.a;
                    boolean z4 = z2;
                    singleRecUserPagerView.LJII();
                    C19360410hz mCardsAdapter = singleRecUserPagerView.getMCardsAdapter();
                    List<C439301ga> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mCardsAdapter.d);
                    if (mutableList != null && !mutableList.isEmpty()) {
                        c439301gaRemove = mutableList.remove(0);
                        mCardsAdapter.LLLLIL(mutableList);
                    } else {
                        c439301gaRemove = null;
                    }
                    if (singleRecUserPagerView.getMCardsAdapter().getItemCount() <= 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (c439301gaRemove != null) {
                        RecUserSingleCardViewModel singleViewModel = singleRecUserPagerView.getSingleViewModel();
                        singleViewModel.getClass();
                        User userLIZIZ = c439301gaRemove.LIZIZ();
                        if (userLIZIZ != null && (uid = userLIZIZ.getUid()) != null) {
                            singleViewModel.i.add(uid);
                            if (z4) {
                                singleViewModel.j.add(uid);
                            }
                        }
                        if (z3) {
                            if (!singleViewModel.k && singleViewModel.i.size() < 20 && singleViewModel.h.LIZJ) {
                                if (!(singleViewModel.b.getValue() instanceof C19387310mK)) {
                                    if (singleViewModel.h.LIZ.size() >= 20) {
                                        singleViewModel.h.LIZJ = false;
                                    } else {
                                        RecUserCardApi.LIZ.getClass();
                                        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                                        Object objCreate = RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(RecUserCardApi.class);
                                        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                        RecUserCardApi recUserCardApi = (RecUserCardApi) objCreate;
                                        HashSet<String> hashSet = singleViewModel.i;
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                                        Iterator<String> it = hashSet.iterator();
                                        while (it.hasNext()) {
                                            try {
                                                integer = Integer.getInteger(it.next());
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rec18.sin.rec76", "galrsho10use3", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            if (integer != null) {
                                                iIntValue = integer.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            arrayList.add(Integer.valueOf(iIntValue));
                                        }
                                        singleViewModel.a = C0G0B.LIZ(recUserCardApi.request(3, CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(317), 31, null), 0, "")).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(singleViewModel, 342), 60), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(singleViewModel, 343), 60), new Action() { // from class: X.10mO
                                            @Override // io.reactivex.functions.Action
                                            public final void run() {
                                            }
                                        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(singleViewModel, 344), 60));
                                    }
                                }
                            } else if (!singleViewModel.k && singleViewModel.i.size() == 20) {
                                singleViewModel.g.setValue(Boolean.valueOf(singleViewModel.al1()));
                                singleViewModel.b.setValue(new C19387110mI(new C851330XLc(singleViewModel.Yk1(), false, false, 1)));
                                singleViewModel.k = true;
                            } else if (singleViewModel.k && singleViewModel.i.size() == singleViewModel.h.LIZ.size()) {
                                singleViewModel.g.setValue(Boolean.valueOf(singleViewModel.al1()));
                                if (Intrinsics.areEqual(singleViewModel.g.getValue(), Boolean.FALSE)) {
                                    singleViewModel.b.setValue(new C19387110mI(new C851330XLc(singleViewModel.Yk1(), false, false, 1)));
                                }
                            }
                        }
                    }
                    if (singleRecUserPagerView.getSingleViewModel().h.LIZJ && singleRecUserPagerView.getMCardsAdapter().getItemCount() == 0) {
                        singleRecUserPagerView.LJIIJ();
                    }
                }
            });
            valueAnimatorOfFloat.start();
            this.q = valueAnimatorOfFloat;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleRecUserPagerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = UnitUtils.dp2px(317.0d);
        this.c = UnitUtils.dp2px(162.0d);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 262));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 267));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 479));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 270));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 271));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 264));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 269));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 266));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 268));
        this.f10074m = "";
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 265));
        this.f10075t = "homepage_follow";
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 272));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(context, 260));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 292));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 263));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 261));
        this.D = -1L;
    }

    @Override // X.InterfaceC1653140t0n
    public final void LJFF(C1025120cfr c1025120cfr, Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.a;
        if (aweme2 != null && aweme.getCreateTime() == aweme2.getCreateTime()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        this.a = aweme;
        this.C = c1025120cfr;
        getSingleViewModel().getClass();
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            C439301ga value = getSingleViewModel().c.getValue();
            User userLIZIZ = null;
            if (value != null && value.LIZIZ() != null) {
                C439301ga value2 = getSingleViewModel().c.getValue();
                if (value2 != null) {
                    userLIZIZ = value2.LIZIZ();
                }
            } else {
                C439301ga c439301ga = (C439301ga) CollectionsKt___CollectionsKt.firstOrNull((List) getSingleViewModel().h.LIZ);
                if (c439301ga != null) {
                    userLIZIZ = c439301ga.LIZIZ();
                }
            }
            aweme3.setAuthor(userLIZIZ);
        }
        getMTopText().setText(aweme.getDesc());
        this.u = aweme.getAid();
        if (getMCardsAdapter().getItemCount() <= 0) {
            List<C439301ga> list = getSingleViewModel().h.LIZ;
            if (!list.isEmpty()) {
                getMCardsAdapter().LLLLIL(list);
                return;
            } else {
                getMCardsAdapter().LLLLIL(CollectionsKt__CollectionsKt.emptyList());
                getSingleViewModel().Zk1(this.u);
                return;
            }
        }
        if (!z2) {
            return;
        }
        getSingleViewModel().Zk1(this.u);
    }

    @Override // X.InterfaceC1653140t0n
    public final void LIZ(String eventType, Fragment fragment, C1025120cfr c1025120cfr) {
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10075t = eventType;
        this.v = fragment;
        this.C = c1025120cfr;
        C1FRZ.LJ(C1FRZ.LIZ, "follow_feed_lottie_res", "follow_feed_recommend_user_card_bg_spot.png", getMBackground(), true);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._43n_res_0x7f0ac952);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d11d3);
        viewStub.inflate();
        this.r = new SingleCardsLayoutManager(getMCardsRecyclerView());
        RecyclerView mCardsRecyclerView = getMCardsRecyclerView();
        mCardsRecyclerView.setItemAnimator(null);
        mCardsRecyclerView.setAdapter(getMCardsAdapter());
        mCardsRecyclerView.setLayoutManager(this.r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMSwapBtn(), new ACListenerS75S0100000_38(this, 14));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(C847820X7p.LIZLLL(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS43S0100000_6(this, 465));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        builder2.placeHolderDrawable(C847820X7p.LIZLLL(context2, R.drawable.__res_0x7f0840be));
        builder2.LJFF(" ");
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView mStatusView = getMStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        mStatusView.setBuilder(builderCreateDefaultBuilder);
        getMStatusView().setForceDarkTheme(Boolean.TRUE);
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = this.C;
            if (fragment2 == null) {
                return;
            }
        } else {
            fragment2 = this.v;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
                return;
            }
        }
        getSingleViewModel().b.observe(fragment2, new AObjectS175S0100000_38(this, 32));
        getSingleViewModel().c.observe(fragment2, new AObjectS175S0100000_38(this, 33));
        getSingleViewModel().e.observe(fragment2, new C0B5I(new ALambdaS903S0100000_19(this, 464)));
        getSingleViewModel().g.observe(fragment2, new C0B5I(new ALambdaS922S0100000_38(this, 347)));
    }
}
