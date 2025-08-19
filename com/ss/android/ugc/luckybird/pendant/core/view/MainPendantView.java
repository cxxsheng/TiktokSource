package com.ss.android.ugc.luckybird.pendant.core.view;

import X.C0ITQ;
import X.C0XNL;
import X.C1126860fJx;
import X.C1130470fPm;
import X.C1131490fRQ;
import X.C1133050fTw;
import X.C1133690fUy;
import X.C1133810fVA;
import X.C1134270fVu;
import X.C1134280fVv;
import X.C1134290fVw;
import X.C1134300fVx;
import X.C1134320fVz;
import X.C1134330fW0;
import X.C1134350fW2;
import X.C1134380fW5;
import X.C1134720fWd;
import X.C1134810fWm;
import X.C1135690fYC;
import X.C1135710fYE;
import X.C1135790fYM;
import X.C1135950fYc;
import X.C1136030fYk;
import X.C1137170faa;
import X.C23542094f;
import X.C23543094g;
import X.C23547094k;
import X.C3307019y;
import X.C790710UtG;
import X.C825080WId;
import X.C825090WIe;
import X.C825100WIf;
import X.C825110WIg;
import X.C952703hC;
import X.InterfaceC1130530fPs;
import X.InterfaceC1135920fYZ;
import X.InterfaceC1136130fYu;
import X.InterfaceC1136140fYv;
import X.InterfaceC1136200fZ1;
import X.InterfaceC1136220fZ3;
import X.InterfaceC1136230fZ4;
import X.InterfaceC1136240fZ5;
import X.RunnableC1135910fYY;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import Y.AUListenerS210S0100000_25;
import Y.AUListenerS222S0200000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.AnimationType;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.TEXT_TYPE;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.anim.PendantAnimationLayerFactory;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.StrokeTextView;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS30S0100001_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS85S0210000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class MainPendantView extends C1130470fPm implements InterfaceC1135920fYZ, View.OnClickListener, InterfaceC1130530fPs {
    public static final int p1 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int u1;
    public static final int v1;
    public static final TimeInterpolator x1;
    public FrameLayout A;
    public FrameLayout B;
    public FormatTextView C;
    public FormatTextView D;
    public DuxTextView E;
    public FrameLayout F;
    public ImageView G;
    public NewAnimationDelegate H;
    public final PendantAnimationLayerFactory H0;
    public NewAnimationDelegate I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f14047J;
    public FormatTextView K;
    public FormatTextView L;
    public Boolean L0;
    public LinearLayout M;
    public StrokeTextView N;

    /* renamed from: O, reason: collision with root package name */
    public SimpleRoundProgress f14048O;
    public FrameLayout P;
    public Function0<Unit> P0;
    public FormatTextView Q;
    public ImageView R;
    public FrameLayout S;
    public NewAnimationDelegate T;
    public ImageView U;
    public ImageView V;
    public boolean V0;
    public DuxTextView W;
    public float b1;
    public final C1135950fYc g1;
    public C1134330fW0 k;
    public C1134290fVw l;

    /* renamed from: m, reason: collision with root package name */
    public C1134720fWd f14049m;
    public C1134720fWd n;
    public C1134720fWd o;
    public InterfaceC1136200fZ1 p;
    public InterfaceC1136140fYv q;
    public InterfaceC1136240fZ5 r;
    public InterfaceC1136230fZ4 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14050t;
    public RunnableC1135910fYY u;
    public volatile boolean v;
    public final TransmitHandler w;
    public volatile ConstraintLayout x;
    public FrameLayout y;
    public FrameLayout z;

    @Override // X.InterfaceC1130530fPs
    public final void LJJIJL(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1130530fPs
    public final void LJJJZ() {
    }

    @Override // X.InterfaceC1135920fYZ
    public C1134720fWd getCurrentData() {
        return this.f14049m;
    }

    public final boolean getLastIsGrey() {
        return this.f14050t;
    }

    public final InterfaceC1136200fZ1 getOnClickListener() {
        return this.p;
    }

    public final InterfaceC1136230fZ4 getOnPendantCenterLottieListener() {
        return this.s;
    }

    public final InterfaceC1136240fZ5 getOnPendantStatusListener() {
        return this.r;
    }

    public final InterfaceC1136140fYv getOnShowListener() {
        return this.q;
    }

    @Override // X.InterfaceC1135920fYZ
    public float getPendantOriginTopMargin() {
        return this.b1;
    }

    @Override // X.InterfaceC1135920fYZ
    public ConstraintLayout getPendantRootView() {
        return this.x;
    }

    public final boolean getPendantUpdating() {
        return this.v;
    }

    @Override // X.InterfaceC1135920fYZ
    public C1134720fWd getPermanentUIData() {
        return this.o;
    }

    @Override // X.InterfaceC1135920fYZ
    public Integer getCurrentCountDownViewRemainTime() {
        FormatTextView formatTextView = this.Q;
        if (formatTextView != null) {
            return Integer.valueOf(formatTextView.getCurrentCountDownViewRemainTime());
        }
        return null;
    }

    public float getProgress() {
        SimpleRoundProgress simpleRoundProgress = this.f14048O;
        if (simpleRoundProgress != null) {
            return simpleRoundProgress.getProgress();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC1135920fYZ
    public Context getViewContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.C1130470fPm, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        E2(this, this.f14050t);
        P2();
    }

    private final View getCenterLottieRealView() {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj;
        NewAnimationDelegate currentCenterLottieView = getCurrentCenterLottieView();
        if (currentCenterLottieView != null && (textureViewSurfaceTextureListenerC2349141Gqj = currentCenterLottieView.LIZLLL) != null) {
            return textureViewSurfaceTextureListenerC2349141Gqj;
        }
        NewAnimationDelegate currentCenterLottieView2 = getCurrentCenterLottieView();
        if (currentCenterLottieView2 != null) {
            return currentCenterLottieView2.LIZJ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View getCustomView() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return null;
        }
        return (View) callScope.getCallResult().value;
    }

    public final void a3() {
        C1133690fUy c1133690fUy;
        C1133810fVA c1133810fVALJI;
        SimpleRoundProgress simpleRoundProgress;
        C1134720fWd c1134720fWd = this.f14049m;
        if (c1134720fWd != null && (c1133690fUy = c1134720fWd.LIZ) != null && (c1133810fVALJI = c1133690fUy.LJI()) != null && !c1133810fVALJI.LIZ() && (simpleRoundProgress = this.f14048O) != null) {
            simpleRoundProgress.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1135920fYZ
    public String getCurrentUIType() {
        FrameLayout frameLayout = this.B;
        if (frameLayout != null && frameLayout.getWidth() == p1) {
            FrameLayout frameLayout2 = this.P;
            if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
                return "capsule";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "extend";
    }

    @Override // X.InterfaceC1135920fYZ
    public PendantStatus getPendantStatus() {
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            return PendantStatus.EDGE;
        }
        FrameLayout frameLayout2 = this.z;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            return PendantStatus.NORMAL;
        }
        return PendantStatus.HIDE;
    }

    public final boolean h2() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.B;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            i = layoutParams.width;
        } else {
            i = p1;
        }
        if (i != p1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImageView getCurrentCenterImageView() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (getPendantStatus() == PendantStatus.EDGE && C3307019y.LIZJ()) {
                return this.U;
            }
            return this.G;
        }
        return (ImageView) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NewAnimationDelegate getCurrentCenterLottieView() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (getPendantStatus() == PendantStatus.EDGE && C3307019y.LIZJ()) {
                return this.T;
            }
            return this.H;
        }
        return (NewAnimationDelegate) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DuxTextView getCurrentCenterTextView() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (getPendantStatus() == PendantStatus.EDGE) {
                return this.W;
            }
            return this.f14047J;
        }
        return (DuxTextView) callScope.getCallResult().value;
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        u1 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        v1 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.28f, 0.0f, 0.47f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        x1 = interpolatorCreate;
    }

    @Override // X.C1130470fPm, X.InterfaceC1130590fPy
    public final boolean LJII() {
        String str;
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZJ;
        FragmentActivity fragmentActivity = null;
        if (c790710UtG != null) {
            str = c790710UtG.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "feed_follow")) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ instanceof IMainActivity) {
                C23543094g c23543094g = C23542094f.b;
                if (activityLIZ instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activityLIZ;
                }
                c23543094g.getClass();
                C23547094k value = C23543094g.LIZ(fragmentActivity).a.getValue();
                if (value != null && value.LIZ) {
                    C1137170faa.LIZ(4, "MainPendantView", "feed follow page can not drag pendant");
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    public final void T1() {
        int width;
        View view;
        ConstraintLayout constraintLayout = this.x;
        Object parent = null;
        if (constraintLayout != null && constraintLayout.getParent() != null && Intrinsics.areEqual(this.L0, Boolean.FALSE)) {
            UIExtKt.LJ(this);
            ConstraintLayout constraintLayout2 = this.x;
            if (constraintLayout2 != null) {
                parent = constraintLayout2.getParent();
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                width = view.getWidth();
            } else {
                width = 0;
            }
            setX(width - getMeasuredWidth());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C1135790fYM.LIZIZ.notifyPositionChange(getX(), getY());
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 123adjust pendant position x = ");
            sb.append(getX());
            C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
        }
    }

    public final void H2() {
        if (C3307019y.LIZJ()) {
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setImageResource(C3307019y.LIZ());
            }
            NewAnimationDelegate newAnimationDelegate = this.T;
            if (newAnimationDelegate != null) {
                newAnimationDelegate.LJIIL(0);
            }
            DuxTextView duxTextView = this.W;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            ImageView imageView2 = this.U;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (!Intrinsics.areEqual(this.L0, Boolean.FALSE)) {
                J2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f084b75);
                return;
            } else {
                J2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f084b77);
                return;
            }
        }
        NewAnimationDelegate newAnimationDelegate2 = this.T;
        if (newAnimationDelegate2 != null) {
            newAnimationDelegate2.LJIIL(8);
        }
        DuxTextView duxTextView2 = this.W;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        ImageView imageView3 = this.U;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        if (!Intrinsics.areEqual(this.L0, Boolean.FALSE)) {
            J2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f084b72);
        } else {
            J2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), R.drawable.__res_0x7f084b73);
        }
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, kotlin.Unit] */
    public final void Y2() {
        float fFloatValue;
        float fFloatValue2;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup viewGroup;
        float f;
        DisplayMetrics displayMetrics;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Pair<Float, Float> nowPositionXY = C1135790fYM.LIZIZ.getNowPositionXY();
            fFloatValue = nowPositionXY.getFirst().floatValue();
            fFloatValue2 = nowPositionXY.getSecond().floatValue();
            callResult.value = Unit.INSTANCE;
        } else {
            fFloatValue = 0.0f;
            fFloatValue2 = 0.0f;
        }
        callScope.getCallResult();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin position x: ");
        sb.append(fFloatValue);
        sb.append(", y:");
        sb.append(fFloatValue2);
        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
        setX(I1(new Pair<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))));
        setY(L1(new Pair<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init position x: ");
        sb2.append(Float.valueOf(getX()));
        sb2.append(", y:");
        sb2.append(Float.valueOf(getY()));
        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        if (!((ArrayList) this.a).contains(this)) {
            ((ArrayList) this.a).add(this);
        }
        DuxTextView duxTextView = this.f14047J;
        if (duxTextView != null) {
            layoutParams = duxTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        boolean z = true;
        if (layoutParams2 != null) {
            if (ABManager.getInstance().getBooleanValue(true, "pendant_new_style", 31744, false)) {
                f = 9;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 11;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            DuxTextView duxTextView2 = this.f14047J;
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams2);
            }
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            ImageView imageView = this.V;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.R;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (ABManager.getInstance().getBooleanValue(true, "pendant_new_style", 31744, false)) {
                ImageView imageView3 = this.R;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f084a9f);
                }
            } else {
                ImageView imageView4 = this.R;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f08107c);
                }
            }
            H2();
            callResult2.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        if (C1131490fRQ.LIZ != 2) {
            z = false;
        }
        z1(z, false);
        if (this.x == null) {
            ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
            constraintLayout.addView(this, -2, -2);
            this.x = constraintLayout;
        }
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null) {
            float fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
            setScaleX(fPendantScale);
            setScaleY(fPendantScale);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P2() {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.P2():void");
    }

    public final void setLastIsGrey(boolean z) {
        this.f14050t = z;
    }

    public final void setOnClickListener(InterfaceC1136200fZ1 interfaceC1136200fZ1) {
        this.p = interfaceC1136200fZ1;
    }

    public final void setOnPendantCenterLottieListener(InterfaceC1136230fZ4 interfaceC1136230fZ4) {
        this.s = interfaceC1136230fZ4;
    }

    public final void setOnPendantStatusListener(InterfaceC1136240fZ5 interfaceC1136240fZ5) {
        this.r = interfaceC1136240fZ5;
    }

    public final void setOnShowListener(InterfaceC1136140fYv interfaceC1136140fYv) {
        this.q = interfaceC1136140fYv;
    }

    public final void setPendantUpdating(boolean z) {
        this.v = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainPendantView(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1130470fPm
    public final float I1(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        View customView = getCustomView();
        if (customView != null && customView.getVisibility() == 0) {
            return 0.0f;
        }
        return pair.getFirst().floatValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X1(this, view);
        } else {
            OperateMonitor.onClick(view, MainPendantView.class.getName());
            X1(this, view);
        }
    }

    public final void D2(Function0<Unit> function0) {
        C1134720fWd c1134720fWd = this.n;
        if (c1134720fWd != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recover data: ");
            sb.append(c1134720fWd);
            C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
            QmiHandler.removeCallbacksAndMessages2(this.w, null);
            v2(c1134720fWd, false, null);
            if (function0 != null) {
                function0.invoke();
            }
        }
        this.n = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1130530fPs
    public final void LLLIIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        P2();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            T1();
            C1135790fYM.LIZIZ.notifyPositionChange(view.getX(), view.getY());
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Float] */
    @Override // X.C1130470fPm
    public final float P1(float f) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Float.valueOf(f);
        }
        return ((Number) callScope.getCallResult().value).floatValue();
    }

    public final void Z2(float f) {
        if (f < 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateProgress progress:");
            sb.append(f);
            sb.append(' ');
            sb.append(Log.getStackTraceString(new Throwable()));
            C1137170faa.LIZ(6, "MainPendantView", StringBuilderCache.release(sb));
            return;
        }
        SimpleRoundProgress simpleRoundProgress = this.f14048O;
        if (simpleRoundProgress != null) {
            simpleRoundProgress.setProgress(f);
        }
        C0ITQ.LIZ(new ALambdaS30S0100001_25(this, f, 5), false);
    }

    @Override // X.C1130470fPm, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.MainPendantView", "com_ss_android_ugc_luckybird_pendant_core_view_MainPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1130530fPs
    public final void LJIILIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b1 = 0.0f;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (getPendantStatus() == PendantStatus.EDGE) {
            ImageView imageView = this.V;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            J2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C3307019y.LIZ());
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    public final void q2(View view) {
        C1133690fUy c1133690fUy;
        C1134350fW2 c1134350fW2LJ;
        C1133690fUy c1133690fUy2;
        C1134280fVv c1134280fVvLIZJ;
        C1134720fWd c1134720fWd = this.f14049m;
        if (c1134720fWd != null && (c1133690fUy2 = c1134720fWd.LIZ) != null && (c1134280fVvLIZJ = c1133690fUy2.LIZJ()) != null) {
            c1134280fVvLIZJ.LJ(null);
        }
        InterfaceC1136200fZ1 interfaceC1136200fZ1 = this.p;
        if (interfaceC1136200fZ1 != null) {
            C1134330fW0 c1134330fW0LIZLLL = this.k;
            if (c1134330fW0LIZLLL == null) {
                C1134720fWd c1134720fWd2 = this.f14049m;
                if (c1134720fWd2 != null && (c1133690fUy = c1134720fWd2.LIZ) != null && (c1134350fW2LJ = c1133690fUy.LJ()) != null) {
                    c1134330fW0LIZLLL = c1134350fW2LJ.LIZLLL();
                } else {
                    c1134330fW0LIZLLL = null;
                }
            }
            interfaceC1136200fZ1.LIZJ(view, c1134330fW0LIZLLL);
        }
        RunnableC1135910fYY runnableC1135910fYY = this.u;
        if (runnableC1135910fYY != null) {
            C1137170faa.LIZ(4, "MainPendantView", "手动点击底部胶囊、恢复最终胶囊态、无需等待延时");
            FormatTextView formatTextView = this.Q;
            if (formatTextView != null) {
                TimonTransmit.android_view_View_removeCallbacks(formatTextView, runnableC1135910fYY);
            }
            runnableC1135910fYY.run();
            this.u = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0143  */
    @Override // X.C1130470fPm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float L1(kotlin.Pair<java.lang.Float, java.lang.Float> r14) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.L1(kotlin.Pair):float");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R2(final List<C1134810fWm> list) {
        C1134380fW5 c1134380fW5;
        InterfaceC1136220fZ3 interfaceC1136220fZ3;
        View view;
        View viewFindViewWithTag;
        ViewGroup viewGroup;
        PendantAnimationLayerFactory pendantAnimationLayerFactory;
        Class<? extends InterfaceC1136130fYu> cls;
        InterfaceC1136130fYu interfaceC1136130fYuCreateFailure;
        View viewFindViewWithTag2;
        ViewGroup viewGroup2;
        C1134380fW5 c1134380fW5LIZIZ;
        int measuredWidth;
        C1133690fUy c1133690fUy;
        C1134290fVw c1134290fVwLJFF;
        C1134300fVx c1134300fVxLIZJ;
        C1133050fTw c1133050fTwLIZLLL;
        ViewGroup viewGroup3;
        C1135710fYE c1135710fYE;
        if (list != null) {
            for (final C1134810fWm c1134810fWm : list) {
                int i = c1134810fWm.LIZ;
                if (i == PendantAnimationViewType.CENTER_TEXT.getViewType()) {
                    C1135710fYE c1135710fYE2 = c1134810fWm.LIZIZ;
                    if (c1135710fYE2 != null && (c1134380fW5 = c1135710fYE2.LJIIIIZZ) != null) {
                        C1135690fYC.LJI(getCurrentCenterTextView(), c1134380fW5);
                    }
                    C1135690fYC.LJ(c1134810fWm.LIZIZ, getCurrentCenterTextView(), new C1136030fYk() { // from class: X.0fYN
                        public DelegateAnimatorListener _d_p;

                        /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
                        
                            r1.setVisibility(8);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
                        
                            return;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
                        
                            return;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
                        
                            X.C1137170faa.LIZ(4, "MainPendantView", "has not center lottie set text gone");
                            r1 = r3.getCurrentCenterTextView();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
                        
                            if (r1 == null) goto L16;
                         */
                        @Override // X.C1136030fYk
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(android.animation.Animator r5) {
                            /*
                                r4 = this;
                                java.lang.String r0 = "animation"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                                java.util.List<X.0fWm> r0 = r2
                                java.util.Iterator r3 = r0.iterator()
                            Lb:
                                boolean r0 = r3.hasNext()
                                if (r0 == 0) goto L24
                                java.lang.Object r2 = r3.next()
                                r0 = r2
                                X.0fWm r0 = (X.C1134810fWm) r0
                                int r1 = r0.LIZ
                                com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType r0 = com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType.CENTER_LOTTIE
                                int r0 = r0.getViewType()
                                if (r1 != r0) goto Lb
                                if (r2 != 0) goto L39
                            L24:
                                java.lang.String r2 = "MainPendantView"
                                java.lang.String r1 = "has not center lottie set text gone"
                                r0 = 4
                                X.C1137170faa.LIZ(r0, r2, r1)
                                com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r0 = r3
                                com.bytedance.dux.text.DuxTextView r1 = r0.getCurrentCenterTextView()
                                if (r1 == 0) goto L39
                                r0 = 8
                                r1.setVisibility(r0)
                            L39:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1135800fYN.LIZ(android.animation.Animator):void");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                        }
                    });
                } else if (i == PendantAnimationViewType.CENTER_STROKE_TEXT.getViewType()) {
                    C1135690fYC.LJ(c1134810fWm.LIZIZ, this.N, new C1136030fYk() { // from class: X.0fYb
                        public DelegateAnimatorListener _d_p;

                        {
                            super(null);
                        }

                        @Override // X.C1136030fYk
                        public final void LIZ(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            StrokeTextView strokeTextView = this.b.N;
                            if (strokeTextView != null) {
                                strokeTextView.setVisibility(8);
                            }
                            NewAnimationDelegate newAnimationDelegate = this.b.I;
                            if (newAnimationDelegate != null) {
                                newAnimationDelegate.LJIIL(8);
                            }
                        }
                    });
                } else if (i == PendantAnimationViewType.CENTER_STROKE_TEXT_BG.getViewType()) {
                    C1135690fYC.LJ(c1134810fWm.LIZIZ, this.I, new C1136030fYk() { // from class: X.0fYl
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1136030fYk
                        public final void LIZ(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1137170faa.LIZ(4, "MainPendantView", "center_stroke_text_lottie:onCommonAnimationEnd");
                        }

                        @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            C1137170faa.LIZ(4, "MainPendantView", "center_stroke_text_bg_lottie:onAnimationStart");
                        }
                    });
                } else if (i == PendantAnimationViewType.CENTER_LOTTIE.getViewType()) {
                    C1135690fYC.LJ(c1134810fWm.LIZIZ, getCurrentCenterLottieView(), new C1136030fYk() { // from class: X.0fYJ
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            C1137170faa.LIZ(4, "MainPendantView", "center_lottie:onAnimationStart");
                            ImageView currentCenterImageView = this.b.getCurrentCenterImageView();
                            if (currentCenterImageView != null) {
                                currentCenterImageView.setVisibility(8);
                            }
                            LinearLayout linearLayout = this.b.M;
                            if (linearLayout != null) {
                                linearLayout.setVisibility(8);
                            }
                        }

                        @Override // X.C1136030fYk
                        public final void LIZ(Animator animation) {
                            boolean z;
                            boolean z2;
                            C1133690fUy c1133690fUy2;
                            C1133690fUy c1133690fUy3;
                            C1135880fYV c1135880fYV;
                            C1135700fYD c1135700fYD;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1137170faa.LIZ(4, "MainPendantView", "center_lottie:1onCommonAnimationEnd");
                            DuxTextView currentCenterTextView = this.b.getCurrentCenterTextView();
                            if (currentCenterTextView != null) {
                                currentCenterTextView.setVisibility(8);
                            }
                            C1135710fYE c1135710fYE3 = c1134810fWm.LIZIZ;
                            if (c1135710fYE3 != null && (c1135880fYV = c1135710fYE3.LIZ) != null && (c1135700fYD = c1135880fYV.LIZ) != null && c1135700fYD.LIZJ()) {
                                C1137170faa.LIZ(4, "MainPendantView", "lottie animation repeat play return");
                                return;
                            }
                            C1134720fWd c1134720fWd = this.b.f14049m;
                            if (c1134720fWd == null || (c1133690fUy3 = c1134720fWd.LIZ) == null || c1133690fUy3.LIZLLL() == null) {
                                C1134720fWd c1134720fWd2 = this.b.f14049m;
                                if (c1134720fWd2 == null || (c1133690fUy2 = c1134720fWd2.LIZ) == null || c1133690fUy2.LJFF() == null) {
                                    MainPendantView mainPendantView = this.b;
                                    C1134720fWd c1134720fWd3 = mainPendantView.f14049m;
                                    if (c1134720fWd3 != null) {
                                        C1135710fYE c1135710fYE4 = c1134810fWm.LIZIZ;
                                        if (c1135710fYE4 != null) {
                                            z = c1135710fYE4.LJFF;
                                            z2 = c1135710fYE4.LJ;
                                        } else {
                                            z = false;
                                            z2 = false;
                                        }
                                        mainPendantView.G2(z, c1134720fWd3, z2);
                                    }
                                    this.b.setPendantUpdating(false);
                                    InterfaceC1136230fZ4 onPendantCenterLottieListener = this.b.getOnPendantCenterLottieListener();
                                    if (onPendantCenterLottieListener != null) {
                                        onPendantCenterLottieListener.LIZIZ(true);
                                    }
                                    C1137170faa.LIZ(4, "MainPendantView", "reset pendantUpdating: center lottie finish ");
                                    Function0<Unit> function0 = this.b.P0;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    this.b.P0 = null;
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                        }
                    });
                } else {
                    String str = null;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (i == PendantAnimationViewType.CENTER_IMAGE.getViewType()) {
                        C1135690fYC.LJ(c1134810fWm.LIZIZ, this.G, null);
                    } else if (i == PendantAnimationViewType.CENTER_CUSTOM_VIEW.getViewType()) {
                        C1135710fYE c1135710fYE3 = c1134810fWm.LIZIZ;
                        if (c1135710fYE3 != null && (interfaceC1136220fZ3 = c1135710fYE3.LIZLLL) != 0 && (interfaceC1136220fZ3 instanceof View)) {
                            FrameLayout frameLayout = this.F;
                            if (frameLayout != null && (viewFindViewWithTag = frameLayout.findViewWithTag(interfaceC1136220fZ3.getViewTag())) != null) {
                                ViewParent parent = viewFindViewWithTag.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewFindViewWithTag);
                                }
                            }
                            if ((interfaceC1136220fZ3 instanceof View) && (view = (View) interfaceC1136220fZ3) != null) {
                                view.setTag(interfaceC1136220fZ3.getViewTag());
                            }
                            FrameLayout frameLayout2 = this.F;
                            if (frameLayout2 != null) {
                                Intrinsics.checkNotNull(interfaceC1136220fZ3, "null cannot be cast to non-null type android.view.View");
                                frameLayout2.addView((View) interfaceC1136220fZ3);
                            }
                            interfaceC1136220fZ3.LIZ(this);
                        }
                        C1135710fYE c1135710fYE4 = c1134810fWm.LIZIZ;
                        if (c1135710fYE4 != null) {
                            c1135710fYE4.LIZLLL = null;
                        }
                    } else if (i == PendantAnimationViewType.ANIM_LAYER.getViewType()) {
                        C1135710fYE c1135710fYE5 = c1134810fWm.LIZIZ;
                        if (c1135710fYE5 != null) {
                            String str2 = c1135710fYE5.LJI;
                            if (str2 != null && (pendantAnimationLayerFactory = this.H0) != null && (cls = pendantAnimationLayerFactory.LIZIZ.get(str2)) != null) {
                                try {
                                    interfaceC1136130fYuCreateFailure = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                                    Result.m1866constructorimpl(interfaceC1136130fYuCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.co.v.mat.ani2.PendantAnimationLayerFactory", "createAnimationLayer", "java/lang/Throwable", ProfileManager.VERSION);
                                    interfaceC1136130fYuCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(interfaceC1136130fYuCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(interfaceC1136130fYuCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C1137170faa.LIZ(5, "PendantAnimationLayerFactory", "createAnimationLayer failed. " + thM1869exceptionOrNullimpl);
                                }
                                if (Result.m1872isFailureimpl(interfaceC1136130fYuCreateFailure)) {
                                    interfaceC1136130fYuCreateFailure = null;
                                }
                                InterfaceC1136130fYu interfaceC1136130fYu = (InterfaceC1136130fYu) interfaceC1136130fYuCreateFailure;
                                if (interfaceC1136130fYu != null) {
                                    interfaceC1136130fYu.LIZ(c1135710fYE5);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("anim_layer_");
                                    sb.append(interfaceC1136130fYu.LIZIZ());
                                    String strRelease = StringBuilderCache.release(sb);
                                    FrameLayout frameLayout3 = this.A;
                                    if (frameLayout3 != null && (viewFindViewWithTag2 = frameLayout3.findViewWithTag(strRelease)) != null) {
                                        ViewParent parent2 = viewFindViewWithTag2.getParent();
                                        if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewFindViewWithTag2);
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("addAnimationLayer, remove old view. layerName=");
                                        sb2.append(interfaceC1136130fYu.LIZIZ());
                                        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb2));
                                    }
                                    Context context = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    View viewOnCreateView = interfaceC1136130fYu.onCreateView(context);
                                    viewOnCreateView.setTag(strRelease);
                                    viewOnCreateView.setTag(R.id.s9w, interfaceC1136130fYu);
                                    FrameLayout frameLayout4 = this.A;
                                    if (frameLayout4 != null) {
                                        float f = 48;
                                        frameLayout4.addView(viewOnCreateView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("12addAnimationLayer, start animation. layerName=");
                                        sb3.append(interfaceC1136130fYu.LIZIZ());
                                        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb3));
                                        interfaceC1136130fYu.startAnimation();
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("addAnimationLayer, failed cause container is null. layerName=");
                                        sb4.append(interfaceC1136130fYu.LIZIZ());
                                        C1137170faa.LIZ(5, "MainPendantView", StringBuilderCache.release(sb4));
                                    }
                                }
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Failed to create animLayer. layerName=");
                            C1135710fYE c1135710fYE6 = c1134810fWm.LIZIZ;
                            if (c1135710fYE6 != null) {
                                str = c1135710fYE6.LJI;
                            }
                            sb5.append(str);
                            C1137170faa.LIZ(5, "MainPendantView", StringBuilderCache.release(sb5));
                        }
                    } else if (i == PendantAnimationViewType.EXTEND_TEXT.getViewType()) {
                        ViewParent parent3 = getParent();
                        if ((parent3 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent3) != null) {
                            viewGroup3.setClipChildren(false);
                        }
                        setClipChildren(false);
                        V1(this.E, false);
                        DuxTextView duxTextView = this.E;
                        C1134720fWd c1134720fWd = this.f14049m;
                        if (c1134720fWd != null && (c1133690fUy = c1134720fWd.LIZ) != null && (c1134290fVwLJFF = c1133690fUy.LJFF()) != null && (c1134300fVxLIZJ = c1134290fVwLJFF.LIZJ()) != null && (c1133050fTwLIZLLL = c1134300fVxLIZJ.LIZLLL()) != null) {
                            c1134380fW5LIZIZ = c1133050fTwLIZLLL.LIZIZ();
                        } else {
                            c1134380fW5LIZIZ = null;
                        }
                        C1135690fYC.LJI(duxTextView, c1134380fW5LIZIZ);
                        DuxTextView duxTextView2 = this.E;
                        if (duxTextView2 != null) {
                            UIExtKt.LJ(duxTextView2);
                        }
                        DuxTextView duxTextView3 = this.E;
                        if (duxTextView3 != null) {
                            ViewGroup.LayoutParams layoutParams2 = duxTextView3.getLayoutParams();
                            if (layoutParams2 != null) {
                                DuxTextView duxTextView4 = this.E;
                                int measuredHeight = -2;
                                if (duxTextView4 != null) {
                                    measuredWidth = duxTextView4.getMeasuredWidth();
                                } else {
                                    measuredWidth = -2;
                                }
                                layoutParams2.width = measuredWidth;
                                DuxTextView duxTextView5 = this.E;
                                if (duxTextView5 != null) {
                                    measuredHeight = duxTextView5.getMeasuredHeight();
                                }
                                layoutParams2.height = measuredHeight;
                                layoutParams = layoutParams2;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView3, layoutParams);
                        }
                        C1135690fYC.LJ(c1134810fWm.LIZIZ, this.E, new C1136030fYk() { // from class: X.0fYa
                            public DelegateAnimatorListener _d_p;

                            {
                                super(null);
                            }

                            @Override // X.C1136030fYk
                            public final void LIZ(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C1137170faa.LIZ(4, "MainPendantView", "12extend animation end");
                                MainPendantView.V1(this.b.E, true);
                                DuxTextView duxTextView6 = this.b.E;
                                if (duxTextView6 != null) {
                                    duxTextView6.setVisibility(8);
                                }
                            }
                        });
                    } else if (i != PendantAnimationViewType.EXTEND_CONTAINER.getViewType()) {
                        if (i == PendantAnimationViewType.EXTEND_TEXT_NUMBER_INCREASE.getViewType()) {
                            C1135710fYE c1135710fYE7 = c1134810fWm.LIZIZ;
                            if (c1135710fYE7 != null) {
                                C1135690fYC.LJ(c1135710fYE7, this.D, null);
                            }
                        } else if (i == PendantAnimationViewType.BOTTOM_TEXT_NUMBER_INCREASE.getViewType()) {
                            C1135710fYE c1135710fYE8 = c1134810fWm.LIZIZ;
                            if (c1135710fYE8 != null) {
                                C1135690fYC.LJ(c1135710fYE8, this.Q, null);
                            }
                        } else if (i == PendantAnimationViewType.PROGRESS_ANIMATION.getViewType() && (c1135710fYE = c1134810fWm.LIZIZ) != null) {
                            C1135690fYC.LJ(c1135710fYE, this.f14048O, new C1136030fYk() { // from class: X.0fYh
                                public DelegateAnimatorListener _d_p;

                                {
                                    super(null);
                                }

                                @Override // X.C1136030fYk
                                public final void LIZ(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1137170faa.LIZ(4, "MainPendantView", "progress animation end");
                                    this.b.a3();
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainPendantView(Context context, int i) {
        this(context, (Object) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fYc] */
    public MainPendantView(Context context, Object obj) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainPendantView_<init>_handler");
        this.w = transmitHandler;
        this.g1 = new C1136030fYk() { // from class: X.0fYc
            public DelegateAnimatorListener _d_p;

            {
                super(null);
            }

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1136240fZ5 onPendantStatusListener = this.b.getOnPendantStatusListener();
                if (onPendantStatusListener != null) {
                    onPendantStatusListener.LIZ(this.b.getPendantStatus());
                }
            }
        };
        this.H0 = new PendantAnimationLayerFactory(this);
    }

    public static void E2(MainPendantView mainPendantView, boolean z) {
        if (mainPendantView.getParent() != null) {
            if (!z) {
                ConstraintLayout constraintLayout = mainPendantView.x;
                if (constraintLayout != null) {
                    constraintLayout.setLayerType(0, null);
                    return;
                }
                return;
            }
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            ConstraintLayout constraintLayout2 = mainPendantView.x;
            if (constraintLayout2 == null) {
                return;
            }
            constraintLayout2.setLayerType(2, paint);
        }
    }

    @Override // X.InterfaceC1130530fPs
    public final void G0(boolean z, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        if (getPendantStatus() == PendantStatus.EDGE) {
            ImageView imageView = this.V;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            H2();
        }
    }

    public final void J2(int i, int i2) {
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout frameLayout2 = this.S;
        if ((frameLayout2 == null || (layoutParams2 = frameLayout2.getLayoutParams()) == null || layoutParams2.width != i) && (frameLayout = this.S) != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.width = i;
            FrameLayout frameLayout3 = this.S;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
            }
        }
        FrameLayout frameLayout4 = this.S;
        if (frameLayout4 != null) {
            frameLayout4.setBackgroundResource(i2);
        }
    }

    public final void f2(Activity currentActivity, View view) {
        MutableContextWrapper mutableContextWrapper;
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Context context = null;
        if (view != null) {
            context = view.getContext();
        }
        if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
            mutableContextWrapper.setBaseContext(currentActivity);
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = new C825090WIe((ViewGroup) view).iterator();
            while (true) {
                C825080WId c825080WId = (C825080WId) it;
                if (c825080WId.hasNext()) {
                    f2(currentActivity, (View) c825080WId.next());
                } else {
                    return;
                }
            }
        }
    }

    public static void V1(View view, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (view == null) {
            C1137170faa.LIZ(4, "MainPendantView", "clipViewChildren view is null");
            return;
        }
        boolean z2 = view instanceof ViewGroup;
        View view2 = null;
        if (z2) {
            ViewGroup viewGroup4 = (ViewGroup) view;
            if (viewGroup4 != null) {
                viewGroup4.setClipChildren(z);
            }
            if (z2 && (viewGroup3 = (ViewGroup) view) != null) {
                viewGroup3.setClipToPadding(z);
            }
        }
        if (view instanceof MainPendantView) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                viewGroup2.setClipChildren(z);
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                viewGroup.setClipToPadding(z);
                return;
            }
            return;
        }
        Object parent3 = view.getParent();
        if (parent3 instanceof View) {
            view2 = (View) parent3;
        }
        V1(view2, z);
    }

    public static void X1(MainPendantView mainPendantView, View view) {
        String simpleName;
        mainPendantView.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(mainPendantView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.MainPendantView", "com_ss_android_ugc_luckybird_pendant_core_view_MainPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
    public final void N2(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateExtendContentVisibility, visible ");
        sb.append(z);
        sb.append(", isPermanentType:");
        sb.append(z2);
        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
        int i = 0;
        if (z) {
            FrameLayout frameLayout = this.P;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            SimpleRoundProgress simpleRoundProgress = this.f14048O;
            if (simpleRoundProgress != null) {
                if (!z2) {
                    i = 8;
                }
                simpleRoundProgress.setVisibility(i);
            }
            ImageView imageView = this.R;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout2 = this.P;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            SimpleRoundProgress simpleRoundProgress2 = this.f14048O;
            if (simpleRoundProgress2 != null) {
                simpleRoundProgress2.setVisibility(0);
            }
            ImageView imageView2 = this.R;
            if (imageView2 != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 0;
                }
                imageView2.setVisibility(((Number) callScope.getCallResult().value).intValue());
            }
        }
        a3();
    }

    public final void g2(Function0 function0, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int width;
        if (!h2()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        C1137170faa.LIZ(3, "MainPendantView", "123隐藏扩展态2");
        if (z) {
            int[] iArr = new int[2];
            FrameLayout frameLayout = this.B;
            if (frameLayout != null) {
                width = frameLayout.getWidth();
            } else {
                width = 0;
            }
            iArr[0] = width;
            iArr[1] = p1;
            ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(233L);
            duration.setInterpolator(x1);
            duration.addUpdateListener(new AUListenerS222S0200000_25(this, function0, 1));
            duration.start();
            return;
        }
        FrameLayout frameLayout2 = this.B;
        if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
            layoutParams.width = p1;
            FrameLayout frameLayout3 = this.B;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
            }
        }
        T1();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // X.InterfaceC1135920fYZ
    public final void z1(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantStatus, isEdge:");
        sb.append(z);
        sb.append(", needAnimation:");
        sb.append(z2);
        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.y;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (z) {
            FrameLayout frameLayout2 = this.S;
            if (frameLayout2 != null && frameLayout2.getVisibility() == 8) {
                if (z2 && getCustomView() == null) {
                    c3(this.S, this.z, this.g1);
                } else {
                    FrameLayout frameLayout3 = this.S;
                    if (frameLayout3 != null) {
                        frameLayout3.setTranslationX(0.0f);
                    }
                    FrameLayout frameLayout4 = this.z;
                    if (frameLayout4 != null) {
                        frameLayout4.setTranslationX(u1);
                    }
                    FrameLayout frameLayout5 = this.z;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(8);
                    }
                    FrameLayout frameLayout6 = this.S;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(0);
                    }
                    InterfaceC1136240fZ5 interfaceC1136240fZ5 = this.r;
                    if (interfaceC1136240fZ5 != null) {
                        interfaceC1136240fZ5.LIZ(getPendantStatus());
                    }
                }
            }
            View customView = getCustomView();
            if (customView != null) {
                customView.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout7 = this.z;
            if (frameLayout7 != null && frameLayout7.getVisibility() == 8) {
                if (z2) {
                    c3(this.z, this.S, this.g1);
                } else {
                    FrameLayout frameLayout8 = this.z;
                    if (frameLayout8 != null) {
                        frameLayout8.setTranslationX(0.0f);
                    }
                    FrameLayout frameLayout9 = this.S;
                    if (frameLayout9 != null) {
                        frameLayout9.setTranslationX(-frameLayout9.getWidth());
                    }
                    FrameLayout frameLayout10 = this.z;
                    if (frameLayout10 != null) {
                        frameLayout10.setVisibility(0);
                    }
                    FrameLayout frameLayout11 = this.S;
                    if (frameLayout11 != null) {
                        frameLayout11.setVisibility(8);
                    }
                    InterfaceC1136240fZ5 interfaceC1136240fZ52 = this.r;
                    if (interfaceC1136240fZ52 != null) {
                        interfaceC1136240fZ52.LIZ(getPendantStatus());
                    }
                }
            }
            View customView2 = getCustomView();
            if (customView2 != null) {
                customView2.setVisibility(0);
                FrameLayout frameLayout12 = this.y;
                if (frameLayout12 != null) {
                    frameLayout12.setVisibility(8);
                }
            }
        }
        C1131490fRQ.LIZLLL(z);
    }

    public final void a2(C1134720fWd c1134720fWd, boolean z) {
        C1133690fUy c1133690fUy;
        Object next;
        boolean z2;
        C1134350fW2 c1134350fW2LJ;
        Object tag;
        InterfaceC1136130fYu interfaceC1136130fYu;
        InterfaceC1136220fZ3 interfaceC1136220fZ3;
        C1134350fW2 c1134350fW2LJ2;
        C1134270fVu c1134270fVuLIZ;
        C1126860fJx c1126860fJxLIZLLL;
        String strLJ;
        C1133690fUy c1133690fUy2;
        C1134350fW2 c1134350fW2LJ3;
        C1137170faa.LIZ(4, "MainPendantView", "dealCenterAnimationFinished");
        C1133690fUy c1133690fUy3 = c1134720fWd.LIZ;
        String strLJIIIIZZ = null;
        if ((c1133690fUy3 != null && c1133690fUy3.LIZLLL() != null) || ((c1133690fUy = c1134720fWd.LIZ) != null && c1133690fUy.LJFF() != null)) {
            C1133690fUy c1133690fUy4 = c1134720fWd.LIZ;
            boolean z3 = true;
            if (c1133690fUy4 != null && (c1134350fW2LJ2 = c1133690fUy4.LJ()) != null && (c1134270fVuLIZ = c1134350fW2LJ2.LIZ()) != null && (c1126860fJxLIZLLL = c1134270fVuLIZ.LIZLLL()) != null && (strLJ = c1126860fJxLIZLLL.LJ()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJ) && (c1133690fUy2 = c1134720fWd.LIZ) != null && (c1134350fW2LJ3 = c1133690fUy2.LJ()) != null && c1134350fW2LJ3.LJI() != null) {
                C1137170faa.LIZ(4, "MainPendantView", "deal center image recover");
                d3(getCurrentCenterImageView(), new ALambdaS85S0210000_25(c1134720fWd, this, z, 3), false, z);
            } else {
                List<C1134810fWm> list = c1134720fWd.LIZIZ;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C1134810fWm) next).LIZ == PendantAnimationViewType.CENTER_LOTTIE.getViewType()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1134810fWm c1134810fWm = (C1134810fWm) next;
                    if (c1134810fWm != null) {
                        C1137170faa.LIZ(4, "MainPendantView", "12deal center lottie recover");
                        C1135710fYE c1135710fYE = c1134810fWm.LIZIZ;
                        if (c1135710fYE != null) {
                            z2 = c1135710fYE.LJFF;
                        } else {
                            z2 = false;
                        }
                        if (!z || c1135710fYE == null || !c1135710fYE.LJ) {
                            z3 = false;
                        }
                        G2(z2, c1134720fWd, z3);
                    }
                }
            }
            FrameLayout frameLayout = this.F;
            if (frameLayout != null) {
                C825110WIg c825110WIg = new C825110WIg(frameLayout);
                ArrayList arrayList = new ArrayList();
                Iterator<View> it2 = c825110WIg.iterator();
                while (true) {
                    C825100WIf c825100WIf = (C825100WIf) it2;
                    if (!c825100WIf.hasNext()) {
                        break;
                    }
                    Object next2 = c825100WIf.next();
                    if (next2 instanceof InterfaceC1136220fZ3) {
                        arrayList.add(next2);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    KeyEvent.Callback callback = (View) it3.next();
                    if ((callback instanceof InterfaceC1136220fZ3) && (interfaceC1136220fZ3 = (InterfaceC1136220fZ3) callback) != null) {
                        interfaceC1136220fZ3.LIZIZ();
                    }
                }
            }
            FrameLayout frameLayout2 = this.A;
            if (frameLayout2 != null) {
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, frameLayout2.getChildCount());
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it4 = intRangeUntil.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, ((IntIterator) it4).nextInt()));
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    View view = (View) it5.next();
                    if (view != null) {
                        tag = view.getTag(R.id.s9w);
                    } else {
                        tag = null;
                    }
                    if ((tag instanceof InterfaceC1136130fYu) && (interfaceC1136130fYu = (InterfaceC1136130fYu) tag) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeAnimationLayer. layerName=");
                        sb.append(interfaceC1136130fYu.LIZIZ());
                        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
                        interfaceC1136130fYu.cancelAnimation();
                        interfaceC1136130fYu.release();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, view);
                }
            }
            C1133690fUy c1133690fUy5 = c1134720fWd.LIZ;
            if (c1133690fUy5 != null && (c1134350fW2LJ = c1133690fUy5.LJ()) != null) {
                strLJIIIIZZ = c1134350fW2LJ.LJIIIIZZ();
            }
            if (Intrinsics.areEqual(strLJIIIIZZ, TEXT_TYPE.COUNT_DOWN.getType())) {
                DuxTextView duxTextView = this.f14047J;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                LinearLayout linearLayout = this.M;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            }
        }
    }

    public final void T2(final float f, final boolean z, final boolean z2) {
        C0ITQ.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView$updatePendantTopMargin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                float y;
                ConstraintLayout pendantRootView = this.this$0.getPendantRootView();
                if (pendantRootView != null && pendantRootView.getParent() != null) {
                    MainPendantView mainPendantView = this.this$0;
                    if (!mainPendantView.V0 && ((z2 && mainPendantView.getY() < f) || (!z2 && this.this$0.getY() != f))) {
                        MainPendantView mainPendantView2 = this.this$0;
                        if (z) {
                            y = mainPendantView2.getY();
                        } else {
                            y = 0.0f;
                        }
                        mainPendantView2.b1 = y;
                        MainPendantView mainPendantView3 = this.this$0;
                        ViewPropertyAnimator viewPropertyAnimatorD1 = mainPendantView3.D1(TuplesKt.to(Float.valueOf(mainPendantView3.getX()), Float.valueOf(f)));
                        viewPropertyAnimatorD1.setUpdateListener(new AUListenerS210S0100000_25(this.this$0, 23));
                        viewPropertyAnimatorD1.start();
                        C1137170faa.LIZ(4, "MainPendantView", "top margin start animation");
                    }
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    public final void G2(boolean z, C1134720fWd c1134720fWd, boolean z2) {
        C1134350fW2 c1134350fW2LJ;
        if (z) {
            d3(getCenterLottieRealView(), new ALambdaS85S0210000_25(this, z2, c1134720fWd, 4), false, z2);
            return;
        }
        C1133690fUy c1133690fUy = c1134720fWd.LIZ;
        if (c1133690fUy == null || (c1134350fW2LJ = c1133690fUy.LJ()) == null || c1134350fW2LJ.LIZJ() == null) {
            return;
        }
        d3(this.M, new ALambdaS856S0100000_25(this, 440), true, z2);
    }

    public final void O2(final C1134290fVw c1134290fVw, final boolean z, final Function0<Unit> function0) {
        if (c1134290fVw != null) {
            Integer numLJ = c1134290fVw.LJ();
            int iIntValue = 0;
            if (numLJ != null && numLJ.intValue() > 0 && z) {
                TransmitHandler transmitHandler = this.w;
                Runnable runnable = new Runnable() { // from class: X.0fYn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.z2(c1134290fVw, z, function0);
                    }
                };
                Integer numLJ2 = c1134290fVw.LJ();
                if (numLJ2 != null) {
                    iIntValue = numLJ2.intValue();
                }
                transmitHandler.postDelayed(runnable, iIntValue);
                return;
            }
            z2(c1134290fVw, z, function0);
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z1(X.C1134720fWd r8, boolean r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
        /*
            r7 = this;
            r4 = 1
            r3 = 0
            r6 = 0
            if (r9 == 0) goto L3a
            java.util.List<X.0fWm> r0 = r8.LIZIZ
            if (r0 == 0) goto L6b
            java.util.Iterator r5 = r0.iterator()
        Ld:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0fWm r0 = (X.C1134810fWm) r0
            int r1 = r0.LIZ
            com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType r0 = com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType.CENTER_LOTTIE
            int r0 = r0.getViewType()
            if (r1 != r0) goto Ld
        L24:
            X.0fWm r2 = (X.C1134810fWm) r2
            if (r2 == 0) goto L6b
            X.0fYE r0 = r2.LIZIZ
            if (r0 == 0) goto L6b
            X.0fYV r0 = r0.LIZ
            if (r0 == 0) goto L6b
            X.0fYD r0 = r0.LIZ
            if (r0 == 0) goto L6b
            boolean r0 = r0.LIZJ()
            if (r0 != r4) goto L6b
        L3a:
            java.lang.String r2 = "MainPendantView"
            java.lang.String r1 = "reset pendantUpdating: extend finish or other"
            r0 = 4
            X.C1137170faa.LIZ(r0, r2, r1)
            r7.v = r3
            X.0fZ4 r1 = r7.s
            if (r1 == 0) goto L61
            if (r9 == 0) goto L67
            X.0fUy r0 = r8.LIZ
            if (r0 == 0) goto L54
            X.0fVy r0 = r0.LIZLLL()
            if (r0 != 0) goto L5e
        L54:
            X.0fUy r0 = r8.LIZ
            if (r0 == 0) goto L67
            X.0fVw r0 = r0.LJFF()
            if (r0 == 0) goto L67
        L5e:
            r1.LIZIZ(r4)
        L61:
            if (r10 == 0) goto L66
            r10.invoke()
        L66:
            return
        L67:
            r4 = 0
            goto L5e
        L69:
            r2 = r6
            goto L24
        L6b:
            java.util.List<X.0fWm> r0 = r8.LIZIZ
            if (r0 == 0) goto L3a
            java.util.Iterator r5 = r0.iterator()
        L73:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0fWm r0 = (X.C1134810fWm) r0
            int r1 = r0.LIZ
            com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType r0 = com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType.CENTER_LOTTIE
            int r0 = r0.getViewType()
            if (r1 != r0) goto L73
            if (r2 == 0) goto L3a
            X.0fUy r0 = r8.LIZ
            if (r0 == 0) goto L96
            X.0fVy r0 = r0.LIZLLL()
            if (r0 != 0) goto L3a
        L96:
            X.0fUy r0 = r8.LIZ
            if (r0 == 0) goto La0
            X.0fVw r0 = r0.LJFF()
            if (r0 != 0) goto L3a
        La0:
            r7.P0 = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.Z1(X.0fWd, boolean, kotlin.jvm.functions.Function0):void");
    }

    public final void c3(final FrameLayout frameLayout, final FrameLayout frameLayout2, final C1135950fYc c1135950fYc) {
        float translationX;
        int width;
        float f;
        int width2;
        float f2;
        int width3;
        int width4;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (frameLayout2 != null) {
            translationX = frameLayout2.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        if (Q1()) {
            if (frameLayout != null) {
                width4 = frameLayout.getWidth();
            } else {
                width4 = 0;
            }
            f = -width4;
        } else {
            if (frameLayout != null) {
                width = frameLayout.getWidth();
            } else {
                width = 0;
            }
            f = width;
        }
        if (Q1()) {
            if (frameLayout2 != null) {
                width3 = frameLayout2.getWidth();
            } else {
                width3 = 0;
            }
            f2 = translationX - width3;
        } else {
            if (frameLayout2 != null) {
                width2 = frameLayout2.getWidth();
            } else {
                width2 = 0;
            }
            f2 = width2 + translationX;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout2, "translationX", translationX, f2).setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(duration, new C1136030fYk() { // from class: X.0fYS
            public DelegateAnimatorListener _d_p;

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout frameLayout3 = frameLayout2;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("11123exit onAnimationEnd ");
                FrameLayout frameLayout4 = frameLayout2;
                if (frameLayout4 != null) {
                    fValueOf = Float.valueOf(frameLayout4.getTranslationX());
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                C1137170faa.LIZ(3, "MainPendantView", StringBuilderCache.release(sb));
                this.T1();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        });
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(frameLayout, "translationX", f, 0.0f).setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(duration2, new C1136030fYk() { // from class: X.0fYQ
            public DelegateAnimatorListener _d_p;

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout frameLayout3 = frameLayout;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                C1136030fYk c1136030fYk = c1135950fYc;
                if (c1136030fYk != null) {
                    c1136030fYk.LIZ(animation);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1enter onAnimationEnd ");
                FrameLayout frameLayout4 = frameLayout;
                if (frameLayout4 != null) {
                    fValueOf = Float.valueOf(frameLayout4.getTranslationX());
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                C1137170faa.LIZ(3, "MainPendantView", StringBuilderCache.release(sb));
                this.T1();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        });
        animatorSet.playSequentially(duration, duration2);
        animatorSet.start();
    }

    public final void e2(FormatTextView formatTextView, C1134320fVz c1134320fVz, C1134380fW5 c1134380fW5) {
        int measuredWidth;
        ViewGroup.LayoutParams layoutParams;
        C1134330fW0 c1134330fW0LIZIZ;
        FrameLayout.LayoutParams layoutParams2;
        int iRoundToInt;
        int iRoundToInt2;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        FrameLayout.LayoutParams layoutParams3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealNormalPendantCapsuleText, FormatTextView");
        sb.append(formatTextView);
        sb.append(", PendantCapsule");
        sb.append(c1134320fVz);
        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
        C1135690fYC.LJFF(formatTextView, c1134380fW5);
        UIExtKt.LJ(formatTextView);
        if (formatTextView != null) {
            measuredWidth = formatTextView.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        int iRoundToInt3 = measuredWidth + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParams4 = null;
        if (formatTextView != null) {
            layoutParams = formatTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null && layoutParams3.width != iRoundToInt3) {
            layoutParams3.width = iRoundToInt3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView, layoutParams3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("12bottom cpasule container height changed ");
            sb2.append(iRoundToInt3);
            C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb2));
        }
        if (c1134320fVz != null) {
            c1134330fW0LIZIZ = c1134320fVz.LIZIZ();
        } else {
            c1134330fW0LIZIZ = null;
        }
        this.k = c1134330fW0LIZIZ;
        if (formatTextView != null) {
            layoutParams4 = formatTextView.getLayoutParams();
        }
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
            int i = layoutParams2.topMargin;
            if (c1134320fVz != null && (numLIZLLL2 = c1134320fVz.LIZLLL()) != null) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLIZLLL2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = v1;
            }
            if (i != iRoundToInt) {
                if (c1134320fVz != null && (numLIZLLL = c1134320fVz.LIZLLL()) != null) {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLIZLLL.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt2 = v1;
                }
                layoutParams2.topMargin = iRoundToInt2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView, layoutParams2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z2(X.C1134290fVw r11, boolean r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
        /*
            r10 = this;
            r5 = r11
            X.0fVx r0 = r5.LIZJ()
            r2 = 0
            if (r0 == 0) goto La6
            java.lang.String r1 = r0.LIZIZ()
        Lc:
            com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType r3 = com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType.PERMANENT
            java.lang.String r0 = r3.getType()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = 1
            r4 = r10
            r4.N2(r0, r1)
            X.0fVu r1 = r5.LIZ()
            android.widget.FrameLayout r0 = r4.B
            X.C1135690fYC.LIZLLL(r1, r0)
            X.0fVx r6 = r5.LIZJ()
            r8 = r13
            if (r6 == 0) goto La0
            boolean r0 = r4.h2()
            r7 = r12
            if (r0 == 0) goto L95
            java.lang.String r1 = r6.LIZIZ()
            java.lang.String r0 = r3.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L95
            X.0fVw r0 = r4.l
            if (r0 == 0) goto L4e
            X.0fVx r0 = r0.LIZJ()
            if (r0 == 0) goto L4e
            java.lang.String r2 = r0.LIZIZ()
        L4e:
            java.lang.String r0 = r3.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L95
            com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView r1 = r4.C
            if (r1 == 0) goto L63
            X.0fW5 r0 = r6.LJFF()
            X.C1135690fYC.LJFF(r1, r0)
        L63:
            com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView r1 = r4.D
            if (r1 == 0) goto L6e
            X.0fW5 r0 = r6.LJ()
            X.C1135690fYC.LJFF(r1, r0)
        L6e:
            android.widget.FrameLayout r2 = r4.B
            if (r2 == 0) goto L84
            com.ss.android.ugc.aweme.ui.UIExtKt.LJ(r2)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            if (r1 == 0) goto L84
            int r0 = r2.getMeasuredWidth()
            r1.width = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L84:
            if (r8 == 0) goto L89
            r8.invoke()
        L89:
            if (r7 == 0) goto L92
            X.0fYv r0 = r4.q
            if (r0 == 0) goto L92
            r0.LIZ(r4, r5)
        L92:
            r4.l = r5
        L94:
            return
        L95:
            kotlin.jvm.internal.ALambdaS25S0410000_25 r3 = new kotlin.jvm.internal.ALambdaS25S0410000_25
            r9 = 8
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r4.g2(r3, r7)
            goto L89
        La0:
            if (r8 == 0) goto L94
            r8.invoke()
            return
        La6:
            r1 = r2
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.z2(X.0fVw, boolean, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d2(X.C1134720fWd r13, boolean r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.d2(X.0fWd, boolean, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0222, code lost:
    
        if (r2.LIZJ() == true) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Type inference failed for: r4v78, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v2(X.C1134720fWd r29, boolean r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView.v2(X.0fWd, boolean, kotlin.jvm.functions.Function0):void");
    }

    @Override // X.InterfaceC1135920fYZ
    public final void r0(final C1134720fWd data, final boolean z, final boolean z2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(data, "data");
        C0ITQ.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView$updateData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (this.this$0.h2() && !z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateData failed isShowingExtend:");
                    sb.append(this.this$0.h2());
                    sb.append(", forceUpdate: ");
                    sb.append(z);
                    C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                } else {
                    this.this$0.setPendantUpdating(true);
                    InterfaceC1136230fZ4 onPendantCenterLottieListener = this.this$0.getOnPendantCenterLottieListener();
                    if (onPendantCenterLottieListener != null) {
                        onPendantCenterLottieListener.LIZ();
                    }
                    MainPendantView mainPendantView = this.this$0;
                    if (mainPendantView.f14049m == null || !data.LIZJ) {
                        mainPendantView.o = data;
                    }
                    QmiHandler.removeCallbacksAndMessages2(mainPendantView.w, null);
                    if (data.LIZJ) {
                        MainPendantView mainPendantView2 = this.this$0;
                        C1134720fWd c1134720fWd = mainPendantView2.f14049m;
                        if (c1134720fWd == null || !c1134720fWd.LIZJ) {
                            mainPendantView2.n = c1134720fWd;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("show temp data: ");
                        sb2.append(data);
                        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb2));
                        MainPendantView mainPendantView3 = this.this$0;
                        mainPendantView3.v2(data, z2, new ALambdaS550S0200000_25(mainPendantView3, (MainPendantView) function0, (Function0<Unit>) 85));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateNormalData: ");
                        sb3.append(data);
                        C1137170faa.LIZ(4, "MainPendantView", StringBuilderCache.release(sb3));
                        this.this$0.v2(data, z2, function0);
                    }
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    public static void d3(final View view, final Function0 function0, final boolean z, boolean z2) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        if (z2) {
            ArrayList arrayList = new ArrayList();
            String type = AnimationType.SCALE_X.getType();
            if (z) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                f = 1.0f;
                f2 = 0.0f;
            }
            arrayList.add(new C952703hC(type, CameraPositionSearchWaitTime.DEFAULT, 0, f, f2, false, null, 224));
            String type2 = AnimationType.SCALE_Y.getType();
            if (z) {
                f3 = 0.0f;
                f4 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = 0.0f;
            }
            arrayList.add(new C952703hC(type2, CameraPositionSearchWaitTime.DEFAULT, 0, f3, f4, true, null, BalanceExecutionNormalLow.ID));
            C1135690fYC.LIZIZ(arrayList, view, new C1136030fYk() { // from class: X.0BoH
                public DelegateAnimatorListener _d_p;

                @Override // X.C1136030fYk
                public final void LIZ(Animator animation) {
                    int i2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = view;
                    if (view2 != null) {
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        view2.setVisibility(i2);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }
            }, 0L);
            return;
        }
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public final void F2(C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, boolean z, Function0<Unit> function0) {
        ViewGroup.LayoutParams layoutParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1112233333展示扩展态 title:");
        sb.append(c1134380fW5);
        sb.append(", needAnimation: ");
        sb.append(z);
        C1137170faa.LIZ(3, "MainPendantView", StringBuilderCache.release(sb));
        FormatTextView formatTextView = this.C;
        if (formatTextView != null) {
            C1135690fYC.LJFF(formatTextView, c1134380fW5);
        }
        FormatTextView formatTextView2 = this.D;
        if (formatTextView2 != null) {
            C1135690fYC.LJFF(formatTextView2, c1134380fW52);
        }
        FrameLayout frameLayout = this.B;
        if (frameLayout != null) {
            UIExtKt.LJ(frameLayout);
        }
        int measuredWidth = 0;
        if (z) {
            int[] iArr = new int[2];
            iArr[0] = p1;
            FrameLayout frameLayout2 = this.B;
            if (frameLayout2 != null) {
                measuredWidth = frameLayout2.getMeasuredWidth();
            }
            iArr[1] = measuredWidth;
            ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(233L);
            duration.setInterpolator(x1);
            duration.addUpdateListener(new AUListenerS222S0200000_25(this, function0, 0));
            duration.start();
            return;
        }
        FrameLayout frameLayout3 = this.B;
        if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
            FrameLayout frameLayout4 = this.B;
            if (frameLayout4 != null) {
                measuredWidth = frameLayout4.getMeasuredWidth();
            }
            layoutParams.width = measuredWidth;
            FrameLayout frameLayout5 = this.B;
            if (frameLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout5, layoutParams);
            }
        }
        T1();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
