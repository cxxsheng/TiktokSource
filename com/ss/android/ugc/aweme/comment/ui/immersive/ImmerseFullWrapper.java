package com.ss.android.ugc.aweme.comment.ui.immersive;

import X.AnonymousClass1463;
import X.C0O3W;
import X.C1032050cr2;
import X.C1037970d0a;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1057280dVj;
import X.C1057300dVl;
import X.C1058120dX5;
import X.C1058870dYI;
import X.C1059150dYk;
import X.C1059240dYt;
import X.C1059960da3;
import X.C1068910doU;
import X.C14HE;
import X.C21588519Ua;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C2396821IlR;
import X.InterfaceC1049030dIQ;
import X.InterfaceC1049710dJW;
import X.InterfaceC1057350dVq;
import X.InterfaceC1058110dX4;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC2209508eQ;
import Y.AUListenerS209S0100000_24;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.experiment.CommentFullPageFoldOpt;
import com.ss.android.ugc.aweme.comment.experiment.CommentFullScreenHeightFixSettings;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.widget.AnimationViewWrapper;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ImmerseFullWrapper {
    public final CommentListPageFragment LIZ;
    public int LIZIZ;
    public Integer LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public ObjectAnimator LJIIIIZZ;
    public boolean LJIIIZ;
    public OnShowHeightChangeListener LJIIJ;
    public InterfaceC2209508eQ LJIIJJI;
    public InterfaceC1058130dX6 LJIIL;
    public InterfaceC1058140dX7 LJIILIIL;
    public final Lazy LJIILJJIL;
    public final C21588719Uc LJIILL;
    public ViewPager LJIILLIIL;
    public ViewGroup LJIIZILJ;

    public final boolean LIZIZ() {
        if (!this.LJI || !C1068910doU.LIZIZ.LJFF(this.LIZ.getContext())) {
            if (((this.LIZ.getContext() instanceof IMainActivity) || (this.LIZ.getContext() instanceof AnonymousClass1463)) && !C1037970d0a.LIZ(this.LIZ.f) && !XrtcProxyServiceImpl.LJJIJ().LJIIJJI() && !TextUtils.equals(this.LIZ.f.getEnterFrom(), "comment_board")) {
                Integer withStingType = this.LIZ.f.getWithStingType();
                if (withStingType != null && withStingType.intValue() == 111) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJIIIZ(ImmerseFullWrapper immerseFullWrapper) {
        int i;
        if (immerseFullWrapper.LJ) {
            i = 0;
        } else {
            i = 8;
        }
        InterfaceC1058110dX4 interfaceC1058110dX4 = (InterfaceC1058110dX4) C1056400dUJ.LIZ(InterfaceC1058110dX4.class, immerseFullWrapper.LIZ);
        if (interfaceC1058110dX4 != null) {
            interfaceC1058110dX4.CR0(i);
        }
    }

    public final void LIZ(String str) {
        C1041840d6p.LIZ(new C1041850d6q(str, C0O3W.LIZIZ(this.LIZ), this.LIZ.g, null, false, 120), null);
    }

    public final int LJFF(Context context) {
        Aweme awemeLIZIZ;
        Ref.IntRef intRef = new Ref.IntRef();
        FragmentActivity activity = this.LIZ.getActivity();
        CommentRoot<?> commentRoot = this.LIZ.g;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        GlobalApiKt.LIZ(activity, awemeLIZIZ, this.LIZ.f, new ALambdaS1010S0100000_24(intRef, 8));
        if (intRef.element == 0) {
            intRef.element = C1058120dX5.LIZ(context);
        }
        return intRef.element;
    }

    public ImmerseFullWrapper(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LJI = C1059240dYt.LIZ();
        this.LJIIIZ = true;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(208));
        C21588519Ua c21588519Ua = new C21588519Ua(0.0f, 0.0f, PanelType.COMMENT);
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIIZ = true;
        c21588719Uc.LJIIJ = 250L;
        c21588719Uc.LJIIJJI = 250L;
        c21588519Ua.LIZIZ(C1059150dYk.LIZ(true));
        c21588519Ua.LIZ(C1059150dYk.LIZ(true));
        this.LJIILL = c21588519Ua.LIZ;
        C1056400dUJ.LIZLLL(InterfaceC1049710dJW.class, new InterfaceC1049710dJW() { // from class: X.0dWw
            @Override // X.InterfaceC1049710dJW
            public final boolean isFullScreen() {
                return this.a.LJFF;
            }

            @Override // X.InterfaceC1049710dJW
            public final void vX() {
                this.a.getClass();
            }
        }, this.LIZ);
        C1059960da3.LIZ(fragment, C1058870dYI.class, new ALambdaS908S0100000_24(this, 257));
        C1059960da3.LIZIZ(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 258));
    }

    public final void LIZJ(boolean z) {
        boolean z2;
        CommentListPageFragment commentListPageFragment;
        VideoCommentPageParam videoCommentPageParam;
        if (((Boolean) CommentFullPageFoldOpt.LIZ.getValue()).booleanValue() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && ((!LIZIZ() || ((commentListPageFragment = this.LIZ) != null && (videoCommentPageParam = commentListPageFragment.f) != null && Intrinsics.areEqual(videoCommentPageParam.isFullScreenBtnShow(), Boolean.TRUE))) && !z2)) {
            this.LJ = true;
        } else {
            this.LJ = false;
        }
        LJIIIZ(this);
    }

    public final void LIZLLL(Context context) {
        Activity currentActivity;
        int height;
        Integer numValueOf;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        int iKu = 0;
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        this.LIZLLL = height;
        int screenHeight = UIUtils.getScreenHeight(context);
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        if (C1058120dX5.LIZIZ()) {
            numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(this.LIZLLL, screenHeight) - statusBarHeight);
        } else {
            C1057300dVl c1057300dVl = InterfaceC1057350dVq.X1;
            CommentListPageFragment commentListPageFragment = this.LIZ;
            c1057300dVl.getClass();
            InterfaceC1057350dVq interfaceC1057350dVqLIZ = C1057300dVl.LIZ(commentListPageFragment);
            if (interfaceC1057350dVqLIZ != null) {
                CommentListPageFragment commentListPageFragment2 = this.LIZ;
                iKu = interfaceC1057350dVqLIZ.ku(new C1032050cr2(commentListPageFragment2.f, commentListPageFragment2.g));
            }
            numValueOf = Integer.valueOf((RangesKt___RangesKt.coerceAtLeast(this.LIZLLL, screenHeight) - statusBarHeight) - iKu);
        }
        this.LIZJ = numValueOf;
    }

    public final int LJI(Context context) {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.LIZJ != null && C1058120dX5.LIZIZ()) {
            Integer numValueOf = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            }
            int i = this.LIZLLL;
            if (numValueOf == null || numValueOf.intValue() != i) {
                LIZLLL(context);
            }
        } else {
            LIZLLL(context);
        }
        Integer num = this.LIZJ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJII(int i) {
        int iKu;
        if (GeneralVideoScalingSettings.LIZ()) {
            InterfaceC1058130dX6 interfaceC1058130dX6 = this.LJIIL;
            if (interfaceC1058130dX6 != null) {
                C21588719Uc c21588719Uc = this.LJIILL;
                c21588719Uc.LIZ = i;
                c21588719Uc.LIZIZ = LJI(this.LIZ.getContext());
                this.LJIILL.LJIIIIZZ = LJFF(this.LIZ.getContext());
                interfaceC1058130dX6.LIZ(C21588619Ub.LIZ(this.LJIILL));
                return;
            }
            return;
        }
        float fLJI = LJI(this.LIZ.getContext());
        float f = i;
        if (this.LJI && C2396821IlR.LIZIZ.LJJ()) {
            C1057300dVl c1057300dVl = InterfaceC1057350dVq.X1;
            CommentListPageFragment commentListPageFragment = this.LIZ;
            c1057300dVl.getClass();
            InterfaceC1057350dVq interfaceC1057350dVqLIZ = C1057300dVl.LIZ(commentListPageFragment);
            if (interfaceC1057350dVqLIZ != null) {
                CommentListPageFragment commentListPageFragment2 = this.LIZ;
                iKu = interfaceC1057350dVqLIZ.ku(new C1032050cr2(commentListPageFragment2.f, commentListPageFragment2.g));
            } else {
                iKu = 0;
            }
            float f2 = iKu;
            fLJI += f2;
            if (f == LJI(this.LIZ.getContext())) {
                f += f2;
            }
        }
        OnShowHeightChangeListener onShowHeightChangeListener = this.LJIIJ;
        if (onShowHeightChangeListener == null) {
            return;
        }
        onShowHeightChangeListener.ps(f, fLJI, LJFF(this.LIZ.getContext()));
    }

    public static void LJIIJ(final ImmerseFullWrapper immerseFullWrapper) {
        FragmentActivity fragmentActivity;
        final int iLJFF;
        int iKu;
        final View view;
        Aweme awemeLIZIZ = null;
        FragmentActivity fragmentActivity2 = null;
        if (immerseFullWrapper.LJFF) {
            Context context = immerseFullWrapper.LIZ.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) context;
            }
            if (C2396821IlR.LIZIZ.LJIIIZ()) {
                C1068910doU.LIZIZ.LJIIJJI(fragmentActivity2, true);
            }
            iLJFF = immerseFullWrapper.LJI(immerseFullWrapper.LIZ.getContext());
        } else {
            Context context2 = immerseFullWrapper.LIZ.getContext();
            if (context2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context2;
            } else {
                fragmentActivity = null;
            }
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (c2396821IlR.LJIIIZ()) {
                C1068910doU.LIZIZ.LJIIJJI(fragmentActivity, false);
            }
            if (immerseFullWrapper.LJI && c2396821IlR.LJJ()) {
                C1057300dVl c1057300dVl = InterfaceC1057350dVq.X1;
                CommentListPageFragment commentListPageFragment = immerseFullWrapper.LIZ;
                c1057300dVl.getClass();
                InterfaceC1057350dVq interfaceC1057350dVqLIZ = C1057300dVl.LIZ(commentListPageFragment);
                if (interfaceC1057350dVqLIZ != null) {
                    CommentListPageFragment commentListPageFragment2 = immerseFullWrapper.LIZ;
                    iKu = interfaceC1057350dVqLIZ.ku(new C1032050cr2(commentListPageFragment2.f, commentListPageFragment2.g));
                } else {
                    iKu = 0;
                }
                Ref.IntRef intRef = new Ref.IntRef();
                FragmentActivity activity = immerseFullWrapper.LIZ.getActivity();
                CommentRoot<?> commentRoot = immerseFullWrapper.LIZ.g;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                GlobalApiKt.LIZ(activity, awemeLIZIZ, immerseFullWrapper.LIZ.f, new ALambdaS1010S0100000_24(intRef, 9));
                iLJFF = (immerseFullWrapper.LJFF(immerseFullWrapper.LIZ.getContext()) - iKu) - intRef.element;
            } else {
                iLJFF = immerseFullWrapper.LJFF(immerseFullWrapper.LIZ.getContext());
            }
        }
        C1053000dOp.LJI("startHeightAnim isFullScreen " + immerseFullWrapper.LJFF + " mLastHeight " + immerseFullWrapper.LIZIZ + " finalHeight " + iLJFF);
        if (C1058120dX5.LIZIZ()) {
            view = immerseFullWrapper.LJIIZILJ;
        } else {
            view = immerseFullWrapper.LJIILLIIL;
        }
        if (view != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(new AnimationViewWrapper(view), PropertyValuesHolder.ofInt("height", view.getHeight(), iLJFF));
            immerseFullWrapper.LJIIIIZZ = objectAnimatorOfPropertyValuesHolder;
            if (objectAnimatorOfPropertyValuesHolder != null) {
                objectAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS209S0100000_24(immerseFullWrapper, 16));
            }
            ObjectAnimator objectAnimator = immerseFullWrapper.LJIIIIZZ;
            if (objectAnimator != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator, new AnimatorListenerAdapter() { // from class: X.0dX1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationCancel ");
                        sb.append(this.a.LJII);
                        sb.append(" isFullScreen ");
                        sb.append(this.a.LJFF);
                        sb.append(" mLastHeight ");
                        sb.append(this.a.LIZIZ);
                        sb.append(" currentHeight ");
                        sb.append(view.getHeight());
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        CommentNestedLayout commentNestedLayout = this.a.LIZ.e;
                        if (commentNestedLayout != null) {
                            commentNestedLayout.setFullPanelAnimating(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationStart ");
                        sb.append(this.a.LJII);
                        sb.append(" isFullScreen ");
                        sb.append(this.a.LJFF);
                        sb.append(" mLastHeight ");
                        sb.append(this.a.LIZIZ);
                        sb.append(" currentHeight ");
                        sb.append(view.getHeight());
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        ImmerseFullWrapper immerseFullWrapper2 = this.a;
                        immerseFullWrapper2.LJII = true;
                        CommentNestedLayout commentNestedLayout = immerseFullWrapper2.LIZ.e;
                        if (commentNestedLayout != null) {
                            commentNestedLayout.setFullPanelAnimating(true);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationEnd ");
                        sb.append(this.a.LJII);
                        sb.append(" isFullScreen ");
                        sb.append(this.a.LJFF);
                        sb.append(" mLastHeight ");
                        sb.append(this.a.LIZIZ);
                        sb.append(" currentHeight ");
                        sb.append(view.getHeight());
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        CommentNestedLayout commentNestedLayout = this.a.LIZ.e;
                        if (commentNestedLayout != null) {
                            commentNestedLayout.setFullPanelAnimating(false);
                        }
                        if (((Boolean) CommentFullScreenHeightFixSettings.LIZ.getValue()).booleanValue() && !this.a.LJIIIZ) {
                            int height = view.getHeight();
                            int i = iLJFF;
                            if (height < i - 10) {
                                this.a.LJII(i);
                            }
                        }
                        ImmerseFullWrapper immerseFullWrapper2 = this.a;
                        if (immerseFullWrapper2.LJFF) {
                            InterfaceC1058110dX4 interfaceC1058110dX4 = (InterfaceC1058110dX4) C1056400dUJ.LIZ(InterfaceC1058110dX4.class, immerseFullWrapper2.LIZ);
                            if (interfaceC1058110dX4 != null) {
                                interfaceC1058110dX4.F31(C1044620dBJ.LJJJJZ(com.ss.android.ugc.aweme.R.string.__res_0x7f110963), C1044620dBJ.LJJJJZ(com.ss.android.ugc.aweme.R.string.__res_0x7f110964));
                                return;
                            }
                            return;
                        }
                        InterfaceC1058110dX4 interfaceC1058110dX42 = (InterfaceC1058110dX4) C1056400dUJ.LIZ(InterfaceC1058110dX4.class, immerseFullWrapper2.LIZ);
                        if (interfaceC1058110dX42 == null) {
                            return;
                        }
                        interfaceC1058110dX42.F31(C1044620dBJ.LJJJJZ(com.ss.android.ugc.aweme.R.string.__res_0x7f110965), C1044620dBJ.LJJJJZ(com.ss.android.ugc.aweme.R.string.__res_0x7f110962));
                    }
                });
            }
            ObjectAnimator objectAnimator2 = immerseFullWrapper.LJIIIIZZ;
            if (objectAnimator2 != null) {
                objectAnimator2.setInterpolator(new DecelerateInterpolator());
            }
            ObjectAnimator objectAnimator3 = immerseFullWrapper.LJIIIIZZ;
            if (objectAnimator3 != null) {
                objectAnimator3.setDuration(250L);
            }
            ObjectAnimator objectAnimator4 = immerseFullWrapper.LJIIIIZZ;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        this.LJFF = z;
        InterfaceC1049030dIQ interfaceC1049030dIQ = (InterfaceC1049030dIQ) C1056400dUJ.LIZ(InterfaceC1049030dIQ.class, this.LIZ);
        if (interfaceC1049030dIQ != null) {
            interfaceC1049030dIQ.LV(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper r18, java.lang.Boolean r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper.LJ(com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper, java.lang.Boolean, java.lang.String, int):void");
    }
}
