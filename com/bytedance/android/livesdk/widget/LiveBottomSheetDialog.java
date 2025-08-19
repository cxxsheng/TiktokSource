package com.bytedance.android.livesdk.widget;

import O.O;
import X.AbstractC212649183o;
import X.C04QF;
import X.C07F3;
import X.C07NH;
import X.C1254790ieI;
import X.C1774606qT;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C274780Aj3;
import X.C936980aNh;
import X.InterfaceC1461790o2A;
import X.InterfaceC212643183i;
import X.InterfaceC212660183z;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public class LiveBottomSheetDialog extends AppCompatDialog implements WeakHandler.IHandler {
    public LiveBottomSheetBehavior<FrameLayout> behavior;
    public FrameLayout bottomSheetView;
    public boolean cancelable;
    public int currentBottomSheetBehaviorState;
    public boolean dismissHandlerEnable;
    public boolean isNeedHookBottomSheetInterceptEvent;
    public AbstractC212649183o mBottomSheetCallback;
    public C07NH mBottomSheetDismissProcessor;
    public InterfaceC212660183z mBottomSheetPullUpProcessor;
    public InterfaceC1461790o2A mBottomSheetSlideProcessor;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;
    public boolean mEnablePullUp;
    public Animator mExitAnimator;
    public WeakHandler mHandler;
    public InterfaceC212643183i mLiveBottomSheetOutsideListener;
    public AbstractC212649183o mStateCallback;
    public View mTargetExitAnimationView;
    public View outsideView;
    public boolean popupEnable;
    public int webViewCollapsedHeight;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$2() {
        return this.dismissHandlerEnable;
    }

    public View getBottomSheetView() {
        return this.bottomSheetView;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0() {
        return !this.popupEnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$1() {
        return !this.popupEnable;
    }

    private void initDisableDragDownFromSettings() {
        this.popupEnable = new SettingKey<Boolean>() { // from class: X.12Ce
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            this.mExitAnimator.cancel();
            this.mExitAnimator = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.setState(3);
            if (this.mEnablePullUp) {
                this.behavior.setState(4);
            }
        }
    }

    @Override // android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1774606qT.LIZIZ().LIZ();
        C07F3.LIZLLL().LIZ();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            InterfaceC212643183i interfaceC212643183i = this.mLiveBottomSheetOutsideListener;
            if (interfaceC212643183i != null) {
                interfaceC212643183i.LIZ(true);
            }
            Animator animator = this.mExitAnimator;
            if (animator != null) {
                if (animator.isRunning()) {
                    return;
                }
                TimonTransmit.android_animation_Animator_addListener(this.mExitAnimator, new Animator.AnimatorListener() { // from class: X.183q
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                        View view = this.a.mTargetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*android.app.Dialog*/.cancel();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        View view = this.a.mTargetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*android.app.Dialog*/.cancel();
                    }
                });
                this.mExitAnimator.start();
                return;
            }
            super.cancel();
            return;
        }
        InterfaceC212643183i interfaceC212643183i2 = this.mLiveBottomSheetOutsideListener;
        if (interfaceC212643183i2 != null) {
            interfaceC212643183i2.LIZ(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                return;
            }
            TimonTransmit.android_animation_Animator_addListener(this.mExitAnimator, new Animator.AnimatorListener() { // from class: X.183n
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                    C1774606qT.LIZIZ().LIZLLL();
                    C07F3.LIZLLL().LJFF();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                    C1774606qT.LIZIZ().LIZLLL();
                    C07F3.LIZLLL().LJFF();
                }
            });
            this.mExitAnimator.start();
            return;
        }
        C07NH c07nh = this.mBottomSheetDismissProcessor;
        if (c07nh != null && c07nh.LIZ()) {
            this.mHandler.sendEmptyMessage(1);
        } else {
            super.dismiss();
        }
        C1774606qT.LIZIZ().LIZLLL();
        C07F3.LIZLLL().LJFF();
    }

    public boolean shouldRemoveFitsSysWin() {
        Context context = getContext();
        if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null && context.getResources().getConfiguration().orientation == 2 && !PadConfigUtils.LIZJ()) {
            return true;
        }
        return false;
    }

    public boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    public void setLiveBottomSheetDismissProcessor(C07NH c07nh) {
        this.mBottomSheetDismissProcessor = c07nh;
    }

    public void setLiveBottomSheetOutsideListener(InterfaceC212643183i interfaceC212643183i) {
        this.mLiveBottomSheetOutsideListener = interfaceC212643183i;
    }

    public void setNeedHookBottomSheetInterceptEvent(boolean z) {
        this.isNeedHookBottomSheetInterceptEvent = z;
    }

    public void setStateCallback(AbstractC212649183o abstractC212649183o) {
        this.mStateCallback = abstractC212649183o;
    }

    public LiveBottomSheetDialog(Context context) {
        this(context, 0);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initDisableDragDownFromSettings();
    }

    public void setPeekHeight(int i) {
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.setPeekHeight(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null && 1 == message.what) {
            super.dismiss();
        }
    }

    public void setBottomSheetPullUpProcessor(final InterfaceC212660183z interfaceC212660183z) {
        InterfaceC212660183z interfaceC212660183z2 = new InterfaceC212660183z() { // from class: X.183w
            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final boolean LJ() {
                return interfaceC212660183z.LJ();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                if (interfaceC212660183z.LIZ() && this.LIZIZ.popupEnable) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZJ() {
                if (interfaceC212660183z.LIZ() && interfaceC212660183z.LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZLLL() {
                if (interfaceC212660183z.LIZ() && interfaceC212660183z.LIZLLL()) {
                    return true;
                }
                return false;
            }
        };
        this.mBottomSheetPullUpProcessor = interfaceC212660183z2;
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.A = interfaceC212660183z2;
        }
    }

    public void setBottomSheetSlideProcessor(final InterfaceC1461790o2A interfaceC1461790o2A) {
        InterfaceC1461790o2A interfaceC1461790o2A2 = new InterfaceC1461790o2A() { // from class: X.183m
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                if (!interfaceC1461790o2A.LIZIZ() && this.LIZIZ.popupEnable) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i) {
                return interfaceC1461790o2A.LIZ(i);
            }
        };
        this.mBottomSheetSlideProcessor = interfaceC1461790o2A2;
        LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
        if (liveBottomSheetBehavior != null) {
            liveBottomSheetBehavior.z = interfaceC1461790o2A2;
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = this.behavior;
            if (liveBottomSheetBehavior != null) {
                liveBottomSheetBehavior.j = z;
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
        accessibilityCompat(z);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
        accessibilityCompat(true);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    private void accessibilityCompat(boolean z) {
        View view = this.outsideView;
        if (view != null) {
            if (z) {
                view.setImportantForAccessibility(1);
                this.outsideView.setFocusable(true);
                ViewCompat.setAccessibilityDelegate(this.outsideView, new AccessibilityDelegateCompat() { // from class: X.0M0x
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.setContentDescription("关闭");
                        accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    }
                });
            } else {
                view.setImportantForAccessibility(2);
                this.outsideView.setFocusable(false);
                ViewCompat.setAccessibilityDelegate(this.outsideView, null);
            }
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mLiveBottomSheetOutsideListener != null && 1 == motionEvent.getAction() && isOutOfBounds(getContext(), motionEvent)) {
            this.mLiveBottomSheetOutsideListener.LIZ(shouldWindowCloseOnTouchOutside());
        }
        return super.onTouchEvent(motionEvent);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        try {
            super.setContentView(wrapInBottomSheet(0, view, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv69", "secon2v", "java/lang/Exception", ProfileManager.VERSION);
            if (new SettingKey<Boolean>() { // from class: X.07zN
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                HashMap map = new HashMap();
                C04QF c04qfLJI = C936980aNh.LJI();
                if (c04qfLJI != null) {
                    try {
                        map.put("dialog", getClass().getName());
                        map.put("theme", getContext().getResources().getResourceEntryName(((Integer) Reflect.on(getDelegate()).field("mThemeResId", new Class[0]).get()).intValue()));
                        c04qfLJI.sendLog("livesdk_dialog_theme_exception", map, C274780Aj3.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdkapi.depend.model.live.Room"));
                    } catch (Resources.NotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv69", "secon2v", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    } catch (ReflectException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.li.w.liv69", "secon2v", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    } catch (ClassNotFoundException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.w.liv69", "secon2v", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.li.w.liv69", "secon2v", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    ALogger.e("LiveBottomSheetDialog", O.C("theme error", map.toString()));
                }
            }
            SafetyGuard.ensureNotReachHere("LiveBottomSheetDialog", "setContentView crash", e);
        }
        accessibilityCompat(true);
    }

    public void injectExitAnimator(Animator animator, View view) {
        this.mExitAnimator = animator;
        this.mTargetExitAnimationView = view;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
        accessibilityCompat(true);
    }

    private void removeFitsSystemWindowIfNeed(FrameLayout frameLayout, CoordinatorLayout coordinatorLayout) {
        if (frameLayout != null && coordinatorLayout != null && shouldRemoveFitsSysWin()) {
            frameLayout.setFitsSystemWindows(false);
            coordinatorLayout.setFitsSystemWindows(false);
        }
    }

    private boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        int i = -scaledWindowTouchSlop;
        if (x < i || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }

    public LiveBottomSheetDialog(Context context, int i) {
        super(context, i);
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetSlideProcessor = new InterfaceC1461790o2A() { // from class: X.183r
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i2) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return this.LIZ.lambda$new$0();
            }
        };
        this.mBottomSheetPullUpProcessor = new InterfaceC212660183z() { // from class: X.183s
            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                return this.LIZ.lambda$new$1();
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LJ() {
                return true;
            }
        };
        this.mBottomSheetDismissProcessor = new C07NH() { // from class: X.183t
            @Override // X.C07NH
            public final boolean LIZ() {
                return this.LIZ.lambda$new$2();
            }
        };
        this.currentBottomSheetBehaviorState = 4;
        this.mExitAnimator = null;
        this.mTargetExitAnimationView = null;
        this.mEnablePullUp = false;
        this.webViewCollapsedHeight = (int) UIUtils.dip2Px(getContext(), 484.0f);
        this.bottomSheetView = null;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LiveBottomSheetDialog_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mBottomSheetCallback = new AbstractC212649183o() { // from class: X.183p
            @Override // X.AbstractC212649183o
            public final void LIZ(View view, float f) {
                AbstractC212649183o abstractC212649183o = this.LIZ.mStateCallback;
                if (abstractC212649183o != null) {
                    abstractC212649183o.LIZ(view, f);
                }
            }

            @Override // X.AbstractC212649183o
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancel();
                }
                AbstractC212649183o abstractC212649183o = this.LIZ.mStateCallback;
                if (abstractC212649183o != null) {
                    abstractC212649183o.LIZIZ(view, i2);
                }
            }
        };
        supportRequestWindowFeature(1);
    }

    public void setEnablePullUp(boolean z, int i, int i2) {
        this.mEnablePullUp = z;
        if (i2 > 0) {
            this.webViewCollapsedHeight = (int) UIUtils.dip2Px(getContext(), i - i2);
        }
    }

    public LiveBottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetSlideProcessor = new InterfaceC1461790o2A() { // from class: X.183r
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i2) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return this.LIZ.lambda$new$0();
            }
        };
        this.mBottomSheetPullUpProcessor = new InterfaceC212660183z() { // from class: X.183s
            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                return this.LIZ.lambda$new$1();
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LJ() {
                return true;
            }
        };
        this.mBottomSheetDismissProcessor = new C07NH() { // from class: X.183t
            @Override // X.C07NH
            public final boolean LIZ() {
                return this.LIZ.lambda$new$2();
            }
        };
        this.currentBottomSheetBehaviorState = 4;
        this.mExitAnimator = null;
        this.mTargetExitAnimationView = null;
        this.mEnablePullUp = false;
        this.webViewCollapsedHeight = (int) UIUtils.dip2Px(getContext(), 484.0f);
        this.bottomSheetView = null;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LiveBottomSheetDialog_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mBottomSheetCallback = new AbstractC212649183o() { // from class: X.183p
            @Override // X.AbstractC212649183o
            public final void LIZ(View view, float f) {
                AbstractC212649183o abstractC212649183o = this.LIZ.mStateCallback;
                if (abstractC212649183o != null) {
                    abstractC212649183o.LIZ(view, f);
                }
            }

            @Override // X.AbstractC212649183o
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancel();
                }
                AbstractC212649183o abstractC212649183o = this.LIZ.mStateCallback;
                if (abstractC212649183o != null) {
                    abstractC212649183o.LIZIZ(view, i2);
                }
            }
        };
        supportRequestWindowFeature(1);
        this.cancelable = z;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3908, null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, com.ss.android.ugc.aweme.R.id._0_f_res_0x7f0ab133);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, coordinatorLayout, false);
        }
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, com.ss.android.ugc.aweme.R.id._0_p_res_0x7f0ab13d);
        this.bottomSheetView = frameLayout2;
        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
            if (behavior instanceof LiveBottomSheetBehavior) {
                LiveBottomSheetBehavior<FrameLayout> liveBottomSheetBehavior = (LiveBottomSheetBehavior) behavior;
                this.behavior = liveBottomSheetBehavior;
                liveBottomSheetBehavior.f6939t = this.mBottomSheetCallback;
                if (this.isNeedHookBottomSheetInterceptEvent) {
                    liveBottomSheetBehavior.B = true;
                }
                liveBottomSheetBehavior.j = this.cancelable;
                if (this.mEnablePullUp) {
                    liveBottomSheetBehavior.setPeekHeight(this.webViewCollapsedHeight);
                    this.behavior.k = false;
                } else {
                    liveBottomSheetBehavior.k = true;
                }
                InterfaceC1461790o2A interfaceC1461790o2A = this.mBottomSheetSlideProcessor;
                if (interfaceC1461790o2A != null) {
                    this.behavior.z = interfaceC1461790o2A;
                }
                InterfaceC212660183z interfaceC212660183z = this.mBottomSheetPullUpProcessor;
                if (interfaceC212660183z != null) {
                    this.behavior.A = interfaceC212660183z;
                }
                if (layoutParams == null) {
                    if (view.getLayoutParams() != null) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(view.getLayoutParams());
                        layoutParams3.gravity = 8388693;
                        this.bottomSheetView.addView(view, layoutParams3);
                    } else if (getWindow() != null) {
                        WindowManager.LayoutParams attributes = getWindow().getAttributes();
                        this.bottomSheetView.addView(view, new FrameLayout.LayoutParams(attributes.width, attributes.height, attributes.gravity));
                    } else {
                        this.bottomSheetView.addView(view);
                    }
                } else {
                    this.bottomSheetView.addView(view, layoutParams);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, com.ss.android.ugc.aweme.R.id._1fo_res_0x7f0ab2a4);
                this.outsideView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 839));
                ViewCompat.setAccessibilityDelegate(this.bottomSheetView, new AccessibilityDelegateCompat() { // from class: X.183v
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                        if (this.a.cancelable) {
                            accessibilityNodeInfoCompat.addAction(1048576);
                            accessibilityNodeInfoCompat.setDismissable(true);
                        } else {
                            accessibilityNodeInfoCompat.setDismissable(false);
                        }
                    }

                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                        if (i2 == 1048576) {
                            LiveBottomSheetDialog liveBottomSheetDialog = this.a;
                            if (liveBottomSheetDialog.cancelable) {
                                liveBottomSheetDialog.cancel();
                                return true;
                            }
                        }
                        return super.performAccessibilityAction(view2, i2, bundle);
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.bottomSheetView, new View.OnTouchListener() { // from class: X.183u
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
                removeFitsSystemWindowIfNeed(frameLayout, coordinatorLayout);
                return frameLayout;
            }
            throw new IllegalArgumentException("The view is not associated with LiveBottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
