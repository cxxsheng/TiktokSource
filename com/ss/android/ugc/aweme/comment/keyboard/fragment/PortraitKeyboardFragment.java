package com.ss.android.ugc.aweme.comment.keyboard.fragment;

import X.C1044620dBJ;
import X.C1052230dNa;
import X.C1053000dOp;
import X.C1055040dS7;
import X.C1055690dTA;
import X.C564380Ly5;
import X.InterfaceC1048240dH9;
import X.InterfaceC1052210dNY;
import X.InterfaceC1055730dTE;
import X.RunnableC1058580dXp;
import X.ViewTreeObserverOnGlobalLayoutListenerC1059230dYs;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.experiment.CommentNeedKeepKeyboardWhenShowing;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.PortraitInputPanel;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PortraitKeyboardFragment extends Fragment implements InterfaceC1055730dTE, InterfaceC1048240dH9, SceneInterface {
    public View d;
    public int e;
    public int f;
    public Observer<BreakPointUpdate> g;
    public ViewTreeObserverOnGlobalLayoutListenerC1059230dYs h;
    public boolean j;
    public boolean k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f8976m;
    public Animator n;
    public Animator o;
    public ViewGroup p;
    public boolean r;
    public boolean s;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(179));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8977t = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(152));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(178));
    public final PortraitInputPanel c = new PortraitInputPanel(this, this);

    @Override // X.InterfaceC1048240dH9
    public final LifecycleOwner getPageLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/keyboard/fragment/PortraitKeyboardFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PortraitKeyboardFragment";
    }

    @Override // X.InterfaceC1055730dTE
    public final InterfaceC1052210dNY getPanel() {
        PortraitInputPanel portraitInputPanel = this.c;
        Intrinsics.checkNotNull(portraitInputPanel);
        return portraitInputPanel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.g;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.g = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            audioCommentPlayStateModel.LJIIIZ("jump_other_page");
            commentServiceLLLL.LLJJIJIL(activity, audioCommentPlayStateModel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C1055690dTA inputContext;
        PortraitInputPanel portraitInputPanel;
        C1055690dTA inputContext2;
        super.onResume();
        if (this.r && (portraitInputPanel = this.c) != null && (inputContext2 = portraitInputPanel.getInputContext()) != null) {
            inputContext2.LJIIL(true);
        }
        PortraitInputPanel portraitInputPanel2 = this.c;
        if (portraitInputPanel2 != null && (inputContext = portraitInputPanel2.getInputContext()) != null && inputContext.LJII()) {
            Looper looperMyLooper = Looper.myLooper();
            Intrinsics.checkNotNull(looperMyLooper);
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "PortraitKeyboardFragment_onResume");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0dXN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1055690dTA inputContext3;
                    C1055690dTA inputContext4;
                    if (this.a.k || !((Boolean) CommentNeedKeepKeyboardWhenShowing.LIZ.getValue()).booleanValue()) {
                        PortraitInputPanel portraitInputPanel3 = this.a.c;
                        if (portraitInputPanel3 != null && (inputContext4 = portraitInputPanel3.getInputContext()) != null) {
                            inputContext4.LJIIL(false);
                        }
                        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                        PortraitInputPanel portraitInputPanel4 = this.a.c;
                        if (portraitInputPanel4 != null) {
                            inputContext3 = portraitInputPanel4.getInputContext();
                        } else {
                            inputContext3 = null;
                        }
                        c1036370cy0.getClass();
                        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext3);
                        if (interfaceC1049550dJGLIZ != null) {
                            interfaceC1049550dJGLIZ.openKeyboard(true, 0L, false);
                        }
                    }
                }
            }, 500L);
        }
    }

    public final void uV() {
        ValueAnimator valueAnimator = this.f8976m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.e), Integer.valueOf(this.f));
        this.f8976m = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(150L);
        }
        ValueAnimator valueAnimator2 = this.f8976m;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS209S0100000_24(this, 13));
        }
        ValueAnimator valueAnimator3 = this.f8976m;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void vV() {
        boolean z;
        C1055690dTA inputContext;
        PortraitInputPanel portraitInputPanel = this.c;
        if (portraitInputPanel != null && (inputContext = portraitInputPanel.getInputContext()) != null && inputContext.h) {
            z = true;
        } else {
            z = false;
        }
        int iLIZLLL = CommentKeyboardUtils.LIZLLL(false, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyboardFragment#onOpened: panelHeight=");
        sb.append(iLIZLLL);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (C1044620dBJ.LJIILL(this.p) != iLIZLLL) {
            C1044620dBJ.LJJJLL(this.p, iLIZLLL);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preload = ");
        sb2.append(this.s);
        sb2.append(" panelHeight = ");
        sb2.append(iLIZLLL);
        C1053000dOp.LJI(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1055730dTE
    public final void hideFragment() {
        boolean z;
        C1055690dTA inputContext;
        ValueAnimator valueAnimator;
        Animator animator;
        Animator animator2;
        ValueAnimator valueAnimator2;
        Activity activity;
        C1052230dNa.LIZJ("Fragment#hideFragment");
        this.k = false;
        ViewTreeObserverOnGlobalLayoutListenerC1059230dYs viewTreeObserverOnGlobalLayoutListenerC1059230dYs = this.h;
        if (viewTreeObserverOnGlobalLayoutListenerC1059230dYs != null) {
            C1052230dNa.LIZJ("KeyboardPopupWindow: release");
            viewTreeObserverOnGlobalLayoutListenerC1059230dYs.f = 0;
            viewTreeObserverOnGlobalLayoutListenerC1059230dYs.e = false;
            QmiHandler.removeMessages2(viewTreeObserverOnGlobalLayoutListenerC1059230dYs.i, viewTreeObserverOnGlobalLayoutListenerC1059230dYs.o);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1059230dYs.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1059230dYs);
            Context context = viewTreeObserverOnGlobalLayoutListenerC1059230dYs.a;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1059230dYs);
            }
        }
        ValueAnimator valueAnimator3 = this.l;
        if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator2 = this.l) != null) {
            valueAnimator2.cancel();
        }
        Animator animator3 = this.n;
        if (animator3 != null && animator3.isRunning() && (animator2 = this.n) != null) {
            animator2.cancel();
        }
        Animator animator4 = this.o;
        if (animator4 != null && animator4.isRunning() && (animator = this.o) != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimator4 = this.f8976m;
        if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = this.f8976m) != null) {
            valueAnimator.cancel();
        }
        View view = getView();
        Property property = View.TRANSLATION_Y;
        float[] fArr = new float[1];
        PortraitInputPanel portraitInputPanel = this.c;
        if (portraitInputPanel != null && (inputContext = portraitInputPanel.getInputContext()) != null && inputContext.h) {
            z = true;
        } else {
            z = false;
        }
        fArr[0] = CommentKeyboardUtils.LIZLLL(false, z);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr).setDuration(150L);
        this.o = duration;
        if (duration != null) {
            duration.setInterpolator((Interpolator) this.f8977t.getValue());
        }
        Animator animator5 = this.o;
        if (animator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator5, new Animator.AnimatorListener() { // from class: X.0dXq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a.getView();
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            });
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setBackgroundColor(this.e);
        }
        Animator animator6 = this.o;
        if (animator6 != null) {
            animator6.start();
        }
        ((C564380Ly5) this.q.getValue()).LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        EmojiServiceProxy.get().LJJJ(newConfig);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            viewFindViewById = activity.findViewById(R.id.d_s_res_0x7f0a205e);
        } else {
            viewFindViewById = null;
        }
        this.d = viewFindViewById;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Transparent);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060261);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0dXW
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                    }
                    if (!this.s) {
                        C1055040dS7.LIZ(true, 0, Long.valueOf(System.currentTimeMillis()));
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        PortraitInputPanel portraitInputPanel = this.c;
        if (portraitInputPanel != null) {
            portraitInputPanel.onViewCreated(view);
        }
        if (this.s) {
            view.setVisibility(8);
            C1053000dOp.LJI("KeyboardFragment#onViewCreated: preload view gone");
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
        breakPointConfig.setOrientation(2);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0dxY
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                BreakPointClass horizontalBreakPoint = windowSizeWithPageSize.getHorizontalBreakPoint();
                BreakPointClass breakPointClass = BreakPointClass.LIZJ;
                if (Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ)) {
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final PortraitKeyboardFragment portraitKeyboardFragment = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0dXS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1055690dTA inputContext;
                            InputFunctionConfig inputFunctionConfig;
                            PortraitInputPanel portraitInputPanel2 = portraitKeyboardFragment.c;
                            if (portraitInputPanel2 != null && (inputContext = portraitInputPanel2.getInputContext()) != null && (inputFunctionConfig = inputContext.A) != null && inputFunctionConfig.isEmojiDisabled()) {
                                C1044620dBJ.LJJJLL(portraitKeyboardFragment.p, 0);
                                return;
                            }
                            ViewGroup viewGroup = portraitKeyboardFragment.p;
                            int i = Constants.LIZ;
                            C1044620dBJ.LJJJLL(viewGroup, Constants.LJIILLIIL);
                        }
                    });
                }
            }
        };
        duxWindowAdaptManager.getClass();
        this.g = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    @Override // X.InterfaceC1055730dTE
    public final void showFragment(String tag, FragmentManager fm) {
        boolean z;
        PortraitInputPanel portraitInputPanel;
        C1055690dTA inputContext;
        C1055690dTA inputContext2;
        Animator animator;
        Animator animator2;
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.k = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment#showFragment: ");
        sb.append(this.j);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (!this.j) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1059230dYs viewTreeObserverOnGlobalLayoutListenerC1059230dYs = this.h;
        if (viewTreeObserverOnGlobalLayoutListenerC1059230dYs != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1059230dYs.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1059230dYs);
            TimonTransmit.android_view_View_post(viewTreeObserverOnGlobalLayoutListenerC1059230dYs.b, new RunnableC1058580dXp(viewTreeObserverOnGlobalLayoutListenerC1059230dYs));
        }
        ValueAnimator valueAnimator2 = this.l;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.l) != null) {
            valueAnimator.cancel();
        }
        Animator animator3 = this.n;
        if (animator3 != null && animator3.isRunning() && (animator2 = this.n) != null) {
            animator2.cancel();
        }
        Animator animator4 = this.o;
        if (animator4 != null && animator4.isRunning() && (animator = this.o) != null) {
            animator.cancel();
        }
        this.n = ObjectAnimator.ofFloat(getView(), (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
        PortraitInputPanel portraitInputPanel2 = this.c;
        if (portraitInputPanel2 != null && (inputContext2 = portraitInputPanel2.getInputContext()) != null && inputContext2.i) {
            z = true;
        } else {
            z = false;
        }
        long duration = 200;
        if (z || ((portraitInputPanel = this.c) != null && (inputContext = portraitInputPanel.getInputContext()) != null && inputContext.k)) {
            Animator animator5 = this.n;
            if (animator5 != null) {
                animator5.setDuration(150L);
            }
            Animator animator6 = this.n;
            if (animator6 != null) {
                animator6.setInterpolator((Interpolator) this.f8977t.getValue());
            }
        } else {
            View view = getView();
            if (view != null) {
                view.setVisibility(8);
            }
            ALog.i("CommentListR", "defaultAnimation");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
            this.l = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            }
            ValueAnimator valueAnimator3 = this.l;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS209S0100000_24(this, 14));
            }
            ValueAnimator valueAnimator4 = this.l;
            if (valueAnimator4 != null) {
                valueAnimator4.setDuration(200L);
            }
            ValueAnimator valueAnimator5 = this.l;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
            Animator animator7 = this.n;
            if (animator7 != null) {
                animator7.setDuration(200L);
            }
            Animator animator8 = this.n;
            if (animator8 != null) {
                animator8.setInterpolator((Interpolator) this.u.getValue());
            }
        }
        Animator animator9 = this.n;
        if (animator9 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator9, new Animator.AnimatorListener() { // from class: X.0dXT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    PortraitInputPanel portraitInputPanel3;
                    C1055690dTA inputContext3;
                    View view2;
                    C1055690dTA inputContext4;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PortraitInputPanel portraitInputPanel4 = this.a.c;
                    if (((portraitInputPanel4 != null && (inputContext4 = portraitInputPanel4.getInputContext()) != null && inputContext4.i) || ((portraitInputPanel3 = this.a.c) != null && (inputContext3 = portraitInputPanel3.getInputContext()) != null && inputContext3.k)) && (view2 = this.a.getView()) != null) {
                        view2.setVisibility(0);
                    }
                    PortraitInputPanel portraitInputPanel5 = this.a.c;
                    if (portraitInputPanel5 != null) {
                        portraitInputPanel5.onShow();
                    }
                }
            });
        }
        Animator animator10 = this.n;
        if (animator10 != null) {
            animator10.start();
        }
        if (this.r) {
            View view2 = getView();
            if (view2 != null) {
                Runnable runnable = new Runnable() { // from class: X.0dY2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.uV();
                    }
                };
                Animator animator11 = this.n;
                if (animator11 != null) {
                    duration = animator11.getDuration();
                }
                TimonTransmit.android_view_View_postDelayed(view2, runnable, duration);
            }
        } else {
            uV();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C564380Ly5) this.q.getValue()).LIZ(R.id.d_s_res_0x7f0a205e, (ViewGroup) activity.findViewById(android.R.id.content));
            View view3 = this.d;
            if (view3 != null) {
                view3.setImportantForAccessibility(1);
            }
        }
        C1055040dS7.LIZ(false, 0, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        PortraitInputPanel portraitInputPanel = this.c;
        if (portraitInputPanel != null) {
            portraitInputPanel.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4 = 0
            r2 = 2131559501(0x7f0d044d, float:1.8744348E38)
            if (r8 != 0) goto La0
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r1.getCurrentActivity()
            if (r0 == 0) goto La0
            android.app.Activity r0 = r1.getCurrentActivity()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r2, r8, r4)
        L1f:
            android.os.Bundle r1 = r6.getArguments()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "showInDialog"
            boolean r4 = r1.getBoolean(r0)
        L2b:
            r6.r = r4
            if (r4 == 0) goto L31
            r6.d = r3
        L31:
            if (r3 == 0) goto L9e
            r0 = 2131393901(0x7f0a7d6d, float:1.8408471E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L3c:
            r6.p = r0
            boolean r0 = r6.s
            if (r0 != 0) goto L5c
            android.os.Bundle r1 = r6.getArguments()
            r4 = 0
            if (r1 == 0) goto L95
            java.lang.String r0 = "showKeyBoardDelay"
            long r1 = r1.getLong(r0)
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L95
            X.0dXs r0 = new X.0dXs
            r0.<init>()
            t.TimonTransmit.android_view_View_postDelayed(r3, r0, r1)
        L5c:
            X.0dYs r2 = new X.0dYs
            android.content.Context r0 = r6.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r2.<init>(r0, r3)
            r6.h = r2
            X.0dXc r0 = new X.0dXc
            r0.<init>()
            r2.j = r0
            boolean r0 = r6.s
            if (r0 == 0) goto L7f
            r6.vV()
        L7b:
            r0 = 1
            r6.j = r0
            return r3
        L7f:
            android.view.View r0 = r2.getContentView()
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(r0, r2)
            android.view.View r1 = r2.b
            X.0dXp r0 = new X.0dXp
            r0.<init>(r2)
            t.TimonTransmit.android_view_View_post(r1, r0)
            goto L7b
        L95:
            X.0dXr r0 = new X.0dXr
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r3, r0)
            goto L5c
        L9e:
            r0 = 0
            goto L3c
        La0:
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r7, r2, r8, r4)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
