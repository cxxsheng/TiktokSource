package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.C0X0O;
import X.C2327308xQ;
import X.C829390WYs;
import X.C842180Wu5;
import X.C843590WwM;
import X.C844060Wx7;
import X.C844080Wx9;
import X.C845580WzZ;
import X.C845590Wza;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListPageFragment;
import com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonBaseUIModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonListHeaderUIModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonListSwitchCategoryUIModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ClassroomLessonListPageFragment extends ClassroomBaseDialogFragment {
    public static final C844060Wx7 Companion = new Object() { // from class: X.0Wx7
    };
    public final int layoutId = R.layout.__res_0x7f0d0687;
    public final Lazy playerRenderViewModel$delegate = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C2327308xQ.class), new ALambdaS851S0100000_20((Fragment) this, 199), AFLambdaS318S0000000_20.get$arr$(81));

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/lesson/ClassroomLessonListPageFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ClassroomLessonListPageFragment";
    }

    public final void dismissWithoutAnimation() {
        super.dismiss();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int getLayoutId() {
        return this.layoutId;
    }

    public final void superDismissInternal() {
        super.dismiss();
    }

    private final int getCourseType() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return 2;
        }
        return arguments.getInt("course_type", 2);
    }

    private final C2327308xQ getPlayerRenderViewModel() {
        return (C2327308xQ) this.playerRenderViewModel$delegate.getValue();
    }

    private final boolean isAudioLesson() {
        if (getCourseType() == 4) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public boolean getCanceledOnTouchOutside() {
        return C842180Wu5.LIZLLL(getActivity());
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public boolean getCancellable() {
        return C842180Wu5.LIZLLL(getActivity());
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public void handleBackPressed() {
        super.handleBackPressed();
        getOperationViewModel().jl1(getOrientationType(), true);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int dialogGravity() {
        if (C842180Wu5.LJIIIIZZ(getActivity(), null)) {
            return 8388613;
        }
        return 80;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public List<SwitchLessonListFragmentPresenter> subPresenters() {
        return CollectionsKt__CollectionsJVMKt.listOf(new SwitchLessonListFragmentPresenter(this, R.id.oqf, LessonListSourceType.MIXED, getOrientationType(), false));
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

    private final OrientationType getOrientationType() {
        int i;
        C843590WwM c843590WwM = OrientationType.Companion;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("orientation_type", 1);
        } else {
            i = 1;
        }
        c843590WwM.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return OrientationType.HALF_SCREEN;
                }
                return OrientationType.LANDSCAPE_FULL_SCREEN;
            }
            return OrientationType.PORTRAIT_FULL_SCREEN;
        }
        return OrientationType.HALF_SCREEN;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public int dialogTheme() {
        if (C842180Wu5.LJFF(getActivity())) {
            return R.style.__res_0x7f1206a8;
        }
        if (C842180Wu5.LJIIIIZZ(getActivity(), null)) {
            return R.style.__res_0x7f1206a4;
        }
        return R.style.__res_0x7f1206a2;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public List<LessonBaseUIModule> subModules() {
        int i;
        LessonBaseUIModule[] lessonBaseUIModuleArr = new LessonBaseUIModule[2];
        lessonBaseUIModuleArr[0] = new LessonListHeaderUIModule(getOrientationType());
        if (getOrientationType() == OrientationType.HALF_SCREEN) {
            i = R.layout.__res_0x7f0d0697;
        } else {
            i = R.layout.__res_0x7f0d0693;
        }
        lessonBaseUIModuleArr[1] = new LessonListSwitchCategoryUIModule(i, getOrientationType());
        return CollectionsKt__CollectionsKt.listOf((Object[]) lessonBaseUIModuleArr);
    }

    private final int calculateHeightInHalfScreen() {
        Lazy lazy = VideoSizeUtil.LIZ;
        Integer numValueOf = Integer.valueOf((C845590Wza.LIZ(getContext()) - C845590Wza.LIZJ()) - ((int) VideoSizeUtil.LIZIZ(getContext())));
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        Integer num = 480;
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final void fixSystemUiStatusForFullScreen() {
        Window window;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (C842180Wu5.LIZLLL(getActivity()) && !isAudioLesson()) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            if (getOrientationType() == OrientationType.PORTRAIT_FULL_SCREEN) {
                z = true;
            } else {
                z = false;
            }
            if (!z && window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                if (window.getAttributes() != null && (window.getAttributes().flags & 1024) == 1024) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != 5638) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5638);
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public Pair<Integer, Integer> dialogLayoutParams() {
        if (C842180Wu5.LJIIIIZZ(getActivity(), null)) {
            return TuplesKt.to(Integer.valueOf(dialogWidthLandscape()), -1);
        }
        if (C842180Wu5.LJIIJJI(getActivity(), null)) {
            return TuplesKt.to(-1, Integer.valueOf(dialogHeightPortraitMode()));
        }
        return TuplesKt.to(Integer.valueOf(availableLayoutWidth(getContext())), Integer.valueOf(calculateHeightInHalfScreen()));
    }

    private final void contentEnterWithAnimation() {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final ConstraintLayout constraintLayout;
        View view = getView();
        if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khb)) == null || (constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqo)) == null) {
            return;
        }
        if (isAudioLesson()) {
            ViewExtensionsKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (C842180Wu5.LIZLLL(getActivity())) {
            ViewExtensionsKt.LJIIIIZZ(constraintLayout);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            presenterBinderInternal(constraintLayout);
            return;
        }
        float fIntValue = dialogLayoutParams().getSecond().intValue();
        constraintLayout.setTranslationY(fIntValue);
        ViewExtensionsKt.LJIIIIZZ(constraintLayout);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, fIntValue, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Wx2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.presenterBinderInternal(constraintLayout);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                constraintLayout.setTranslationY(0.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                this.presenterBinderInternal(constraintLayout);
            }
        });
        animatorSet.start();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getOrientationType() != OrientationType.HALF_SCREEN) {
            super.dismiss();
            return;
        }
        final View view = getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khb);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, dialogLayoutParams().getSecond().intValue());
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Wx3
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        View view2 = view;
                        final ClassroomLessonListPageFragment classroomLessonListPageFragment = this;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Wx5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                classroomLessonListPageFragment.superDismissInternal();
                            }
                        });
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view2 = view;
                        final ClassroomLessonListPageFragment classroomLessonListPageFragment = this;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Wx6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                classroomLessonListPageFragment.superDismissInternal();
                            }
                        });
                    }
                });
                animatorSet.start();
                return;
            }
        }
        super.dismiss();
    }

    private final int availableLayoutWidth(Context context) {
        int iLIZIZ = C845590Wza.LIZIZ(context);
        if (PadUtils.LIZJ()) {
            return MathKt__MathJVMKt.roundToInt(iLIZIZ * 0.6f);
        }
        return iLIZIZ;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        getOperationViewModel().jl1(getOrientationType(), true);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment
    public void windowAttributes(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        if (C842180Wu5.LJFF(getActivity())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void background(android.view.View r3) {
        /*
            r2 = this;
            boolean r0 = r2.isAudioLesson()
            if (r0 != 0) goto L2f
            androidx.fragment.app.FragmentActivity r0 = r2.getActivity()
            r1 = 0
            boolean r0 = X.C842180Wu5.LJIIIIZZ(r0, r1)
            if (r0 == 0) goto L21
            r1 = 2131234863(0x7f08102f, float:1.8085904E38)
        L14:
            r0 = 2131386979(0x7f0a6263, float:1.8394432E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r0 == 0) goto L20
            r0.setBackgroundResource(r1)
        L20:
            return
        L21:
            androidx.fragment.app.FragmentActivity r0 = r2.getActivity()
            boolean r0 = X.C842180Wu5.LJIIJJI(r0, r1)
            if (r0 == 0) goto L2f
            r1 = 2131234867(0x7f081033, float:1.8085912E38)
            goto L14
        L2f:
            r1 = 2131234780(0x7f080fdc, float:1.8085735E38)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListPageFragment.background(android.view.View):void");
    }

    public void showSwitchBanner(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (!isDetached() && getActivity() != null && !isRemoving()) {
            try {
                int i = 0;
                boolean z = true;
                if (getPageViewModel().hl1().getCategories().size() <= 1) {
                    z = false;
                }
                QUIManager uiManager = getUiManager();
                if (!z) {
                    i = 8;
                }
                uiManager.setVisibility(LessonListSwitchCategoryUIModule.class, i);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.oqt);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C829390WYs.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.cla16", "sswban", "java/lang/Exception", ProfileManager.VERSION);
                C844080Wx9.LIZIZ("ClassroomLessonListPageFragment", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                return;
            }
        }
        C844080Wx9.LJ("ClassroomLessonListPageFragment", "fragment state abnormal");
    }

    private final void styleAdapt(ConstraintLayout constraintLayout) {
        int iDp2px;
        if (!C842180Wu5.LIZLLL(getActivity())) {
            return;
        }
        Integer numValueOf = Integer.valueOf((int) DuxUnitExtensionKt.dp2px(23.5f));
        Integer numValueOf2 = Integer.valueOf(DuxUnitExtensionKt.dp2px(16));
        Integer numValueOf3 = Integer.valueOf(DuxUnitExtensionKt.dp2px(24));
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        int iIntValue3 = numValueOf3.intValue();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        constraintSet.setMargin(R.id.oqh, 3, iIntValue);
        constraintSet.setMargin(R.id.oqh, 6, iIntValue2);
        constraintSet.setMargin(R.id.oqh, 7, iIntValue3);
        constraintSet.applyTo(constraintLayout);
        Integer numValueOf4 = Integer.valueOf((int) DuxUnitExtensionKt.dp2px(16.5f));
        Integer numValueOf5 = Integer.valueOf(DuxUnitExtensionKt.dp2px(16));
        if (C845590Wza.LJFF(getContext())) {
            iDp2px = DuxUnitExtensionKt.dp2px(24);
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(22);
        }
        Integer numValueOf6 = Integer.valueOf(iDp2px);
        int iIntValue4 = numValueOf4.intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.oqt).setPadding(numValueOf5.intValue(), iIntValue4, numValueOf6.intValue(), 0);
    }

    public final void presenterBinderInternal(View view) {
        boolean z;
        if (!isDetached() && !isRemoving() && isAdded() && getActivity() != null) {
            QUIManager uiManager = getUiManager();
            ClassroomBaseDialogFragment.ClassroomRootModule classroomRootModule = new ClassroomBaseDialogFragment.ClassroomRootModule();
            Context context = getContext();
            if (context == null && (context = view.getContext()) == null) {
                context = ((IBaseHostApp) AppUtils.LIZ.getValue()).getCurrentActivity();
                Intrinsics.checkNotNull(context);
            }
            uiManager.init(classroomRootModule, context, this);
            getUiManager().bind(ClassroomBaseDialogFragment.ClassroomRootModule.class, model());
            showSwitchBanner(view);
            return;
        }
        if (getViewLifecycleOwnerLiveData().getValue() == null) {
            z = true;
        } else {
            z = false;
        }
        IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
        if (iBaseHostALog != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fragment view lifecycleOwner is null: ");
            sb.append(z);
            iBaseHostALog.e("ep_classroom_crash_log", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        handleBackPress();
        getUiManager().setFragment(this);
        fixSystemUiStatusForFullScreen();
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqo);
        if (constraintLayout != null) {
            background(constraintLayout);
            styleAdapt(constraintLayout);
        }
        contentEnterWithAnimation();
    }
}
