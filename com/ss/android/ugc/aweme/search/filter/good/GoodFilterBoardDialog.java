package com.ss.android.ugc.aweme.search.filter.good;

import X.AbstractC1221330hmK;
import X.C1180830gj0;
import X.C1221340hmL;
import X.C1221350hmM;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1413505Yk;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C938603ev;
import X.InterfaceC1186800gsd;
import X.InterfaceC1221360hmN;
import X.ViewTreeObserverOnGlobalLayoutListenerC1221290hmG;
import Y.ACListenerS18S0200000_4;
import Y.AUListenerS20S0101000_1;
import Y.AUListenerS211S0100000_26;
import Y.AUListenerS26S0101000_26;
import Y.AUListenerS5S0100001_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class GoodFilterBoardDialog extends Dialog {
    public LinearLayout clContainer;
    public AbstractC1221330hmK curAnimator;
    public DmtTextLoadingLayout doubleBallLoadingView;
    public View gap;
    public ViewTreeObserverOnGlobalLayoutListenerC1221290hmG popupWindow;
    public InterfaceC1186800gsd searchFilterDialogListener;
    public final float showSpringFactor;

    public void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void closeLoading() {
        DmtTextLoadingLayout dmtTextLoadingLayout = this.doubleBallLoadingView;
        if (dmtTextLoadingLayout != null) {
            dmtTextLoadingLayout.setVisibility(8);
        }
    }

    public final int dialogContentHeight() {
        return getDialogHeight() - ((int) C938603ev.LIZ(52));
    }

    public final void showLoading() {
        DmtTextLoadingLayout dmtTextLoadingLayout = this.doubleBallLoadingView;
        if (dmtTextLoadingLayout != null) {
            dmtTextLoadingLayout.setVisibility(0);
        }
    }

    private final int getDialogHeight() {
        int screenHeight = (int) (ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) * 0.73d);
        int iLIZ = (int) C938603ev.LIZ(599);
        if (screenHeight <= iLIZ) {
            return iLIZ;
        }
        return screenHeight;
    }

    private final void enterAnim() {
        View view = this.gap;
        if (view != null) {
            view.setVisibility(0);
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(378L);
        translateAnimation.setInterpolator(new SpringInterpolator(this.showSpringFactor));
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0hmJ
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view2 = this.a.gap;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                View view2 = this.a.gap;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        LinearLayout linearLayout = this.clContainer;
        if (linearLayout != null) {
            linearLayout.startAnimation(translateAnimation);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            afterHideAnimator(new GoodFilterBoardDialog$dismiss$1$1(this));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.goo3.goo22", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void internalDismiss() {
        ViewTreeObserver viewTreeObserver;
        try {
            if (isShowing()) {
                super.dismiss();
                InterfaceC1186800gsd interfaceC1186800gsd = this.searchFilterDialogListener;
                if (interfaceC1186800gsd != null) {
                    interfaceC1186800gsd.LJFF();
                }
                ViewTreeObserverOnGlobalLayoutListenerC1221290hmG viewTreeObserverOnGlobalLayoutListenerC1221290hmG = this.popupWindow;
                if (viewTreeObserverOnGlobalLayoutListenerC1221290hmG != null) {
                    View view = viewTreeObserverOnGlobalLayoutListenerC1221290hmG.b;
                    if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1221290hmG);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1221290hmG);
                }
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.goo22", "int1dis", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.goo3.goo22", "int1dis", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        ViewTreeObserver viewTreeObserver;
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        final ViewTreeObserverOnGlobalLayoutListenerC1221290hmG viewTreeObserverOnGlobalLayoutListenerC1221290hmG = this.popupWindow;
        if (viewTreeObserverOnGlobalLayoutListenerC1221290hmG != null) {
            if (!viewTreeObserverOnGlobalLayoutListenerC1221290hmG.isShowing()) {
                View view = viewTreeObserverOnGlobalLayoutListenerC1221290hmG.b;
                if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1221290hmG);
                }
                final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(viewTreeObserverOnGlobalLayoutListenerC1221290hmG.a.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0hmI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1221290hmG, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, 0, 0);
                    }
                });
            }
            viewTreeObserverOnGlobalLayoutListenerC1221290hmG.c = new InterfaceC1221360hmN() { // from class: X.0hgv
                @Override // X.InterfaceC1221360hmN
                public final void LIZ(int i) {
                    InterfaceC1186800gsd interfaceC1186800gsd;
                    if (i > 0 && this.LIZ.isShowing() && (interfaceC1186800gsd = this.LIZ.searchFilterDialogListener) != null) {
                        interfaceC1186800gsd.LJI();
                    }
                }
            };
        }
        showWithUniformAnim();
    }

    private final void showWithUniformAnim() {
        LinearLayout linearLayout;
        if ((this.curAnimator instanceof C1221350hmM) || (linearLayout = this.clContainer) == null) {
            return;
        }
        int dialogHeight = getDialogHeight();
        AbstractC1221330hmK abstractC1221330hmK = this.curAnimator;
        if (abstractC1221330hmK != null) {
            abstractC1221330hmK.LIZ.cancel();
            abstractC1221330hmK.LIZIZ.cancel();
        }
        setDimAmountSafely(getWindow(), 0.0f);
        View view = this.gap;
        if (view != null) {
            view.setVisibility(0);
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(332L);
        valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(4.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(dialogHeight, linearLayout, 23));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0hmH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view2 = this.a.gap;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view2 = this.a.gap;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                this.a.curAnimator = null;
            }
        });
        valueAnimatorOfFloat.start();
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS211S0100000_26(this, 30));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        this.curAnimator = new AbstractC1221330hmK(valueAnimatorOfFloat, valueAnimatorOfFloat2) { // from class: X.0hmM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                Intrinsics.checkNotNullParameter(valueAnimatorOfFloat, "panelAnimator");
                Intrinsics.checkNotNullParameter(valueAnimatorOfFloat2, "windowLayerAnimator");
            }
        };
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat2.start();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GoodFilterBoardDialog goodFilterBoardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodFilterBoardDialog, false);
        }
        goodFilterBoardDialog.com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GoodFilterBoardDialog goodFilterBoardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodFilterBoardDialog, true);
        }
        goodFilterBoardDialog.com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GoodFilterBoardDialog goodFilterBoardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodFilterBoardDialog, false);
        }
        goodFilterBoardDialog.com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1413505Yk.LIZ(context, ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        ViewTreeObserverOnGlobalLayoutListenerC1221290hmG viewTreeObserverOnGlobalLayoutListenerC1221290hmG = null;
        if (window2 != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -1;
            }
        } else {
            attributes = null;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setGravity(80);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setWindowAnimations(0);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
        if (activityLIZIZ != null) {
            viewTreeObserverOnGlobalLayoutListenerC1221290hmG = new ViewTreeObserverOnGlobalLayoutListenerC1221290hmG(activityLIZIZ);
        }
        this.popupWindow = viewTreeObserverOnGlobalLayoutListenerC1221290hmG;
    }

    private final void afterHideAnimator(Function0<Unit> function0) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        float f;
        WindowManager.LayoutParams attributes;
        if (isShowing() && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow()) {
            AbstractC1221330hmK abstractC1221330hmK = this.curAnimator;
            if (abstractC1221330hmK instanceof C1221340hmL) {
                return;
            }
            if (abstractC1221330hmK != null) {
                abstractC1221330hmK.LIZ.cancel();
                abstractC1221330hmK.LIZIZ.cancel();
            }
            LinearLayout linearLayout = this.clContainer;
            if (linearLayout == null) {
                function0.invoke();
                return;
            }
            View view = this.gap;
            if (view != null) {
                view.setVisibility(4);
            }
            Window window2 = getWindow();
            if (window2 != null && (attributes = window2.getAttributes()) != null) {
                f = attributes.dimAmount;
            } else {
                f = 0.0f;
            }
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(332L);
            valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(4.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS26S0101000_26(linearLayout.getHeight(), this, 1));
            AnimatorUtilsKt.doOnEnd(valueAnimatorOfFloat, new ALambdaS499S0200000_26(this, (GoodFilterBoardDialog) function0, (Function0<Unit>) 83));
            final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS5S0100001_26(f, this, 2));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            Intrinsics.checkNotNull(valueAnimatorOfFloat2);
            this.curAnimator = new AbstractC1221330hmK(valueAnimatorOfFloat, valueAnimatorOfFloat2) { // from class: X.0hmL
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    Intrinsics.checkNotNullParameter(valueAnimatorOfFloat, "panelAnimator");
                    Intrinsics.checkNotNullParameter(valueAnimatorOfFloat2, "windowLayerAnimator");
                }
            };
            valueAnimatorOfFloat.start();
            valueAnimatorOfFloat2.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterBoardDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showSpringFactor = 2.153f;
    }

    public final void setDimAmountSafely(Window window, float f) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow()) {
            try {
                window.setDimAmount(f);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.goo3.goo22", "setDimAmountSafely", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void showDialog(View content, Integer num, InterfaceC1186800gsd interfaceC1186800gsd) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(content, "content");
        this.searchFilterDialogListener = interfaceC1186800gsd;
        View viewFindViewById = findViewById(R.id.root_layout);
        this.clContainer = (LinearLayout) findViewById(R.id.cp8);
        DmtTextLoadingLayout dmtTextLoadingLayout = (DmtTextLoadingLayout) findViewById(R.id.ga__res_0x7f0a2d33);
        this.doubleBallLoadingView = dmtTextLoadingLayout;
        if (dmtTextLoadingLayout != null) {
            dmtTextLoadingLayout.setBoxViewBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f085490));
        }
        LinearLayout linearLayout = this.clContainer;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = getDialogHeight();
            }
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        LinearLayout linearLayout2 = this.clContainer;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.w50);
        this.gap = findViewById(R.id.jwr);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{C938603ev.LIZ(20), C938603ev.LIZ(20), C938603ev.LIZ(20), C938603ev.LIZ(20), 0.0f, 0.0f, 0.0f, 0.0f});
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gradientDrawable.setColor(C1180830gj0.LIZ(R.color.BGPrimary, context, num));
        LinearLayout linearLayout3 = this.clContainer;
        if (linearLayout3 != null) {
            linearLayout3.setBackground(gradientDrawable);
        }
        View view = this.gap;
        if (view != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setBackgroundColor(C1180830gj0.LIZ(R.color.BGPrimary, context2, num));
        }
        TextView textView = (TextView) findViewById(R.id.w8t);
        if (textView != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061854, context3, num));
        }
        if (num != null) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f085479);
            }
        } else if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f085478);
        }
        LinearLayout linearLayout4 = this.clContainer;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new View.OnClickListener() { // from class: X.04jo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1223704jo.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1223704jo viewOnClickListenerC1223704jo, View view2) {
                    String simpleName;
                    viewOnClickListenerC1223704jo.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1223704jo.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterBoardDialog$showDialog$1", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardDialog$showDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.xf0);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        if (viewGroup != null) {
            viewGroup.addView(content, layoutParams2);
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS18S0200000_4(this, interfaceC1186800gsd, 313));
        }
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS18S0200000_4(this, interfaceC1186800gsd, 314));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }
}
