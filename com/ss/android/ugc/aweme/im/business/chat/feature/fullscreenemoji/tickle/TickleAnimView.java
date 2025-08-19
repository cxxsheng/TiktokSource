package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C0XNL;
import X.C1725470utS;
import X.ViewTreeObserverOnGlobalLayoutListenerC569340MEn;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class TickleAnimView extends FrameLayout {
    public static final int k;
    public static final int l;
    public static final int n;
    public static final int o;
    public ImageView a;
    public LottieAnimationView b;
    public Animator c;
    public Animator d;
    public float e;
    public int f;
    public Function0<Unit> g;
    public C1725470utS h;
    public final CoroutineScope i;
    public ViewTreeObserverOnGlobalLayoutListenerC569340MEn j;

    /* renamed from: m, reason: collision with root package name */
    public static final int f10462m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LivePhotoEditExperiments.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 212, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    static {
        float f = 350;
        k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 30;
        n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LIZJ(boolean z) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            j = 40;
        } else {
            j = 20;
        }
        BuildersKt__Builders_commonKt.launch$default(this.i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TickleAnimView$vibrate$1(j, null), 2, null);
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vibrate scope launch duration: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.tickle.TickleAnimView", "com_ss_android_ugc_aweme_im_business_chat_feature_fullscreenemoji_tickle_TickleAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(float f, boolean z) {
        C1725470utS c1725470utS;
        View view;
        this.e = f;
        setTranslationY(f);
        if (z && (c1725470utS = this.h) != null && (view = c1725470utS.LIZIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(IMGrowthAsyncExtKt.LJFF("TickleAnimView")));
    }

    public final void LIZ(final View view, final boolean z) {
        long j;
        C1725470utS c1725470utS;
        LIZJ(true);
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, -17.0f, 12.0f, -7.0f, 5.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(800L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0MEm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setRotation(0.0f);
                TickleAnimView tickleAnimView = this;
                tickleAnimView.d = null;
                if (z && (function0 = tickleAnimView.g) != null) {
                    function0.invoke();
                }
            }
        });
        if (!z && (c1725470utS = this.h) != null && !c1725470utS.LJIIL) {
            j = 50;
        } else {
            j = 0;
        }
        objectAnimatorOfFloat.setStartDelay(j);
        objectAnimatorOfFloat.start();
        this.d = objectAnimatorOfFloat;
    }
}
