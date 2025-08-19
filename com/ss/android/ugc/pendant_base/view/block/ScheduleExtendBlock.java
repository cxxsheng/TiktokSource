package com.ss.android.ugc.pendant_base.view.block;

import X.C0XNL;
import X.C1126410fJE;
import X.C1127030fKE;
import X.C1130260fPR;
import X.C1130270fPS;
import X.C1132930fTk;
import X.C1132970fTo;
import X.C1133010fTs;
import X.C1141290fhE;
import X.C779860Ubl;
import X.InterfaceC1130010fP2;
import X.InterfaceC1132150fSU;
import X.InterfaceC1132370fSq;
import X.InterfaceC1136760fZv;
import X.RunnableC1130090fPA;
import X.ViewOnClickListenerC1129930fOu;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.view.block.ScheduleExtendBlock;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class ScheduleExtendBlock implements InterfaceC1130010fP2, InterfaceC1132370fSq, View.OnClickListener {
    public final ViewOnClickListenerC1129930fOu a;
    public final String b;
    public AppCompatTextView c;
    public ImageView d;
    public RemoteImageView e;
    public AppCompatTextView f;
    public View g;
    public View h;
    public int i;
    public String j;

    @Override // X.InterfaceC1130010fP2
    public final void release() {
    }

    public final View LJJLIIJ() {
        if (this.h == null) {
            View viewA = this.a.a(R.id.k2j);
            this.h = viewA;
            if (viewA != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewA, this);
            }
        }
        return this.h;
    }

    public final View LJJLJ() {
        if (this.g == null) {
            this.g = this.a.a(R.id.k2k);
        }
        return this.g;
    }

    public final ImageView LLIFFJFJJ() {
        if (this.d == null) {
            this.d = (ImageView) this.a.a(R.id.k3h);
        }
        return this.d;
    }

    @Override // X.InterfaceC1132370fSq
    public final void LLJJJ() {
        View viewLJJLJ = LJJLJ();
        if (viewLJJLJ != null && viewLJJLJ.getVisibility() == 0) {
            return;
        }
        UIUtils.setViewVisibility(LJJLJ(), 0);
        TimonTransmit.android_view_View_post(this.a, new RunnableC1130090fPA(this));
    }

    public final RemoteImageView LLLFF() {
        if (this.e == null) {
            this.e = (RemoteImageView) this.a.a(R.id.k3j);
        }
        return this.e;
    }

    public final AppCompatTextView LLLIIL() {
        if (this.f == null) {
            this.f = (AppCompatTextView) this.a.a(R.id.k3g);
        }
        return this.f;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        View viewLJJLJ = LJJLJ();
        if (viewLJJLJ != null && viewLJJLJ.getVisibility() == 0) {
            UIUtils.setViewVisibility(LJJLJ(), 8);
            TimonTransmit.android_view_View_post(this.a, new RunnableC1130090fPA(this));
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        ((C1126410fJE) bContext).LIZIZ(InterfaceC1132370fSq.class, this);
    }

    public ScheduleExtendBlock(ViewOnClickListenerC1129930fOu pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
        this.b = "ScheduleExtendBlock";
        this.j = "";
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJZ(this, view);
        } else {
            OperateMonitor.onClick(view, ScheduleExtendBlock.class.getName());
            LJJJZ(this, view);
        }
    }

    @Override // X.InterfaceC1132370fSq
    public final void LLJJIJIL(final Function0<Unit> function0) {
        int width;
        boolean z;
        View viewLJJLJ = LJJLJ();
        if (viewLJJLJ != null && viewLJJLJ.getVisibility() == 8) {
            function0.invoke();
            ALog.i(this.b, "hideWithAnimation id_cl_extend_task_layout is visible.");
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        View viewLJJLJ2 = LJJLJ();
        if (viewLJJLJ2 != null) {
            width = viewLJJLJ2.getWidth();
        } else {
            width = 0;
        }
        ValueAnimator duration = ValueAnimator.ofInt(width, (int) UIUtils.dip2Px(applicationContext, 48.0f)).setDuration(400L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideWithAnimation, start=");
        sb.append(width);
        sb.append(", visible=");
        View viewLJJLJ3 = LJJLJ();
        if (viewLJJLJ3 != null && viewLJJLJ3.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C779860Ubl.LIZJ(str, StringBuilderCache.release(sb));
        duration.addUpdateListener(new AUListenerS210S0100000_25(this, 34));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0fPM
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
                View viewLJJLJ4 = this.a.LJJLJ();
                if (viewLJJLJ4 != null) {
                    viewLJJLJ4.setVisibility(8);
                }
                View viewLJJLJ5 = this.a.LJJLJ();
                if (viewLJJLJ5 != null) {
                    viewLJJLJ5.setTranslationX(0.0f);
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJJLIIJ(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0fPP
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
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0fPK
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
                ALog.i(this.a.b, "hide animatorSet start v3");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ScheduleExtendBlock scheduleExtendBlock = this.a;
                TimonTransmit.android_view_View_post(scheduleExtendBlock.a, new RunnableC1130090fPA(scheduleExtendBlock));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                ALog.i(this.a.b, "hide animatorSet v3");
            }
        });
        animatorSet.start();
    }

    @Override // X.InterfaceC1132370fSq
    public final void LJLJJL(final Function0<Unit> function0) {
        int measuredWidth;
        int i;
        View viewLJJLJ = LJJLJ();
        if (viewLJJLJ != null && viewLJJLJ.getVisibility() == 0) {
            ALog.i(this.b, "showWithAnimation extendContainer is visible. ");
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJJLIIJ(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(400L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0fPO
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
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(this.a.LJJLIIJ(), 0);
            }
        });
        int[] iArr = new int[2];
        PopViewManager.LIZ.getClass();
        iArr[0] = (int) (UIUtils.dip2Px(PopViewManager.LIZJ(), 48.0f) / 1.0f);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824);
        View viewLJJLJ2 = LJJLJ();
        if (viewLJJLJ2 != null) {
            viewLJJLJ2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        View viewLJJLJ3 = LJJLJ();
        if (viewLJJLJ3 != null) {
            measuredWidth = viewLJJLJ3.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        iArr[1] = measuredWidth;
        ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(400L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.addUpdateListener(new AUListenerS210S0100000_25(this, 35));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0fPN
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
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(this.a.LJJLJ(), 0);
                UIUtils.setViewVisibility(this.a.LJJLIIJ(), 8);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, duration);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0fPL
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
                ALog.i(this.a.b, "animatorSet2 start v3");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ScheduleExtendBlock scheduleExtendBlock = this.a;
                TimonTransmit.android_view_View_post(scheduleExtendBlock.a, new RunnableC1130090fPA(scheduleExtendBlock));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                ALog.i(this.a.b, "onAnimationEnd v3");
            }
        });
        if (this.i == 2) {
            final List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.j, new String[]{"/"}, false, 0, 6, (Object) null);
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show num scroll animation, text=");
            sb.append(this.j);
            C779860Ubl.LIZJ(str, StringBuilderCache.release(sb));
            if (listSplit$default.size() >= 2) {
                try {
                    i = Integer.parseInt((String) listSplit$default.get(1));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.blo.sch34", "swani", "java/lang/Throwable", ProfileManager.VERSION);
                    i = 0;
                }
                final int length = ((String) listSplit$default.get(1)).length();
                C779860Ubl.LIZJ(this.b, "amount=" + i);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
                valueAnimatorOfInt.setStartDelay(200L);
                valueAnimatorOfInt.setDuration(1200L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Br8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(listSplit$default.get(0));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("%0");
                            sb3.append(length);
                            sb3.append('d');
                            String str2 = String.format(StringBuilderCache.release(sb3), Arrays.copyOf(new Object[]{v.getAnimatedValue()}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            sb2.append(str2);
                            List<String> list = listSplit$default;
                            sb2.append(list.get(list.size() - 1));
                            String strRelease = StringBuilderCache.release(sb2);
                            AppCompatTextView appCompatTextViewLLLIIL = this.LLLIIL();
                            if (appCompatTextViewLLLIIL != null) {
                                appCompatTextViewLLLIIL.setText(strRelease);
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.pen.v.blo.ScheduleExtendBlock$showWithAnimation$5$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                            AppCompatTextView appCompatTextViewLLLIIL2 = this.LLLIIL();
                            if (appCompatTextViewLLLIIL2 != null) {
                                appCompatTextViewLLLIIL2.setText(StringsKt__StringsJVMKt.replace$default(this.j, "/", "", false, 4, (Object) null));
                            }
                        }
                    }
                });
                valueAnimatorOfInt.start();
            }
        }
        animatorSet2.start();
    }

    public static void LJJJZ(ScheduleExtendBlock scheduleExtendBlock, View view) {
        String simpleName;
        scheduleExtendBlock.getClass();
        InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) GoldPendantService.INSTANCE.query(InterfaceC1132150fSU.class);
        if (interfaceC1132150fSU != null) {
            interfaceC1132150fSU.LLLLLLJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(scheduleExtendBlock.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.blo.sch34", "com_ss_android_ugc_pendant_base_view_block_ScheduleExtendBlock_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1132370fSq
    public final void LLLLLJIL(C1130260fPR c1130260fPR, C1132970fTo c1132970fTo) {
        String strLIZ;
        boolean z;
        String strLIZ2;
        C1130270fPS c1130270fPSLIZ;
        String strLJFF;
        C1133010fTs c1133010fTsLJI;
        C1132930fTk c1132930fTkLJFF;
        DylitePendantIcon dylitePendantIconLJFF;
        C1133010fTs c1133010fTsLJI2;
        C1132930fTk c1132930fTkLJFF2;
        C1133010fTs c1133010fTsLJI3;
        C1132930fTk c1132930fTkLJII;
        C1130270fPS c1130270fPSLIZ2;
        Integer numLIZLLL;
        String strReplace$default;
        C1130270fPS c1130270fPSLIZ3;
        String strLJFF2;
        String strLJIIIIZZ;
        C1130270fPS c1130270fPSLIZ4;
        if (this.c == null) {
            this.c = (AppCompatTextView) this.a.a(R.id.k3k);
        }
        AppCompatTextView appCompatTextView = this.c;
        String strLJFF3 = null;
        if (appCompatTextView != null) {
            if (c1130260fPR != null && (c1130270fPSLIZ4 = c1130260fPR.LIZ()) != null) {
                strLJIIIIZZ = c1130270fPSLIZ4.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            appCompatTextView.setText(strLJIIIIZZ);
        }
        AppCompatTextView appCompatTextViewLLLIIL = LLLIIL();
        if (appCompatTextViewLLLIIL != null) {
            if (c1130260fPR != null && (c1130270fPSLIZ3 = c1130260fPR.LIZ()) != null && (strLJFF2 = c1130270fPSLIZ3.LJFF()) != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJFF2, "/", "", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            appCompatTextViewLLLIIL.setText(strReplace$default);
        }
        if (c1130260fPR != null && (c1130270fPSLIZ2 = c1130260fPR.LIZ()) != null && (numLIZLLL = c1130270fPSLIZ2.LIZLLL()) != null) {
            this.i = numLIZLLL.intValue();
        }
        String str = "";
        if (c1132970fTo == null || (c1133010fTsLJI3 = c1132970fTo.LJI()) == null || (c1132930fTkLJII = c1133010fTsLJI3.LJII()) == null || (strLIZ = c1132930fTkLJII.LIZ()) == null) {
            strLIZ = "";
        }
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "#FFFFFF";
        if (z) {
            strLIZ = "#FFFFFF";
        }
        if (this.c == null) {
            this.c = (AppCompatTextView) this.a.a(R.id.k3k);
        }
        AppCompatTextView appCompatTextView2 = this.c;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextColor(C1127030fKE.LIZ(strLIZ));
        }
        if (c1132970fTo == null || (c1133010fTsLJI2 = c1132970fTo.LJI()) == null || (c1132930fTkLJFF2 = c1133010fTsLJI2.LJFF()) == null || (strLIZ2 = c1132930fTkLJFF2.LIZ()) == null) {
            strLIZ2 = "";
        }
        if (strLIZ2.length() == 0) {
            if (this.i != 0) {
                str2 = "#FACE15";
            }
            strLIZ2 = str2;
        }
        AppCompatTextView appCompatTextViewLLLIIL2 = LLLIIL();
        if (appCompatTextViewLLLIIL2 != null) {
            appCompatTextViewLLLIIL2.setTextColor(C1127030fKE.LIZ(strLIZ2));
        }
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 486);
        if (c1132970fTo != null && (c1133010fTsLJI = c1132970fTo.LJI()) != null && (c1132930fTkLJFF = c1133010fTsLJI.LJFF()) != null && (dylitePendantIconLJFF = c1132930fTkLJFF.LJFF()) != null) {
            strLJFF3 = dylitePendantIconLJFF.LJFF();
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJFF3)) {
            ImageView imageViewLLIFFJFJJ = LLIFFJFJJ();
            if (imageViewLLIFFJFJJ != null) {
                imageViewLLIFFJFJJ.setVisibility(8);
            }
            RemoteImageView remoteImageViewLLLFF = LLLFF();
            if (remoteImageViewLLLFF != null) {
                remoteImageViewLLLFF.setVisibility(0);
            }
            C1141290fhE.LIZ("pendant_template", LLLFF(), strLJFF3, new ALambdaS888S0100000_4(aLambdaS856S0100000_25, (Function0<Unit>) 806));
        } else {
            aLambdaS856S0100000_25.invoke();
        }
        if (c1130260fPR != null && (c1130270fPSLIZ = c1130260fPR.LIZ()) != null && (strLJFF = c1130270fPSLIZ.LJFF()) != null) {
            str = strLJFF;
        }
        this.j = str;
    }
}
