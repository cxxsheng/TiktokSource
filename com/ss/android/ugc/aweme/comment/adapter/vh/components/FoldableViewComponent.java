package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1037950d0Y;
import X.AbstractC1040350d4Q;
import X.C05TR;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1038440d1L;
import X.C1038460d1N;
import X.C1038520d1T;
import X.C1039360d2p;
import X.C1039820d3Z;
import X.C1044620dBJ;
import X.C1045080dC3;
import X.C1053000dOp;
import X.C1059240dYt;
import X.C1068710doA;
import X.C2310951FRa;
import X.InterfaceC1038570d1Y;
import X.InterfaceC1039280d2h;
import X.InterfaceC961310b0w;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS37S0001000_23;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FoldableViewComponent extends AbstractC1037950d0Y {
    public DuxTextView LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<View> LJII = new ArrayList();
    public final C1038460d1N LJIIJ = new C1038460d1N();

    public final BuryView2 LJJIIJ() {
        BuryComponent buryComponent = (BuryComponent) LJIIIIZZ(BuryComponent.class);
        if (buryComponent != null) {
            BuryView2 buryView2 = buryComponent.LJI;
            if (buryView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            } else {
                return buryView2;
            }
        }
        return null;
    }

    public final View LJJIIJZLJL() {
        DiggComponent diggComponent = (DiggComponent) LJIIIIZZ(DiggComponent.class);
        if (diggComponent != null) {
            DiggNewView2 diggNewView2 = diggComponent.LJI;
            if (diggNewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            } else {
                return diggNewView2;
            }
        }
        return null;
    }

    public final void LJJI() {
        KeyEvent.Callback callback;
        KeyEvent.Callback callback2;
        CommentItemViewState commentItemViewState;
        C1039820d3Z c1039820d3Z = (C1039820d3Z) LJIIIIZZ(C1039820d3Z.class);
        ConstraintLayout constraintLayout = null;
        if (c1039820d3Z != null) {
            callback = c1039820d3Z.LJIIIIZZ;
        } else {
            callback = null;
        }
        if (callback instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) callback;
        } else {
            C1039360d2p c1039360d2p = (C1039360d2p) LJIIIIZZ(C1039360d2p.class);
            if (c1039360d2p != null) {
                callback2 = c1039360d2p.LJIIIZ;
            } else {
                callback2 = null;
            }
            if (callback2 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) callback2;
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        boolean z = false;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && commentItemViewState.LJIJJ()) {
            z = true;
        }
        if (z) {
            constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 3, R.id.d_j_res_0x7f0a202d, 3);
            constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 4, R.id.d_j_res_0x7f0a202d, 4);
        } else {
            constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 3, R.id.d_t_res_0x7f0a1fe7, 3);
            constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 4, R.id.d_t_res_0x7f0a1fe7, 4);
        }
        constraintSet.applyTo(constraintLayout);
    }

    public final String LJJIII() {
        String strRelease = "";
        for (View view : this.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("name ");
            sb.append(view.getClass().getSimpleName());
            sb.append(" id is ");
            sb.append(view.getId());
            sb.append(" alpha ");
            sb.append(view.getAlpha());
            sb.append(' ');
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public final boolean LJJIFFI() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        Context context;
        Fragment fragment;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        InterfaceC1039280d2h interfaceC1039280d2h3;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        Boolean boolValueOf = null;
        if (vHSharedDataComponentLIZIZ2 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ3 != null && (interfaceC1039280d2h3 = vHSharedDataComponentLIZIZ3.LJII) != null) {
            context = interfaceC1039280d2h3.getContext();
        } else {
            context = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null && (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ4.LJII) != null) {
            fragment = interfaceC1039280d2h2.getFragment();
        } else {
            fragment = null;
        }
        if (CommentListQualityOptExp.LIZJ()) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ5 != null) {
                boolValueOf = Boolean.valueOf(((Boolean) vHSharedDataComponentLIZIZ5.LJIILIIL.getValue()).booleanValue());
            }
        } else {
            boolValueOf = Boolean.valueOf(C1068710doA.LIZIZ());
        }
        if ((videoCommentPageParamLJJIIZI == null || !videoCommentPageParamLJJIIZI.isLandscape()) && !C1059240dYt.LIZ() && Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && !C1045080dC3.LIZ(context) && !(fragment instanceof ReplyTreeListFragment) && ((vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || interfaceC1039280d2h.LIZJ())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJII() {
        CommentItemViewState commentItemViewState;
        boolean z;
        T tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String strLIZ;
        LottieAnimationView lottieAnimationView;
        T tInflate;
        ViewStub viewStub;
        LottieAnimationView lottieAnimationView2;
        CommentItemViewState commentItemViewState2;
        Comment comment;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        Comment comment2;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && commentItemViewState.getComment() != null) {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null && (comment2 = commentItemViewState4.getComment()) != null && comment2.getUserBuried()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                LottieAnimationView lottieAnimationView3 = null;
                if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null && commentItemViewState2.getComment() != null) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    Context contextLJIIIZ = LJIIIZ();
                    Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) contextLJIIIZ;
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState3 = c1037960d0Z4.LIZ) != null) {
                        comment = commentItemViewState3.getComment();
                    } else {
                        comment = null;
                    }
                    commentServiceLLLL.LLJJIJIL(fragmentActivity, new AudioCommentPlayStateModel(2, comment, null));
                }
                final C1038460d1N c1038460d1N = this.LJIIJ;
                this.LJIIIZ = true;
                View viewLJIIL = LJIIL();
                final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 217);
                final ALambdaS855S0100000_24 aLambdaS855S0100000_242 = new ALambdaS855S0100000_24(this, 218);
                LottieAnimationView lottieAnimationView4 = c1038460d1N.LIZ;
                if (lottieAnimationView4 != null && lottieAnimationView4.isAnimating() && (lottieAnimationView2 = c1038460d1N.LIZ) != null) {
                    lottieAnimationView2.cancelAnimation();
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (viewLJIIL != null) {
                    tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id.cs5);
                } else {
                    tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
                }
                objectRef.element = tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == 0) {
                    if (viewLJIIL != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id._4re_res_0x7f0ac766)) != null) {
                        tInflate = viewStub.inflate();
                    } else {
                        tInflate = 0;
                    }
                    objectRef.element = tInflate;
                }
                View view = (View) objectRef.element;
                c1038460d1N.LIZIZ = view;
                if (view != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cs4)) != null) {
                    lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0d1K
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function0 = aLambdaS855S0100000_24;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            objectRef.element.setVisibility(8);
                            Function0<Unit> function0 = aLambdaS855S0100000_242;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            Function0<Unit> function0 = aLambdaS855S0100000_242;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1038460d1N.LIZ, "alpha", 0.0f);
                            if (objectAnimatorOfFloat != null) {
                                objectAnimatorOfFloat.setDuration(200L);
                                final Ref.ObjectRef<View> objectRef2 = objectRef;
                                final C1038460d1N c1038460d1N2 = c1038460d1N;
                                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0d1M
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                        objectRef2.element.setVisibility(8);
                                        c1038460d1N2.LIZ = null;
                                    }
                                });
                                objectAnimatorOfFloat.start();
                            }
                        }
                    });
                    lottieAnimationView3 = lottieAnimationView;
                }
                c1038460d1N.LIZ = lottieAnimationView3;
                if (lottieAnimationView3 != null && (strLIZ = C2310951FRa.LIZ("heartbroken")) != null && strLIZ.length() != 0) {
                    C2310951FRa.LIZIZ(strLIZ, new InterfaceC1038570d1Y() { // from class: X.0d1O
                        @Override // X.InterfaceC1038570d1Y
                        public final void LIZ(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            View view2 = objectRef.element;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                        }

                        @Override // X.InterfaceC1038570d1Y
                        public final void LIZIZ(LottieComposition lottieComposition) {
                            Intrinsics.checkNotNullParameter(lottieComposition, "lottieComposition");
                            LottieAnimationView lottieAnimationView5 = c1038460d1N.LIZ;
                            if (lottieAnimationView5 != null) {
                                Ref.ObjectRef<View> objectRef2 = objectRef;
                                lottieAnimationView5.setAlpha(1.0f);
                                lottieAnimationView5.setImageAssetDelegate(null);
                                lottieAnimationView5.setComposition(lottieComposition);
                                if (lottieAnimationView5.isAnimating()) {
                                    lottieAnimationView5.cancelAnimation();
                                }
                                View view2 = objectRef2.element;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                                lottieAnimationView5.playAnimation();
                            }
                        }
                    });
                    return;
                }
                return;
            }
            this.LJIIIZ = true;
            if (!IMExtKt.LJIIIIZZ(this.LJIIIIZZ)) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 11));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS209S0100000_24(this, 10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0czc
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    CommentItemViewState commentItemViewState5;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.a.LIZLLL;
                    if (c1037960d0Z5 != null && (commentItemViewState5 = c1037960d0Z5.LIZ) != null) {
                        commentItemViewState5.LJJJJI(true);
                    }
                    FoldableViewComponent foldableViewComponent = this.a;
                    Iterator it = ((ArrayList) foldableViewComponent.LJII).iterator();
                    while (it.hasNext()) {
                        View view2 = (View) it.next();
                        view2.setAlpha(0.0f);
                        view2.setVisibility(0);
                    }
                    foldableViewComponent.LJJIJIIJI(0);
                    C1053000dOp.LJI("unfoldCommentByBuryWithAnim start ");
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0d1J
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C1039360d2p c1039360d2p;
                    String eventType;
                    String groupId;
                    CommentItemViewState commentItemViewState5;
                    VideoCommentPageParam videoCommentPageParamLJJIIZI;
                    VideoCommentPageParam videoCommentPageParamLJJIIZI2;
                    CommentItemViewState commentItemViewState6;
                    CommentItemViewState commentItemViewState7;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.a.LIZLLL;
                    if (c1037960d0Z5 != null && (commentItemViewState7 = c1037960d0Z5.LIZ) != null) {
                        Comment comment3 = commentItemViewState7.getComment();
                        if (comment3 != null && comment3.getUserBuried()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        commentItemViewState7.LJJIJIL(z2);
                    }
                    C1037960d0Z c1037960d0Z6 = (C1037960d0Z) this.a.LIZLLL;
                    if (c1037960d0Z6 != null && (commentItemViewState6 = c1037960d0Z6.LIZ) != null) {
                        commentItemViewState6.LJJJJI(false);
                    }
                    this.a.LJJI();
                    DuxTextView duxTextView = this.a.LJIIIIZZ;
                    if (duxTextView != null) {
                        duxTextView.setAlpha(1.0f);
                        duxTextView.setVisibility(8);
                    }
                    String strLJJIII = this.a.LJJIII();
                    FoldableViewComponent foldableViewComponent = this.a;
                    String strLJJIII2 = foldableViewComponent.LJJIII();
                    Iterator it = ((ArrayList) foldableViewComponent.LJII).iterator();
                    String strLIZ2 = null;
                    Boolean bool = null;
                    while (it.hasNext()) {
                        View view2 = (View) it.next();
                        if (bool == null && view2.getAlpha() == 0.0f) {
                            bool = Boolean.TRUE;
                        }
                        view2.setAlpha(1.0f);
                    }
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unfoldCommentByBuryWithAnim ");
                        sb.append(strLJJIII2);
                        C1046610dEW c1046610dEW = new C1046610dEW(StringBuilderCache.release(sb), null);
                        Map<String, String> map = c1046610dEW.LIZ;
                        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(foldableViewComponent);
                        if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ.LJJIIZI()) != null) {
                            eventType = videoCommentPageParamLJJIIZI2.getEventType();
                        } else {
                            eventType = null;
                        }
                        map.put("enter_from", String.valueOf(eventType));
                        Map<String, String> map2 = c1046610dEW.LIZ;
                        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(foldableViewComponent);
                        if (vHSharedDataComponentLIZIZ2 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI()) != null) {
                            groupId = videoCommentPageParamLJJIIZI.getGroupId();
                        } else {
                            groupId = null;
                        }
                        map2.put("aid", String.valueOf(groupId));
                        Map<String, String> map3 = c1046610dEW.LIZ;
                        C1037960d0Z c1037960d0Z7 = (C1037960d0Z) foldableViewComponent.LIZLLL;
                        if (c1037960d0Z7 != null && (commentItemViewState5 = c1037960d0Z7.LIZ) != null) {
                            strLIZ2 = C1043910dAA.LIZ(commentItemViewState5);
                        }
                        map3.put("cid", String.valueOf(strLIZ2));
                        c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
                        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
                        ReportType reportType = ReportType.NORMAL;
                        c1064290dh2.getClass();
                        C1064290dh2.LIZLLL("commentlog_cmt_fold_error", c1046610dEW, reportType);
                    }
                    View viewLJJIIJZLJL = this.a.LJJIIJZLJL();
                    if (viewLJJIIJZLJL != null) {
                        viewLJJIIJZLJL.setAlpha(1.0f);
                    }
                    BuryView2 buryView2LJJIIJ = this.a.LJJIIJ();
                    if (buryView2LJJIIJ != null) {
                        buryView2LJJIIJ.setAlpha(1.0f);
                    }
                    FoldableViewComponent foldableViewComponent2 = this.a;
                    foldableViewComponent2.LJIIIZ = false;
                    C1037960d0Z c1037960d0Z8 = (C1037960d0Z) foldableViewComponent2.LIZLLL;
                    if (c1037960d0Z8 != null && (c1039360d2p = (C1039360d2p) foldableViewComponent2.LJIIIIZZ(C1039360d2p.class)) != null) {
                        c1039360d2p.LJJ(c1037960d0Z8);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unfoldCommentByBuryWithAnim end ");
                    sb2.append(strLJJIII);
                    C1053000dOp.LJI(StringBuilderCache.release(sb2));
                }
            });
            animatorSet.start();
        }
    }

    public final void LJJIIZ(View view) {
        if (view == null) {
            return;
        }
        ((ArrayList) this.LJII).remove(view);
    }

    public final void LJJ(View view) {
        if (view != null && !((ArrayList) this.LJII).contains(view)) {
            ((ArrayList) this.LJII).add(view);
        }
    }

    public final void LJJIJ(float f) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TimeComponent timeComponent = (TimeComponent) LJIIIIZZ(TimeComponent.class);
        if (timeComponent != null && (textView6 = timeComponent.LJII) != null) {
            textView6.setAlpha(f);
        }
        C1038520d1T c1038520d1T = (C1038520d1T) LJIIIIZZ(C1038520d1T.class);
        if (c1038520d1T != null && (textView5 = c1038520d1T.LJII) != null) {
            textView5.setAlpha(f);
        }
        ReplyComponent replyComponent = (ReplyComponent) LJIIIIZZ(ReplyComponent.class);
        if (replyComponent != null && (textView4 = replyComponent.LJI) != null) {
            textView4.setAlpha(f);
        }
        ShareComponent shareComponent = (ShareComponent) LJIIIIZZ(ShareComponent.class);
        if (shareComponent != null && (textView3 = shareComponent.LJI) != null) {
            textView3.setAlpha(f);
        }
        PublishComponent publishComponent = (PublishComponent) LJIIIIZZ(PublishComponent.class);
        if (publishComponent != null && (textView2 = publishComponent.LJI) != null) {
            textView2.setAlpha(f);
        }
        TranslateEntranceComponent translateEntranceComponent = (TranslateEntranceComponent) LJIIIIZZ(TranslateEntranceComponent.class);
        if (translateEntranceComponent != null && (textView = translateEntranceComponent.LJI) != null) {
            textView.setAlpha(f);
        }
    }

    public final void LJJIJIIJI(int i) {
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ = LJIIIIZZ(TimeComponent.class);
        if (abstractC1040350d4QLJIIIIZZ != null) {
            abstractC1040350d4QLJIIIIZZ.LJIJ(new ALambdaS38S0001000_24(i, 2));
        }
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ2 = LJIIIIZZ(C1038520d1T.class);
        if (abstractC1040350d4QLJIIIIZZ2 != null) {
            abstractC1040350d4QLJIIIIZZ2.LJIJ(new ALambdaS38S0001000_24(i, 1));
        }
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ3 = LJIIIIZZ(ReplyComponent.class);
        if (abstractC1040350d4QLJIIIIZZ3 != null) {
            abstractC1040350d4QLJIIIIZZ3.LJIJ(new ALambdaS37S0001000_23(i, 1));
        }
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ4 = LJIIIIZZ(ShareComponent.class);
        if (abstractC1040350d4QLJIIIIZZ4 != null) {
            abstractC1040350d4QLJIIIIZZ4.LJIJ(new ALambdaS37S0001000_23(i, 2));
        }
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ5 = LJIIIIZZ(PublishComponent.class);
        if (abstractC1040350d4QLJIIIIZZ5 != null) {
            abstractC1040350d4QLJIIIIZZ5.LJIJ(new ALambdaS37S0001000_23(i, 0));
        }
        TranslateEntranceComponent translateEntranceComponent = (TranslateEntranceComponent) LJIIIIZZ(TranslateEntranceComponent.class);
        if (translateEntranceComponent != null) {
            translateEntranceComponent.LJJIIJ(i);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState;
        boolean userBuried;
        Intrinsics.checkNotNullParameter(state, "state");
        if (LJJIFFI() && !this.LJIIIZ && (c1037960d0Z = (C1037960d0Z) this.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            Comment comment = commentItemViewState.getComment();
            if (comment != null) {
                userBuried = comment.getUserBuried();
            } else {
                userBuried = false;
            }
            commentItemViewState.LJJIJIL(userBuried);
            LJJI();
            if (commentItemViewState.LJIJJ()) {
                Iterator it = ((ArrayList) this.LJII).iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
                LJJIJIIJI(8);
                DuxTextView duxTextView = this.LJIIIIZZ;
                if (duxTextView != null) {
                    if (C1038390d1G.LJ(this)) {
                        duxTextView.setTextColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f060187));
                        LJJIIZI(duxTextView, R.drawable.__res_0x7f080822);
                    } else if (C1038390d1G.LIZLLL(this)) {
                        duxTextView.setTextColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f060098));
                        LJJIIZI(duxTextView, R.drawable.__res_0x7f080823);
                    } else {
                        duxTextView.setTextColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f060192));
                        LJJIIZI(duxTextView, R.drawable.__res_0x7f080824);
                    }
                    duxTextView.setTextSize(2, 13.0f);
                    duxTextView.setVisibility(0);
                    return;
                }
                return;
            }
            DuxTextView duxTextView2 = this.LJIIIIZZ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_j_res_0x7f0a202d);
    }

    public static void LJJIIZI(DuxTextView duxTextView, final int i) {
        Object objCreateFailure;
        final float specialFontScale = LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT);
        Function1<C1038440d1L, Unit> function1 = new Function1<C1038440d1L, Unit>() { // from class: com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent$setupFoldTipsIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1038440d1L c1038440d1L) {
                C1038440d1L setScalableCompoundDrawables = c1038440d1L;
                Intrinsics.checkNotNullParameter(setScalableCompoundDrawables, "$this$setScalableCompoundDrawables");
                setScalableCompoundDrawables.LIZ = i;
                setScalableCompoundDrawables.LJ = Float.valueOf(specialFontScale);
                return Unit.INSTANCE;
            }
        };
        C1038440d1L c1038440d1L = new C1038440d1L(0);
        try {
            function1.invoke(c1038440d1L);
            Result.m1866constructorimpl(c1038440d1L);
            objCreateFailure = c1038440d1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.h.com83", "sesca6com32dra7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CompoundDrawablesHelperKt.setCompoundDrawables error: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
            return;
        }
        if (c1038440d1L.LJ == null && c1038440d1L.LJFF == null && c1038440d1L.LJI == null && c1038440d1L.LJII == null) {
            duxTextView.setCompoundDrawablesWithIntrinsicBounds(c1038440d1L.LIZ, c1038440d1L.LIZIZ, c1038440d1L.LIZJ, c1038440d1L.LIZLLL);
            return;
        }
        try {
            duxTextView.setCompoundDrawables(C05TR.LIZ(duxTextView.getContext(), Integer.valueOf(c1038440d1L.LIZ), c1038440d1L.LJ), C05TR.LIZ(duxTextView.getContext(), Integer.valueOf(c1038440d1L.LIZIZ), c1038440d1L.LJFF), C05TR.LIZ(duxTextView.getContext(), Integer.valueOf(c1038440d1L.LIZJ), c1038440d1L.LJI), C05TR.LIZ(duxTextView.getContext(), Integer.valueOf(c1038440d1L.LIZLLL), c1038440d1L.LJII));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.h.com83", "sesca6com32dra7", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CompoundDrawablesHelperKt.setCompoundDrawables error: ");
            sb2.append(e.getMessage());
            C1053000dOp.LJFF(StringBuilderCache.release(sb2));
            duxTextView.setCompoundDrawablesWithIntrinsicBounds(c1038440d1L.LIZ, c1038440d1L.LIZIZ, c1038440d1L.LIZJ, c1038440d1L.LIZLLL);
        }
    }
}
