package kotlin.jvm.internal;

import X.AbstractC20490614zt;
import X.C1138570fcq;
import X.C1140480ffv;
import X.C1140490ffw;
import X.C918503bg;
import X.InterfaceC904903Yu;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SequenceItemProviderWrapper;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.StickyBottomViewState;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.bottom.PendantBottomPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS276S0300000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(ImageView imageView, ImageView imageView2, TextView textView, List<String> list) {
        super(0);
        this.$t = list;
        this.l0 = imageView;
        this.l1 = imageView2;
        this.l2 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = lottieAnimationView;
        this.l0 = lottieAnimationView2;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS276S0300000_1(Js2NativeEvent js2NativeEvent, PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = js2NativeEvent;
        this.l2 = playletInnerStickyBottomPresenter;
        this.l0 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static final Object invoke$6(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        return ((SequenceItemProviderWrapper) aLambdaS276S0300000_1.l2).LIZ.LIZ(aLambdaS276S0300000_1.l1, aLambdaS276S0300000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        ((PendantBottomPresenter) aLambdaS276S0300000_1.l2).e = (View) aLambdaS276S0300000_1.l1;
        Function0 function0 = (Function0) aLambdaS276S0300000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        ((PendantBottomPresenter) aLambdaS276S0300000_1.l2).e = (View) aLambdaS276S0300000_1.l1;
        Function0 function0 = (Function0) aLambdaS276S0300000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        UIUtils.setViewVisibility((LottieAnimationView) aLambdaS276S0300000_1.l1, 8);
        UIUtils.setViewVisibility((View) aLambdaS276S0300000_1.l0, 8);
        ((Function0) aLambdaS276S0300000_1.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        UIUtils.setViewVisibility((LottieAnimationView) aLambdaS276S0300000_1.l1, 8);
        UIUtils.setViewVisibility((View) aLambdaS276S0300000_1.l0, 8);
        ((Function0) aLambdaS276S0300000_1.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        T t2 = ((Ref.ObjectRef) aLambdaS276S0300000_1.l1).element;
        if (t2 != 0) {
            ((View) aLambdaS276S0300000_1.l2).removeOnLayoutChangeListener((View.OnLayoutChangeListener) t2);
        }
        ((Function0) aLambdaS276S0300000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        T t2 = ((Ref.ObjectRef) aLambdaS276S0300000_1.l1).element;
        if (t2 != 0) {
            ((View) aLambdaS276S0300000_1.l2).removeOnLayoutChangeListener((View.OnLayoutChangeListener) t2);
        }
        ((Function0) aLambdaS276S0300000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        ((View) aLambdaS276S0300000_1.l2).setAlpha(0.0f);
        ((View) aLambdaS276S0300000_1.l0).setAlpha(1.0f);
        ((Function2) aLambdaS276S0300000_1.l1).invoke((View) aLambdaS276S0300000_1.l2, (View) aLambdaS276S0300000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        ((ImageView) aLambdaS276S0300000_1.l0).setRotation(90.0f);
        ((TextView) aLambdaS276S0300000_1.l1).setText(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS276S0300000_1.l2, "\n", null, null, 0, null, null, 62, null));
        ((TextView) aLambdaS276S0300000_1.l1).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        Map<String, String> mapLIZIZ;
        List list = (List) aLambdaS276S0300000_1.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS276S0300000_1.l1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC904903Yu interfaceC904903Yu = ((C918503bg) it.next()).LJ;
            if (interfaceC904903Yu != null && (mapLIZIZ = interfaceC904903Yu.LIZIZ(videoItemParams)) != null) {
                linkedHashMap.putAll(mapLIZIZ);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        boolean z;
        XReadableMap map;
        XReadableMap params = ((Js2NativeEvent) aLambdaS276S0300000_1.l1).getParams();
        if (params != null && (map = params.getMap("data")) != null) {
            z = map.getBoolean("hasCoupon");
        } else {
            z = false;
        }
        PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter = (PlayletInnerStickyBottomPresenter) aLambdaS276S0300000_1.l2;
        StickyBottomViewState stickyBottomViewState = StickyBottomViewState.CLOSE;
        HashMap map2 = new HashMap();
        JSONObject jSONObject = (JSONObject) aLambdaS276S0300000_1.l0;
        map2.put("hasCoupon", Boolean.valueOf(z));
        map2.put("series_id", jSONObject.optString("series_id"));
        playletInnerStickyBottomPresenter.V(stickyBottomViewState, map2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        AbstractC20490614zt abstractC20490614zt = ((NormalTimerTaskExecutor) aLambdaS276S0300000_1.l2).LIZLLL.get((FrameLayout) aLambdaS276S0300000_1.l1);
        try {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aLambdaS276S0300000_1.l0;
            if (layoutParams != null && !(layoutParams instanceof FrameLayout.LayoutParams) && abstractC20490614zt != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC20490614zt, layoutParams);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.exe.NormalTimerTaskExecutor$addPendantView$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (abstractC20490614zt != null) {
            abstractC20490614zt.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        final C1140490ffw c1140490ffw = (C1140490ffw) aLambdaS276S0300000_1.l2;
        final View view = (View) aLambdaS276S0300000_1.l0;
        final Function0 function0 = (Function0) aLambdaS276S0300000_1.l1;
        c1140490ffw.getClass();
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.03qX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                View contentView = c1140490ffw.getContentView();
                if (contentView != null) {
                    final View view2 = view;
                    final C1140490ffw c1140490ffw2 = c1140490ffw;
                    final Function0<Unit> function02 = function0;
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                    int width = iArr[0] + (view2.getWidth() / 2);
                    int height = (iArr[1] + (view2.getHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) - ScreenUtils.getStatusBarHeight();
                    View contentView2 = c1140490ffw2.getContentView();
                    if (contentView2 != null) {
                        contentView2.setPivotX(width);
                    }
                    View contentView3 = c1140490ffw2.getContentView();
                    if (contentView3 != null) {
                        contentView3.setPivotY(height);
                    }
                    final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    final int statusBarHeight = ScreenUtils.getStatusBarHeight();
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_X, 0.0f, 1.02f), ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_Y, 0.0f, 1.02f));
                    animatorSet.setDuration(250L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_X, 1.02f, 1.0f), ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_Y, 1.02f, 1.0f));
                    animatorSet2.setStartDelay(250L);
                    animatorSet2.setDuration(80L);
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(330L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(animatorSet, animatorSet2, objectAnimatorOfFloat);
                    animatorSet3.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.03qY
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c1140490ffw2.LIZ();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c1140490ffw2.LIZ();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1140490ffw2, view2, 0, iRoundToInt, statusBarHeight);
                            function02.invoke();
                        }
                    });
                    animatorSet3.start();
                    c1140490ffw2.LJ = animatorSet3;
                }
            }
        }, 150L);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        view.setPivotX(view.getWidth() / 2);
        view.setPivotY(view.getHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 1.1f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.8f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(150L);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.1f, 0.9f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.05f));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(150L);
        animatorSet3.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.95f, 1.02f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.05f, 0.98f));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setDuration(150L);
        animatorSet4.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.02f, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.98f, 1.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.playSequentially(animatorSet, animatorSet2, animatorSet3, animatorSet4);
        animatorSet5.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.03q5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setPivotY(r1.getHeight() / 2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setPivotY(r1.getHeight() / 2);
            }
        });
        animatorSet5.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS276S0300000_1 aLambdaS276S0300000_1) {
        final C1140480ffv c1140480ffv = (C1140480ffv) aLambdaS276S0300000_1.l2;
        final View view = (View) aLambdaS276S0300000_1.l0;
        final Function0 function0 = (Function0) aLambdaS276S0300000_1.l1;
        c1140480ffv.getClass();
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.03qb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iRoundToInt;
                View contentView = c1140480ffv.getContentView();
                if (contentView != null) {
                    final C1140480ffv c1140480ffv2 = c1140480ffv;
                    final View view2 = view;
                    final Function0<Unit> function02 = function0;
                    View contentView2 = c1140480ffv2.getContentView();
                    if (contentView2 != null) {
                        contentView2.setPivotX(c1140480ffv2.getWidth() / 2);
                    }
                    View contentView3 = c1140480ffv2.getContentView();
                    if (contentView3 != null) {
                        contentView3.setPivotY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 107, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int[] iArr = new int[2];
                    View viewLJII = C2209831BUc.LJII();
                    if (viewLJII != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJII, iArr);
                    }
                    int i = iArr[1];
                    if (i > 0) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 113, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
                        i = iArr2[1];
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 119, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    final int i2 = i - iRoundToInt;
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_X, 0.0f, 1.02f), ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_Y, 0.0f, 1.02f));
                    animatorSet.setDuration(250L);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_X, 1.02f, 1.0f), ObjectAnimator.ofFloat(contentView, (Property<View, Float>) View.SCALE_Y, 1.02f, 1.0f));
                    animatorSet2.setDuration(80L);
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playSequentially(animatorSet, animatorSet2);
                    animatorSet3.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.03qc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c1140480ffv2.LIZ();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c1140480ffv2.LIZ();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1140480ffv2, view2, 0, iRoundToInt2, i2);
                            function02.invoke();
                        }
                    });
                    animatorSet3.start();
                    c1140480ffv2.LJ = animatorSet3;
                }
            }
        }, 150L);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        view.setPivotX(view.getWidth() / 2);
        view.setPivotY(view.getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 1.1f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.8f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(150L);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.1f, 0.9f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.05f));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(150L);
        animatorSet3.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.95f, 1.02f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.05f, 0.98f));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setDuration(150L);
        animatorSet4.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.02f, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.98f, 1.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.playSequentially(animatorSet, animatorSet2, animatorSet3, animatorSet4);
        animatorSet5.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.03qd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setPivotY(r1.getHeight() / 2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setPivotY(r1.getHeight() / 2);
            }
        });
        animatorSet5.start();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(FeedPauseModeModulesManager feedPauseModeModulesManager, FeedPauseModeModulesManager feedPauseModeModulesManager2, List<C918503bg> list, VideoItemParams videoItemParams) {
        super(0);
        this.$t = videoItemParams;
        this.l2 = feedPauseModeModulesManager;
        this.l0 = feedPauseModeModulesManager2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS276S0300000_1(SequenceItemProviderWrapper sequenceItemProviderWrapper, Object obj, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.l2 = sequenceItemProviderWrapper;
        this.l1 = obj;
        this.l0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS276S0300000_1(NormalTimerTaskExecutor normalTimerTaskExecutor, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = normalTimerTaskExecutor;
        this.l1 = frameLayout;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(PendantBottomPresenter pendantBottomPresenter, PendantBottomPresenter pendantBottomPresenter2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = pendantBottomPresenter;
        this.l1 = pendantBottomPresenter2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(C1140480ffv c1140480ffv, C1140480ffv c1140480ffv2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = c1140480ffv;
        this.l0 = c1140480ffv2;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(C1140490ffw c1140490ffw, C1140490ffw c1140490ffw2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = c1140490ffw;
        this.l0 = c1140490ffw2;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(View view, Object obj, Object obj2, Function2<Object, Object, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = view;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS276S0300000_1(Ref.ObjectRef objectRef, Ref.ObjectRef<View.OnLayoutChangeListener> objectRef2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = view;
    }
}
