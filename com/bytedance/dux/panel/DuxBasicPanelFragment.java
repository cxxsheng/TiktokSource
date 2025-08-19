package com.bytedance.dux.panel;

import O.O;
import X.C1EDE;
import X.C1EDG;
import X.C1EDO;
import X.C1EDQ;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.anim.AnimController;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class DuxBasicPanelFragment extends AppCompatDialogFragment implements SceneInterface {
    public boolean adaptFoldBlackEnable;
    public boolean adaptNavBarColor;
    public boolean adaptRLSlide;
    public C1EDQ animConfig;
    public boolean autoSwitchDayNight;
    public List<? extends C1EDE> bottomSheetCallbacks;
    public Integer collapsedHeight;
    public boolean disableAutoAdaptHeight;
    public boolean disableAutoScrollable;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public Integer expandedHeight;
    public boolean fixedPanelHeight;
    public boolean floatHeader;
    public boolean forceDark;
    public Function0<Boolean> interceptDialogCancelCallback;
    public boolean isExpandable;
    public Integer navBarColor;
    public DialogInterface.OnCancelListener onCancelListener;
    public Function0<Boolean> onDialogBackPressCallback;
    public DialogInterface.OnDismissListener onDismissListener;
    public DialogInterface.OnShowListener onShowListener;
    public View.OnClickListener outsideClickListener;
    public Integer outsideViewColor;
    public DuxBasicPanel.PadCompatConfig padCompatConfig;
    public BasicPanelHeader panelHeader;
    public boolean removeMinHeight;
    public C1EDG stateDelegate;
    public boolean useToneBg;
    public boolean waitingForDismissAllowingStateLoss;
    public int maxPanelHeight = -1;
    public boolean backgroundDimEnable = true;
    public boolean clipTopCorner = true;
    public boolean fitsSystemWindows = true;
    public int styleId = R.style.__res_0x7f12033a;
    public Location location = Location.CENTER;
    public final AnimController animController = new AnimController();
    public final C1EDO bottomSheetDismissCallback = new C1EDE() { // from class: X.1EDO
        @Override // X.C1EDE
        public final void LIZJ(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // X.C1EDE
        public final void LIZLLL(View bottomSheet, int i) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i == 5) {
                this.a.dismissAfterAnimation();
            }
        }
    };

    public String getSceneFullName() {
        return "com/bytedance/dux/panel/DuxBasicPanelFragment";
    }

    public String getSceneSimpleName() {
        return "DuxBasicPanelFragment";
    }

    public final boolean getAdaptFoldBlackEnable() {
        return this.adaptFoldBlackEnable;
    }

    public final boolean getAdaptNavBarColor() {
        return this.adaptNavBarColor;
    }

    public final boolean getAdaptRLSlide() {
        return this.adaptRLSlide;
    }

    public final C1EDQ getAnimConfig() {
        return this.animConfig;
    }

    public final AnimController getAnimController$dux_release() {
        return this.animController;
    }

    public final boolean getAutoSwitchDayNight() {
        return this.autoSwitchDayNight;
    }

    public final boolean getBackgroundDimEnable() {
        return this.backgroundDimEnable;
    }

    public final List<C1EDE> getBottomSheetCallbacks() {
        return this.bottomSheetCallbacks;
    }

    public final boolean getClipTopCorner() {
        return this.clipTopCorner;
    }

    public final Integer getCollapsedHeight() {
        return this.collapsedHeight;
    }

    public final boolean getDisableAutoAdaptHeight() {
        return this.disableAutoAdaptHeight;
    }

    public final boolean getDisableAutoScrollable() {
        return this.disableAutoScrollable;
    }

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
    }

    public final Integer getExpandedHeight() {
        return this.expandedHeight;
    }

    public final boolean getFitsSystemWindows() {
        return this.fitsSystemWindows;
    }

    public final boolean getFixedPanelHeight() {
        return this.fixedPanelHeight;
    }

    public final boolean getFloatHeader() {
        return this.floatHeader;
    }

    public final boolean getForceDark() {
        return this.forceDark;
    }

    public final Function0<Boolean> getInterceptDialogCancelCallback() {
        return this.interceptDialogCancelCallback;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final int getMaxPanelHeight() {
        return this.maxPanelHeight;
    }

    public final Integer getNavBarColor() {
        return this.navBarColor;
    }

    public final DialogInterface.OnCancelListener getOnCancelListener() {
        return this.onCancelListener;
    }

    public final Function0<Boolean> getOnDialogBackPressCallback() {
        return this.onDialogBackPressCallback;
    }

    public final DialogInterface.OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.onShowListener;
    }

    public final View.OnClickListener getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final Integer getOutsideViewColor() {
        return this.outsideViewColor;
    }

    public final DuxBasicPanel.PadCompatConfig getPadCompatConfig() {
        return this.padCompatConfig;
    }

    public final BasicPanelHeader getPanelHeader() {
        return this.panelHeader;
    }

    public final boolean getRemoveMinHeight() {
        return this.removeMinHeight;
    }

    public final C1EDG getStateDelegate() {
        return this.stateDelegate;
    }

    public final int getStyleId() {
        return this.styleId;
    }

    public final boolean getUseToneBg() {
        return this.useToneBg;
    }

    public final boolean isExpandable() {
        return this.isExpandable;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        exeExitAnim();
        super.dismissAllowingStateLoss();
    }

    public final int getBgColor() {
        DuxBasePanelDialog duxBasePanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            return duxBasePanelDialog.getBgColor();
        }
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            exeExitAnim();
            if (!tryDismissWithAnimation(true)) {
                super.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pa.dux16", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public final void dismissAfterAnimation() {
        if (this.waitingForDismissAllowingStateLoss) {
            try {
                super.dismissAllowingStateLoss();
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.du.pa.dux16", "dismissAfterAnimation", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            super.dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.du.pa.dux16", "dismissAfterAnimation", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    private final void exeExitAnim() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C1EDQ c1edq;
        ObjectAnimator objectAnimatorLIZIZ;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (c1edq = this.animConfig) != null && (objectAnimatorLIZIZ = c1edq.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null) {
            final AnimController animController = this.animController;
            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 37);
            animController.getClass();
            if (animController.LIZIZ == AnimController.AnimProcessType.NONE) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZIZ, new Animator.AnimatorListener() { // from class: X.0lLh
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZIZ = animProcessType;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZIZ = animProcessType;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZIZ = animProcessType;
                    }
                });
                objectAnimatorLIZIZ.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS932S0100000_48, 343));
                objectAnimatorLIZIZ.start();
            }
        }
    }

    public final void exeEnterAnim() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C1EDQ c1edq;
        ObjectAnimator objectAnimatorLIZ;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (c1edq = this.animConfig) != null && (objectAnimatorLIZ = c1edq.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null) {
            final AnimController animController = this.animController;
            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 36);
            animController.getClass();
            if (animController.LIZ == AnimController.AnimProcessType.NONE) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZ, new Animator.AnimatorListener() { // from class: X.0lLg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZ = animProcessType;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZ = animProcessType;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AnimController animController2 = animController;
                        AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                        animController2.getClass();
                        Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                        animController2.LIZ = animProcessType;
                    }
                });
                objectAnimatorLIZ.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS932S0100000_48, 342));
                objectAnimatorLIZ.start();
            }
        }
    }

    public final void setAdaptFoldBlackEnable(boolean z) {
        this.adaptFoldBlackEnable = z;
    }

    public final void setAdaptNavBarColor(boolean z) {
        this.adaptNavBarColor = z;
    }

    public final void setAdaptRLSlide(boolean z) {
        this.adaptRLSlide = z;
    }

    public final void setAnimConfig(C1EDQ c1edq) {
        this.animConfig = c1edq;
    }

    public final void setAutoSwitchDayNight(boolean z) {
        this.autoSwitchDayNight = z;
    }

    public final void setBackgroundDimEnable(boolean z) {
        this.backgroundDimEnable = z;
    }

    public final void setBottomSheetCallbacks(List<? extends C1EDE> list) {
        this.bottomSheetCallbacks = list;
    }

    public final void setClipTopCorner(boolean z) {
        this.clipTopCorner = z;
    }

    public final void setCollapsedHeight(Integer num) {
        this.collapsedHeight = num;
    }

    public final void setDisableAutoAdaptHeight(boolean z) {
        this.disableAutoAdaptHeight = z;
    }

    public final void setDisableAutoScrollable(boolean z) {
        this.disableAutoScrollable = z;
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
    }

    public final void setExpandable(boolean z) {
        this.isExpandable = z;
    }

    public final void setExpandedHeight(Integer num) {
        this.expandedHeight = num;
    }

    public final void setFitsSystemWindows(boolean z) {
        this.fitsSystemWindows = z;
    }

    public final void setFixedPanelHeight(boolean z) {
        this.fixedPanelHeight = z;
    }

    public final void setFloatHeader(boolean z) {
        this.floatHeader = z;
    }

    public final void setForceDark(boolean z) {
        this.forceDark = z;
    }

    public final void setInterceptDialogCancelCallback(Function0<Boolean> function0) {
        this.interceptDialogCancelCallback = function0;
    }

    public final void setMaxPanelHeight(int i) {
        this.maxPanelHeight = i;
    }

    public final void setNavBarColor(Integer num) {
        this.navBarColor = num;
    }

    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.onCancelListener = onCancelListener;
    }

    public final void setOnDialogBackPressCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    public final void setOutsideClickListener(View.OnClickListener onClickListener) {
        this.outsideClickListener = onClickListener;
    }

    public final void setOutsideViewColor(Integer num) {
        this.outsideViewColor = num;
    }

    public final void setPadCompatConfig(DuxBasicPanel.PadCompatConfig padCompatConfig) {
        this.padCompatConfig = padCompatConfig;
    }

    public final void setPanelHeader(BasicPanelHeader basicPanelHeader) {
        this.panelHeader = basicPanelHeader;
    }

    public final void setRemoveMinHeight(boolean z) {
        this.removeMinHeight = z;
    }

    public final void setStateDelegate(C1EDG c1edg) {
        this.stateDelegate = c1edg;
    }

    public final void setStyleId(int i) {
        this.styleId = i;
    }

    public final void setUseToneBg(boolean z) {
        this.useToneBg = z;
    }

    public final void setLocation(Location location) {
        Intrinsics.checkNotNullParameter(location, "<set-?>");
        this.location = location;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    public final void setBgColor(int i) {
        DuxBasePanelDialog duxBasePanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog.setBgColor(i);
        }
    }

    public final void setOutsideColor(int i) {
        DuxBasePanelDialog duxBasePanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog.setOutsideColorColor(i);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        exeExitAnim();
        super.onCancel(dialog);
        DialogInterface.OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialog);
        }
    }

    private final boolean tryDismissWithAnimation(boolean z) {
        Dialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog;
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            if (behavior.l && bottomSheetDialog.getDismissWithAnimation()) {
                dismissWithAnimation(behavior, z);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxBasePanelDialog duxBasePanelDialog = new DuxBasePanelDialog(contextRequireContext, this.styleId);
        duxBasePanelDialog.setMaxPanelHeight(this.maxPanelHeight);
        duxBasePanelDialog.setUseToneBg(this.useToneBg);
        duxBasePanelDialog.setExpandable(this.isExpandable);
        duxBasePanelDialog.setFloatHeader(this.floatHeader);
        duxBasePanelDialog.setBackgroundDimEnable(this.backgroundDimEnable);
        duxBasePanelDialog.setAdaptNavBarColor(this.adaptNavBarColor);
        duxBasePanelDialog.setPanelHeader(this.panelHeader);
        duxBasePanelDialog.setNavBarColor(this.navBarColor);
        duxBasePanelDialog.setOutsideViewColor(this.outsideViewColor);
        duxBasePanelDialog.setOnDialogBackPressCallback(this.onDialogBackPressCallback);
        duxBasePanelDialog.setClipTopCorner(this.clipTopCorner);
        duxBasePanelDialog.setAutoSwitchDayNight(this.autoSwitchDayNight);
        duxBasePanelDialog.setDispatchTouchEvent(this.dispatchTouchEvent);
        duxBasePanelDialog.setRemoveMinHeight(this.removeMinHeight);
        duxBasePanelDialog.setPadCompatConfig(this.padCompatConfig);
        duxBasePanelDialog.setFixedHeight(this.fixedPanelHeight);
        duxBasePanelDialog.setOutsideClickListener(this.outsideClickListener);
        duxBasePanelDialog.setCollapsedHeight(this.collapsedHeight);
        duxBasePanelDialog.setExpandedHeight(this.expandedHeight);
        duxBasePanelDialog.setFitsSystemWindows(this.fitsSystemWindows);
        duxBasePanelDialog.setAdaptRLSlide(this.adaptRLSlide);
        duxBasePanelDialog.setDisableAutoAdaptHeight(this.disableAutoAdaptHeight);
        duxBasePanelDialog.setInterceptDialogCancelCallback(this.interceptDialogCancelCallback);
        duxBasePanelDialog.setStateDelegate(this.stateDelegate);
        duxBasePanelDialog.setAdaptFoldBlackEnable(this.adaptFoldBlackEnable);
        duxBasePanelDialog.setLocation(this.location);
        List<? extends C1EDE> list = this.bottomSheetCallbacks;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                duxBasePanelDialog.addBottomSheetCallback((C1EDE) it.next());
            }
        }
        return duxBasePanelDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchAnimProgress(float f, boolean z) {
        List<? extends C1EDE> list = this.bottomSheetCallbacks;
        if (list != null) {
            for (C1EDE c1ede : list) {
                if (z) {
                    c1ede.LIZIZ(f);
                } else {
                    c1ede.LIZ(f);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1EDP
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.a.exeEnterAnim();
                }
            });
        }
    }

    private final void dismissWithAnimation(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.waitingForDismissAllowingStateLoss = z;
        if (bottomSheetBehavior.o == 5) {
            dismissAfterAnimation();
            return;
        }
        if (getDialog() instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) getDialog();
            if (bottomSheetDialog != null) {
                bottomSheetDialog.removeDefaultCallback();
            }
            BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) getDialog();
            if (bottomSheetDialog2 != null) {
                bottomSheetDialog2.clearBottomSheetCallback();
            }
        }
        bottomSheetBehavior.LJFF(this.bottomSheetDismissCallback);
        bottomSheetBehavior.setState(5);
    }

    public static /* synthetic */ void dispatchAnimProgress$default(DuxBasicPanelFragment duxBasicPanelFragment, float f, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            duxBasicPanelFragment.dispatchAnimProgress(f, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchAnimProgress");
    }
}
