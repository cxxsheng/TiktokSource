package com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.bottom;

import X.C10882047h;
import X.C1132940fTl;
import X.C992003nX;
import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.ug_common.flip.FlipDotView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipTextView;
import com.ss.android.ugc.aweme.ui.FontType;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.text.Format;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.ALambdaS4S0600000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class PendantBottomPresenter extends QPresenter {
    public static final List<String> o = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID});
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(854));
    public DuxTextView b;
    public DuxTextView c;
    public View d;
    public View e;
    public FlipTextView f;
    public FlipTextView g;
    public FlipDotView h;
    public FlipTextView i;
    public FlipTextView j;
    public FlipTextView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public PendantAwardData f12339m;
    public Integer n;

    public final void U() {
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            duxTextView.setText(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("可领取", "#FFFFFF", false, null, 14.0f, null))));
        }
    }

    public final void V(PendantAwardData pendantAwardData) {
        int i;
        if (pendantAwardData.LJ) {
            i = pendantAwardData.LIZLLL;
        } else {
            i = pendantAwardData.LIZJ;
        }
        Integer num = this.n;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.n = Integer.valueOf(i);
        FlipTextView flipTextView = this.k;
        if (flipTextView != null) {
            flipTextView.setText("仅差");
        }
        int i2 = i / 1000;
        int i3 = i % 1000;
        int i4 = i3 / 100;
        int i5 = i3 % 100;
        int i6 = i5 / 10;
        int i7 = i5 % 10;
        if (i2 > 0) {
            FlipTextView flipTextView2 = this.f;
            if (flipTextView2 != null) {
                flipTextView2.setVisibility(0);
            }
            FlipTextView flipTextView3 = this.f;
            if (flipTextView3 != null) {
                flipTextView3.LIZ(o, 0, i2, AFLambdaS353S0000000_1.get$arr$(398));
            }
        } else {
            FlipTextView flipTextView4 = this.f;
            if (flipTextView4 != null) {
                flipTextView4.setVisibility(8);
            }
        }
        FlipTextView flipTextView5 = this.g;
        if (flipTextView5 != null) {
            flipTextView5.LIZ(o, 0, i4, AFLambdaS353S0000000_1.get$arr$(399));
        }
        FlipDotView flipDotView = this.h;
        if (flipDotView != null) {
            flipDotView.setPrefix(String.valueOf(i4));
        }
        FlipTextView flipTextView6 = this.i;
        if (flipTextView6 != null) {
            flipTextView6.LIZ(o, 0, i6, AFLambdaS353S0000000_1.get$arr$(400));
        }
        FlipTextView flipTextView7 = this.j;
        if (flipTextView7 != null) {
            flipTextView7.LIZ(o, 0, i7, AFLambdaS353S0000000_1.get$arr$(401));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(PendantAwardData pendantAwardData) {
        if (this.l) {
            this.f12339m = pendantAwardData;
            return;
        }
        this.l = true;
        ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(this, 408);
        DuxTextView duxTextView = this.b;
        DuxTextView duxTextView2 = this.c;
        View view = this.d;
        View view2 = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAward, award=");
        sb.append(pendantAwardData);
        ALog.i("PendantBottomPresenter", StringBuilderCache.release(sb));
        if (duxTextView != null && duxTextView2 != null && view != 0) {
            if (pendantAwardData.LIZIZ > 0) {
                if (view2 != null && !Intrinsics.areEqual(view2, duxTextView)) {
                    W(view2, duxTextView, null);
                } else {
                    duxTextView.setTranslationY(0.0f);
                    duxTextView.setVisibility(0);
                }
                int i = pendantAwardData.LIZIZ;
                final ALambdaS4S0600000_1 aLambdaS4S0600000_1 = new ALambdaS4S0600000_1(pendantAwardData, (PendantAwardData) this, (PendantBottomPresenter) duxTextView2, (DuxTextView) view, (View) duxTextView, (DuxTextView) aLambdaS832S0100000_1, (Function0<Unit>) 0);
                DuxTextView duxTextView3 = this.b;
                if (duxTextView3 != null) {
                    duxTextView3.setText(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsKt.listOf((Object[]) new C1132940fTl[]{new C1132940fTl("+", "#FACE15", false, null, 11.0f, null), new C1132940fTl(((Format) this.a.getValue()).format(Float.valueOf(i / 100.0f)), "#FACE15", false, FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName(), 17.0f, null), new C1132940fTl("元", "#FACE15", false, null, 10.0f, null)})));
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(2000L);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03Zq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Function0<Unit> function0 = aLambdaS4S0600000_1;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                valueAnimatorOfFloat.start();
                return;
            }
            if (pendantAwardData.LIZ == PendantAwardData.TaskStatus.DONE) {
                U();
            } else {
                V(pendantAwardData);
                duxTextView2 = view;
            }
            if (view2 != null && !Intrinsics.areEqual(view2, duxTextView2)) {
                W(view2, duxTextView2, new ALambdaS276S0300000_1(this, (PendantBottomPresenter) duxTextView2, (View) aLambdaS832S0100000_1, (Function0<Unit>) 11));
                return;
            }
            duxTextView2.setTranslationY(0.0f);
            duxTextView2.setVisibility(0);
            this.e = duxTextView2;
            aLambdaS832S0100000_1.invoke();
            return;
        }
        aLambdaS832S0100000_1.invoke();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<PendantAwardData> qLiveData;
        this.b = (DuxTextView) getQuery().find(R.id.bgp).viewNullable();
        this.c = (DuxTextView) getQuery().find(R.id.z1i).viewNullable();
        this.d = getQuery().find(R.id.om__res_0x7f0a61db).viewNullable();
        this.e = null;
        this.f = (FlipTextView) getQuery().find(R.id.i_v).viewNullable();
        this.g = (FlipTextView) getQuery().find(R.id.i_w).viewNullable();
        this.i = (FlipTextView) getQuery().find(R.id.i_x).viewNullable();
        this.j = (FlipTextView) getQuery().find(R.id.i_y).viewNullable();
        this.h = (FlipDotView) getQuery().find(R.id.i_u).viewNullable();
        this.k = (FlipTextView) getQuery().find(R.id.om_).viewNullable();
        C10882047h c10882047h = new C10882047h(-1, Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), UIExtKt.LIZLLL(FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName()));
        FlipTextView flipTextView = this.f;
        if (flipTextView != null) {
            flipTextView.setTextAttr(c10882047h);
        }
        FlipTextView flipTextView2 = this.g;
        if (flipTextView2 != null) {
            flipTextView2.setTextAttr(c10882047h);
        }
        FlipTextView flipTextView3 = this.i;
        if (flipTextView3 != null) {
            flipTextView3.setTextAttr(c10882047h);
        }
        FlipTextView flipTextView4 = this.j;
        if (flipTextView4 != null) {
            flipTextView4.setTextAttr(c10882047h);
        }
        FlipDotView flipDotView = this.h;
        if (flipDotView != null) {
            flipDotView.setTextAttr(c10882047h);
        }
        FlipTextView flipTextView5 = this.k;
        if (flipTextView5 != null) {
            flipTextView5.setTextAttr(new C10882047h(-1, Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Typeface.DEFAULT));
        }
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null && (shareFissionFeedVMLIZ = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ.e) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 41), false);
        }
    }

    public static void W(final View view, final View view2, final Function0 function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        objectAnimatorOfFloat.setDuration(220L);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.46f, 0.0f, 0.18f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03Ye
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ float b = 0.0f;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setTranslationY(this.b);
                view.setVisibility(0);
            }
        });
        final float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, fRoundToInt, 0.0f);
        objectAnimatorOfFloat2.setDuration(220L);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.46f, 0.0f, 0.18f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03Yd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view2.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view2.setTranslationY(fRoundToInt);
                view2.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet.start();
    }
}
