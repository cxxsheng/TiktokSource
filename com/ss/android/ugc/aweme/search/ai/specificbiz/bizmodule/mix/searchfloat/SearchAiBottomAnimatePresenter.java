package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import X.C1191700h0X;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomAnimatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomVM;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchAiBottomAnimatePresenter extends QPresenter implements ByteXGenericLifecycleObserver {
    public AnimatorSet A;
    public boolean a;
    public int c;
    public boolean e;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12020m;
    public boolean n;
    public final TransmitHandler q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public float f12021t;
    public Integer u;
    public int v;
    public int w;
    public AnimatorSet x;
    public AnimatorSet y;
    public AnimatorSet z;
    public int b = 1;
    public String d = "general_search";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 396));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 397));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 398));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 395));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 613));
    public final AObjectS164S0100000_26 k = new AObjectS164S0100000_26(this, 116);
    public final AObjectS164S0100000_26 o = new AObjectS164S0100000_26(this, 117);
    public final AObjectS164S0100000_26 p = new AObjectS164S0100000_26(this, 118);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Z();
    }

    public final View T() {
        return (View) this.i.getValue();
    }

    public final SearchAiBottomVM U() {
        return (SearchAiBottomVM) this.j.getValue();
    }

    public final TextView W() {
        return (TextView) this.h.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.e) {
            reset();
        } else {
            X();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        reset();
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final void X() {
        if (!this.n) {
            TransmitHandler transmitHandler = this.q;
            if (transmitHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                transmitHandler = null;
            }
            QmiHandler.removeMessages2(transmitHandler, 2);
            this.r = Math.max(0L, this.r - (System.currentTimeMillis() - this.s));
            this.n = true;
        }
    }

    public final void Z() {
        this.n = false;
        if (this.r > 0) {
            TransmitHandler transmitHandler = this.q;
            TransmitHandler transmitHandler2 = null;
            if (transmitHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                transmitHandler = null;
            }
            QmiHandler.removeMessages2(transmitHandler, 2);
            this.s = System.currentTimeMillis();
            TransmitHandler transmitHandler3 = this.q;
            if (transmitHandler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            } else {
                transmitHandler2 = transmitHandler3;
            }
            transmitHandler2.sendEmptyMessageDelayed(2, this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Unit> qLiveData3;
        super.onUnBind();
        if (!this.a) {
            return;
        }
        SearchAiBottomVM searchAiBottomVMU = U();
        if (searchAiBottomVMU != null && (qLiveData3 = searchAiBottomVMU.b) != null) {
            qLiveData3.removeObserver(this.k);
        }
        SearchAiBottomVM searchAiBottomVMU2 = U();
        if (searchAiBottomVMU2 != null && (qLiveData2 = searchAiBottomVMU2.c) != null) {
            qLiveData2.removeObserver(this.o);
        }
        SearchAiBottomVM searchAiBottomVMU3 = U();
        if (searchAiBottomVMU3 != null && (qLiveData = searchAiBottomVMU3.a) != null) {
            qLiveData.removeObserver(this.p);
        }
    }

    public final void reset() {
        this.n = false;
        AnimatorSet animatorSet = this.z;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.y;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.r = 0L;
        this.s = 0L;
        TransmitHandler transmitHandler = this.q;
        TransmitHandler transmitHandler2 = null;
        if (transmitHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            transmitHandler = null;
        }
        QmiHandler.removeMessages2(transmitHandler, 1);
        TransmitHandler transmitHandler3 = this.q;
        if (transmitHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            transmitHandler2 = transmitHandler3;
        }
        QmiHandler.removeMessages2(transmitHandler2, 2);
        Y();
    }

    public final int V() {
        Integer numValueOf;
        int iIntValue;
        TextView textViewW = W();
        Integer numValueOf2 = null;
        if (textViewW != null) {
            numValueOf = Integer.valueOf(textViewW.getVisibility());
        } else {
            numValueOf = null;
        }
        View viewT = T();
        if (viewT != null) {
            numValueOf2 = Integer.valueOf(viewT.getVisibility());
        }
        TextView textViewW2 = W();
        int iIntValue2 = 8;
        if (textViewW2 != null) {
            textViewW2.setVisibility(8);
        }
        View viewT2 = T();
        if (viewT2 != null) {
            viewT2.setVisibility(8);
        }
        getView().measure(0, 0);
        TextView textViewW3 = W();
        if (textViewW3 != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 8;
            }
            textViewW3.setVisibility(iIntValue);
        }
        View viewT3 = T();
        if (viewT3 != null) {
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            }
            viewT3.setVisibility(iIntValue2);
        }
        return getView().getMeasuredWidth();
    }

    public final void Y() {
        SearchAiBottomVM searchAiBottomVMU = U();
        if (searchAiBottomVMU != null) {
            searchAiBottomVMU.g = false;
        }
        View view = getView();
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        layoutParams.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        View view2 = (View) this.f.getValue();
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -2;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        View view3 = (View) this.g.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
        TextView textViewW = W();
        if (textViewW != null) {
            textViewW.setVisibility(8);
        }
        View viewT = T();
        if (viewT != null) {
            viewT.setVisibility(8);
        }
    }

    public SearchAiBottomAnimatePresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0h0d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return false;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message msg) {
                AnimatorSet animatorSet;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 && (animatorSet = this.a.A) != null) {
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        AnimatorSet animatorSet2 = this.a.x;
                        if (animatorSet2 == null) {
                            return;
                        }
                        animatorSet2.start();
                        return;
                    }
                    SearchAiBottomAnimatePresenter searchAiBottomAnimatePresenter = this.a;
                    searchAiBottomAnimatePresenter.r = 0L;
                    if (searchAiBottomAnimatePresenter.f12020m) {
                        TransmitHandler transmitHandler2 = searchAiBottomAnimatePresenter.q;
                        if (transmitHandler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("handler");
                            transmitHandler2 = null;
                        }
                        transmitHandler2.sendEmptyMessageDelayed(2, 500L);
                        return;
                    }
                    Function0<Unit> function0 = searchAiBottomAnimatePresenter.l;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    SearchAiBottomAnimatePresenter searchAiBottomAnimatePresenter2 = this.a;
                    if (searchAiBottomAnimatePresenter2.c != 1 && searchAiBottomAnimatePresenter2.U() != null) {
                        SearchAiBottomVM.Yk1(2);
                    }
                    AnimatorSet animatorSet3 = this.a.z;
                    if (animatorSet3 == null) {
                        return;
                    }
                    animatorSet3.start();
                    return;
                }
                AnimatorSet animatorSet4 = this.a.y;
                if (animatorSet4 == null) {
                    return;
                }
                animatorSet4.start();
            }
        });
        QmiHandler.setName2(transmitHandler, "SearchAiBottomAnimatePresenter_<init>_handler");
        this.q = transmitHandler;
        this.f12021t = 0.75f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        int iIntValue;
        boolean zBooleanValue;
        int iIntValue2;
        float fFloatValue;
        boolean z;
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Unit> qLiveData3;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue3;
        if (!(qModel instanceof C1191700h0X)) {
            return;
        }
        this.a = true;
        C1191700h0X c1191700h0X = (C1191700h0X) qModel;
        Integer numLJI = c1191700h0X.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        this.c = iIntValue;
        String str = c1191700h0X.l;
        if (str == null) {
            str = "general_search";
        }
        this.d = str;
        Boolean bool = c1191700h0X.f3033m;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
        this.w = getView().getMeasuredHeight();
        this.v = getView().getMeasuredHeight();
        Integer numLJIIJ = c1191700h0X.LJIIJ();
        if (numLJIIJ != null) {
            iIntValue2 = numLJIIJ.intValue();
        } else {
            iIntValue2 = 1;
        }
        this.b = iIntValue2;
        Float fLJFF = c1191700h0X.LJFF();
        if (fLJFF != null) {
            fFloatValue = fLJFF.floatValue();
        } else {
            fFloatValue = 0.75f;
        }
        this.f12021t = fFloatValue;
        getView().setAlpha(1.0f);
        reset();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, this.f12021t));
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0h0h
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.a.getView().setAlpha(this.a.f12021t);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0h0i
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.getView().setAlpha(this.a.f12021t);
            }
        });
        this.x = animatorSet;
        int i = this.b;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        int iIntValue4 = 8;
        Integer numValueOf3 = null;
        TransmitHandler transmitHandler = null;
        if (z) {
            this.v = V();
            TextView textViewW = W();
            if (textViewW != null) {
                numValueOf = Integer.valueOf(textViewW.getVisibility());
            } else {
                numValueOf = null;
            }
            View viewT = T();
            if (viewT != null) {
                numValueOf2 = Integer.valueOf(viewT.getVisibility());
            } else {
                numValueOf2 = null;
            }
            TextView textViewW2 = W();
            if (textViewW2 != null) {
                textViewW2.setVisibility(0);
            }
            View viewT2 = T();
            if (viewT2 != null) {
                viewT2.setVisibility(0);
            }
            getView().measure(0, 0);
            TextView textViewW3 = W();
            if (textViewW3 != null) {
                if (numValueOf != null) {
                    iIntValue3 = numValueOf.intValue();
                } else {
                    iIntValue3 = 8;
                }
                textViewW3.setVisibility(iIntValue3);
            }
            View viewT3 = T();
            if (viewT3 != null) {
                if (numValueOf2 != null) {
                    iIntValue4 = numValueOf2.intValue();
                }
                viewT3.setVisibility(iIntValue4);
            }
            this.w = getView().getMeasuredWidth();
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.w, this.v);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(valueAnimatorOfInt, this, 37));
            if (this.b == 2) {
                animatorSet2.play(valueAnimatorOfInt);
            }
            animatorSet2.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0h0g
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.a.Y();
                    this.a.getView().setAlpha(this.a.f12021t);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0h0c
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.Y();
                    this.a.getView().setAlpha(this.a.f12021t);
                    SearchAiBottomVM searchAiBottomVMU = this.a.U();
                    if (searchAiBottomVMU != null && searchAiBottomVMU.f != null) {
                        C1191550h0I.LIZJ(this.a.getQContext(), "click_close", null, this.a.d);
                    }
                }
            });
            this.y = animatorSet2;
            AnimatorSet animatorSet3 = new AnimatorSet();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.v, this.w);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS208S0200000_1(valueAnimatorOfInt2, this, 36));
            if (this.b == 2) {
                animatorSet3.play(valueAnimatorOfInt2);
            }
            animatorSet3.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0h0e
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.a.getView().setAlpha(1.0f);
                    TextView textViewW4 = this.a.W();
                    if (textViewW4 != null) {
                        textViewW4.setVisibility(0);
                    }
                    View viewT4 = this.a.T();
                    if (viewT4 != null) {
                        viewT4.setVisibility(0);
                    }
                    SearchAiBottomVM searchAiBottomVMU = this.a.U();
                    if (searchAiBottomVMU != null) {
                        searchAiBottomVMU.g = true;
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0h0f
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Integer num = this.a.u;
                    if (num != null) {
                        long jIntValue = num.intValue();
                        TransmitHandler transmitHandler2 = this.a.q;
                        if (transmitHandler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("handler");
                            transmitHandler2 = null;
                        }
                        transmitHandler2.sendEmptyMessageDelayed(1, jIntValue);
                    }
                }
            });
            this.z = animatorSet3;
            SearchAiBottomVM searchAiBottomVMU = U();
            if (searchAiBottomVMU != null) {
                searchAiBottomVMU.d = new ALambdaS857S0100000_26(this, 611);
            }
            SearchAiBottomVM searchAiBottomVMU2 = U();
            if (searchAiBottomVMU2 != null) {
                searchAiBottomVMU2.e = new ALambdaS857S0100000_26(this, 612);
            }
            this.u = c1191700h0X.LIZIZ();
            Integer numLJIIIIZZ = c1191700h0X.LJIIIIZZ();
            if (numLJIIIIZZ != null) {
                long jIntValue = numLJIIIIZZ.intValue();
                TransmitHandler transmitHandler2 = this.q;
                if (transmitHandler2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                    transmitHandler2 = null;
                }
                QmiHandler.removeMessages2(transmitHandler2, 2);
                this.r = jIntValue;
                this.s = System.currentTimeMillis();
                TransmitHandler transmitHandler3 = this.q;
                if (transmitHandler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                } else {
                    transmitHandler = transmitHandler3;
                }
                transmitHandler.sendEmptyMessageDelayed(2, jIntValue);
            }
            this.l = new ALambdaS551S0200000_26(this, qModel, 46);
        } else if (i == 1) {
            TextView textViewW4 = W();
            if (textViewW4 != null) {
                textViewW4.setVisibility(0);
            }
            TextView textViewW5 = W();
            if (textViewW5 != null) {
                numValueOf3 = Integer.valueOf(textViewW5.getVisibility());
            }
            TextView textViewW6 = W();
            if (textViewW6 != null) {
                textViewW6.setVisibility(0);
            }
            getView().measure(0, 0);
            TextView textViewW7 = W();
            if (textViewW7 != null) {
                if (numValueOf3 != null) {
                    iIntValue4 = numValueOf3.intValue();
                }
                textViewW7.setVisibility(iIntValue4);
            }
            this.w = getView().getMeasuredWidth();
            this.v = V();
            AnimatorSet animatorSet4 = new AnimatorSet();
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(this.w, this.v);
            valueAnimatorOfInt3.addUpdateListener(new AUListenerS208S0200000_1(valueAnimatorOfInt3, this, 38));
            if (this.b == 1) {
                animatorSet4.playTogether(valueAnimatorOfInt3);
            }
            animatorSet4.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0h0j
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    TextView textViewW8 = this.a.W();
                    if (textViewW8 != null) {
                        textViewW8.setVisibility(8);
                    }
                }
            });
            this.A = animatorSet4;
        }
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null) {
            Lifecycle lifecycle = fragment.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(this);
            }
            SearchAiBottomVM searchAiBottomVMU3 = U();
            if (searchAiBottomVMU3 != null && (qLiveData3 = searchAiBottomVMU3.b) != null) {
                qLiveData3.observe(fragment, this.k);
            }
            SearchAiBottomVM searchAiBottomVMU4 = U();
            if (searchAiBottomVMU4 != null && (qLiveData2 = searchAiBottomVMU4.c) != null) {
                qLiveData2.observe(fragment, this.o);
            }
            SearchAiBottomVM searchAiBottomVMU5 = U();
            if (searchAiBottomVMU5 != null && (qLiveData = searchAiBottomVMU5.a) != null) {
                qLiveData.observe(fragment, this.p);
            }
        }
    }
}
