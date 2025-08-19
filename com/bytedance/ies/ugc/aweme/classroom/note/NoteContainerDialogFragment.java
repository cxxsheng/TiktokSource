package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C2327308xQ;
import X.C398400Fcx;
import X.C842160Wu3;
import X.C842180Wu5;
import X.C842950WvK;
import X.C843610WwO;
import X.C843690WwW;
import X.C843990Wx0;
import X.C844090WxA;
import X.C844740WyD;
import X.C844980Wyb;
import X.C845580WzZ;
import X.C845590Wza;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import X.InterfaceC844030Wx4;
import X.InterfaceC844070Wx8;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.VideoHeightType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.rounded.RoundChildFrameLayout;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class NoteContainerDialogFragment extends ClassroomBaseDialogFragment implements InterfaceC844070Wx8, InterfaceC2362161HRz {
    public static final C843990Wx0 Companion = new Object() { // from class: X.0Wx0
    };
    public final Lazy contentHeightInHalfScreen$delegate;
    public RoundChildFrameLayout contentView;
    public boolean enterAnimEnd;
    public View fragmentContainerView;
    public boolean isExit;
    public View maskView;
    public final Lazy noteOperationViewModel$delegate;
    public Function0<Unit> onEnterAnimEndCallBack;
    public final Lazy playerRenderViewModel$delegate;
    public final Lazy preloadViewModel$delegate;
    public final Lazy startNotePage$delegate;
    public final Lazy videoOrientation$delegate;
    public C843610WwO videoSourceManager;

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0688;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/note/NoteContainerDialogFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NoteContainerDialogFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public List<QIPresenter> subPresenters() {
        return null;
    }

    public final boolean isExit() {
        return this.isExit;
    }

    private final NoteOperationViewModel getNoteOperationViewModel() {
        return (NoteOperationViewModel) this.noteOperationViewModel$delegate.getValue();
    }

    private final C2327308xQ getPlayerRenderViewModel() {
        return (C2327308xQ) this.playerRenderViewModel$delegate.getValue();
    }

    private final ClassroomPreloadViewModel getPreloadViewModel() {
        return (ClassroomPreloadViewModel) this.preloadViewModel$delegate.getValue();
    }

    private final OpenNotePage getStartNotePage() {
        return (OpenNotePage) this.startNotePage$delegate.getValue();
    }

    private final boolean hasNextLesson() {
        C843610WwO c843610WwO = this.videoSourceManager;
        if (c843610WwO != null && c843610WwO.LIZIZ(SwitchLessonType.INITIATIVE_CLICK_NEXT) != null) {
            return true;
        }
        return false;
    }

    private final boolean isAudioLesson() {
        if (getRootViewModel().Yk1() == ClassroomMonitor$Value$CourseType.AUDIO) {
            return true;
        }
        return false;
    }

    public final void dismissWithoutAnimation() {
        this.isExit = true;
        hideSoftKeyboard();
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public boolean getCanceledOnTouchOutside() {
        return !C844980Wyb.LIZ(getVideoOrientation());
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public boolean getCancellable() {
        return !C844980Wyb.LIZ(getVideoOrientation());
    }

    public final int getContentHeightInHalfScreen() {
        return ((Number) this.contentHeightInHalfScreen$delegate.getValue()).intValue();
    }

    public final OrientationType getVideoOrientation() {
        return (OrientationType) this.videoOrientation$delegate.getValue();
    }

    private final void hideSoftKeyboard() {
        View view = getView();
        if (view != null && view.hasFocus()) {
            C398400Fcx.LIZ(getView());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.isExit = true;
        hideSoftKeyboard();
        contentExitWithAnimation(new ALambdaS851S0100000_20(this, 163));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        this.isExit = true;
        hideSoftKeyboard();
        contentExitWithAnimation(new ALambdaS851S0100000_20(this, 164));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    @Override // X.InterfaceC844070Wx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC844030Wx4 getVideoController() {
        /*
            r3 = this;
            androidx.fragment.app.Fragment r2 = r3.getParentFragment()
            r1 = 0
            if (r2 == 0) goto L1e
            boolean r0 = r2 instanceof com.bytedance.ies.ugc.aweme.classroom.course.video.VideoCourseFragment
            if (r0 == 0) goto L1e
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L1e
        L11:
            boolean r0 = r2 instanceof X.InterfaceC844070Wx8
            if (r0 == 0) goto L1d
            X.0Wx8 r2 = (X.InterfaceC844070Wx8) r2
            if (r2 == 0) goto L1d
            X.0Wx4 r1 = r2.getVideoController()
        L1d:
            return r1
        L1e:
            r2 = r1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment.getVideoController():X.0Wx4");
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public void handleBackPressed() {
        getNoteOperationViewModel().ml1(getVideoOrientation());
        getBackPressedCallback().setEnabled(true);
    }

    private final int dialogHeightPortraitMode() {
        if (PadUtils.LIZJ()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 487, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 487, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final int dialogWidthLandscape() {
        if (PadUtils.LIZJ()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 374, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 371, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int calculateHeightInHalfScreen() {
        Lazy lazy = VideoSizeUtil.LIZ;
        Integer numValueOf = Integer.valueOf((C845590Wza.LIZ(getContext()) - C845590Wza.LIZJ()) - ((int) VideoSizeUtil.LIZIZ(getContext())));
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        return DuxUnitExtensionKt.dp2px(480);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int dialogGravity() {
        int i = C843690WwW.LIZ[getVideoOrientation().ordinal()];
        if (i == 1) {
            return 80;
        }
        if (i != 2) {
            if (i == 3) {
                return 80;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 8388613;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int dialogTheme() {
        int i = C843690WwW.LIZ[getVideoOrientation().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.style.__res_0x7f1206a2;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.style.__res_0x7f1206a4;
        }
        return R.style.__res_0x7f1206a8;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.videoSourceManager = null;
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842180Wu5.LIZ(this);
        if (interfaceC843780WwfLIZ != null) {
            interfaceC843780WwfLIZ.setSensorEnabled(true);
        }
        InterfaceC844030Wx4 videoController = getVideoController();
        if (videoController != null) {
            videoController.LIZJ(this);
        }
        InterfaceC844030Wx4 videoController2 = getVideoController();
        if (videoController2 != null) {
            videoController2.setLoop(false);
        }
        super.onDestroyView();
    }

    public NoteContainerDialogFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2327308xQ.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.playerRenderViewModel$delegate = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.noteOperationViewModel$delegate = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.preloadViewModel$delegate = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomPreloadViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.startNotePage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 166));
        this.videoOrientation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 167));
        this.contentHeightInHalfScreen$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 162));
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public Pair<Integer, Integer> dialogLayoutParams() {
        int i = C843690WwW.LIZ[getVideoOrientation().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return TuplesKt.to(-1, Integer.valueOf(dialogHeightPortraitMode()));
                }
                throw new NoWhenBranchMatchedException();
            }
            return TuplesKt.to(Integer.valueOf(dialogWidthLandscape()), -1);
        }
        return TuplesKt.to(Integer.valueOf(availableLayoutWidth(getContext())), Integer.valueOf(getContentHeightInHalfScreen()));
    }

    public final void doOnEnterAnimationEnd(Function0<Unit> onAnimEnd) {
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (this.enterAnimEnd) {
            onAnimEnd.invoke();
        } else {
            this.onEnterAnimEndCallBack = onAnimEnd;
        }
    }

    private final int availableLayoutWidth(Context context) {
        if (isAudioLesson()) {
            return -1;
        }
        int iLIZIZ = C845590Wza.LIZIZ(context);
        if (PadUtils.LIZJ()) {
            return MathKt__MathJVMKt.roundToInt(iLIZIZ * 0.6f);
        }
        return iLIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public void windowAttributes(Window window) {
        Window window2;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(window, "<this>");
        int i = C843690WwW.LIZ[getVideoOrientation().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                window2 = dialog.getWindow();
            } else {
                window2 = null;
            }
            if (getVideoOrientation() == OrientationType.PORTRAIT_FULL_SCREEN) {
                z = true;
            } else {
                z = false;
            }
            if (!z && window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                if (window2.getAttributes() != null && (window2.getAttributes().flags & 1024) == 1024) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 1024);
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != 5638) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5638);
                    return;
                }
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
    }

    private final void contentEnterWithAnimation(final Function0<Unit> function0) {
        if (getVideoOrientation().getInFullScreen()) {
            RoundChildFrameLayout roundChildFrameLayout = this.contentView;
            if (roundChildFrameLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(roundChildFrameLayout);
            }
            View view = this.maskView;
            if (view != null) {
                view.setAlpha(1.0f);
                return;
            }
            return;
        }
        float fIntValue = dialogLayoutParams().getSecond().intValue();
        View view2 = this.maskView;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        RoundChildFrameLayout roundChildFrameLayout2 = this.contentView;
        if (roundChildFrameLayout2 != null) {
            roundChildFrameLayout2.setTranslationY(fIntValue);
        }
        RoundChildFrameLayout roundChildFrameLayout3 = this.contentView;
        if (roundChildFrameLayout3 != null) {
            ViewExtensionsKt.LJIIIIZZ(roundChildFrameLayout3);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, (Property<RoundChildFrameLayout, Float>) View.TRANSLATION_Y, fIntValue, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.maskView, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0L62
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                RoundChildFrameLayout roundChildFrameLayout4 = this.a.contentView;
                if (roundChildFrameLayout4 != null) {
                    roundChildFrameLayout4.setTranslationY(0.0f);
                }
                View view3 = this.a.maskView;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet.start();
    }

    private final void contentExitWithAnimation(final Function0<Unit> function0) {
        View view;
        if (!C844980Wyb.LIZ(getVideoOrientation())) {
            function0.invoke();
            return;
        }
        if (getView() != null && (view = this.maskView) != null && this.contentView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.contentView, (Property<RoundChildFrameLayout, Float>) View.TRANSLATION_Y, 0.0f, dialogLayoutParams().getSecond().intValue());
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0L0n
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    View view2 = this.a.getView();
                    if (view2 != null) {
                        final Function0<Unit> function02 = function0;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0JaF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                function02.invoke();
                            }
                        });
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = this.a.getView();
                    if (view2 != null) {
                        final Function0<Unit> function02 = function0;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0JaG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                function02.invoke();
                            }
                        });
                    }
                }
            });
            animatorSet.start();
            return;
        }
        function0.invoke();
    }

    private final void styleAdapt(ConstraintLayout constraintLayout) {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC842820Wv7 videoStateInquirer2;
        Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
        Context context = constraintLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(context);
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            Context context2 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            InterfaceC843780Wwf interfaceC843780WwfLIZ2 = C842160Wu3.LIZ(context2);
            if (interfaceC843780WwfLIZ2 != null && (videoStateInquirer2 = interfaceC843780WwfLIZ2.getVideoStateInquirer()) != null && videoStateInquirer2.isFullScreen() && C845590Wza.LJFF(getContext())) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.mask_view, 7);
                constraintSet.clear(R.id.d0e, 6);
                constraintSet.connect(R.id.mask_view, 7, R.id.d0e, 6);
                constraintSet.connect(R.id.d0e, 6, R.id.mask_view, 7);
                constraintSet.applyTo(constraintLayout);
                View view = this.maskView;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                View view2 = this.maskView;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.__res_0x7f080ff3);
                }
                RoundChildFrameLayout roundChildFrameLayout = this.contentView;
                if (roundChildFrameLayout != null) {
                    roundChildFrameLayout.setLeftTopRadius(0);
                }
                RoundChildFrameLayout roundChildFrameLayout2 = this.contentView;
                if (roundChildFrameLayout2 != null) {
                    roundChildFrameLayout2.setRightTopRadius(0);
                }
                View view3 = this.fragmentContainerView;
                if (view3 != null) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    view3.setBackgroundColor(C842950WvK.LIZJ(contextRequireContext, R.color.white));
                }
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC844030Wx4 videoController;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.videoSourceManager = new C843610WwO(getPageViewModel(), getPreloadViewModel(), getRootViewModel().Yk1());
        this.maskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mask_view);
        this.contentView = (RoundChildFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e);
        this.fragmentContainerView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp);
        if ((view instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view) != null) {
            styleAdapt(constraintLayout);
        }
        OpenNotePage startNotePage = getStartNotePage();
        if (startNotePage != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            C844090WxA.LIZ(childFragmentManager, startNotePage);
            contentEnterWithAnimation(new ALambdaS851S0100000_20(this, 165));
            if (!getVideoOrientation().getInFullScreen()) {
                ClassroomLessonOperationViewModel.gl1(getOperationViewModel(), VideoHeightType.MIN_HEIGHT);
            }
            if (hasNextLesson() && (videoController = getVideoController()) != null) {
                videoController.setLoop(true);
            }
        } else {
            dismissWithoutAnimation();
        }
        InterfaceC844030Wx4 videoController2 = getVideoController();
        if (videoController2 != null) {
            videoController2.LIZLLL(this);
        }
        boolean zIsFullScreen = false;
        if (PadUtils.LIZJ()) {
            InterfaceC843780Wwf interfaceC843780WwfLIZ = C842180Wu5.LIZ(this);
            if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null) {
                zIsFullScreen = videoStateInquirer.isFullScreen();
            }
            InterfaceC843780Wwf interfaceC843780WwfLIZ2 = C842180Wu5.LIZ(this);
            if (interfaceC843780WwfLIZ2 != null) {
                interfaceC843780WwfLIZ2.setSensorEnabled(zIsFullScreen);
                return;
            }
            return;
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZ3 = C842180Wu5.LIZ(this);
        if (interfaceC843780WwfLIZ3 == null) {
            return;
        }
        interfaceC843780WwfLIZ3.setSensorEnabled(false);
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
        boolean zIsFullScreen;
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842180Wu5.LIZ(this);
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null) {
            zIsFullScreen = videoStateInquirer.isFullScreen();
        } else {
            zIsFullScreen = false;
        }
        if (PadUtils.LIZJ() && zIsFullScreen && z) {
            getNoteOperationViewModel().gl1(getVideoOrientation());
        }
    }

    @Override // X.InterfaceC2362161HRz
    public void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (z && z3) {
            handleBackPressed();
            return true;
        }
        return false;
    }
}
