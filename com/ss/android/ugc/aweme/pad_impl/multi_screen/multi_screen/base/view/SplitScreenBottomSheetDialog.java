package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C109X;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C831800WdL;
import X.C831830WdO;
import X.C831880WdT;
import X.InterfaceC838980Wov;
import X.RunnableC831810WdM;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.SplitScreenBottomSheetDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class SplitScreenBottomSheetDialog extends AppCompatDialog {
    public static final C831830WdO Companion = new C831830WdO();
    public FrameLayout activityContentView;
    public CoordinatorLayout.Behavior<FrameLayout> behavior;
    public FrameLayout bottomSheet;
    public final BottomSheetBehavior.BottomSheetCallback bottomSheetCallback;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public FrameLayout container;
    public boolean dismissWithAnimation;
    public final InterfaceC838980Wov drawerListener;
    public boolean mIsCancelable;
    public int mOrientation;
    public Function1<? super Boolean, Unit> mSplitStatusChangeCallback;
    public Function1<? super Integer, Unit> mStateChangeCalback;
    public final Observer<Configuration> observer;
    public final View.OnLayoutChangeListener onLayoutChangeListener;
    public View outsideTouchView;
    public C831800WdL params;

    public final boolean getDismissWithAnimation() {
        return this.dismissWithAnimation;
    }

    public final boolean getMIsCancelable() {
        return this.mIsCancelable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i, C831800WdL c831800WdL, Function1<? super Boolean, Unit> function1) {
        super(context, C831830WdO.LIZ(context, i));
        Intrinsics.checkNotNullParameter(context, "context");
        Companion.getClass();
        this.mIsCancelable = true;
        this.canceledOnTouchOutside = true;
        this.observer = new AObjectS158S0100000_20(this, 70);
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WdN
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Function1<? super Integer, Unit> function12 = this.LIZ.mStateChangeCalback;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i2));
                }
                if (i2 == 5) {
                    this.LIZ.dismiss();
                }
            }
        };
        this.onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0WdP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 != i9 - i7) {
                    CoordinatorLayout.Behavior<FrameLayout> behavior = this.a.behavior;
                    if (behavior instanceof BottomSheetBehavior) {
                        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout?>");
                        ((BottomSheetBehavior) behavior).setPeekHeight(i10);
                    }
                }
            }
        };
        this.drawerListener = new InterfaceC838980Wov() { // from class: X.0WdR
            @Override // X.InterfaceC838980Wov
            public final void LIZ() {
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerClosed(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                C109X.LIZLLL("SplitScreenBottomSheet", "onDrawerClosed");
                Activity ownerActivity = this.LIZ.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSED, 0, 0, false, 24));
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerSlide(final View drawerView, final float f) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                final SplitScreenBottomSheetDialog splitScreenBottomSheetDialog = this.LIZ;
                C831800WdL c831800WdL2 = splitScreenBottomSheetDialog.params;
                if ((c831800WdL2 != null && c831800WdL2.LIZJ) || (frameLayout = splitScreenBottomSheetDialog.activityContentView) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0WdS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent;
                        int width;
                        ViewGroup.LayoutParams layoutParams;
                        int width2 = drawerView.getWidth();
                        if (width2 == 0) {
                            width2 = drawerView.getLayoutParams().width;
                        }
                        FrameLayout frameLayout2 = splitScreenBottomSheetDialog.activityContentView;
                        View view = null;
                        if (frameLayout2 != null) {
                            parent = frameLayout2.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof ViewGroup) {
                            view = (View) parent;
                        }
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            width = 0;
                        }
                        int i2 = (int) (width - (width2 * f));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDrawerSlide slideOffset=");
                        sb.append(f);
                        sb.append(",drawerView=");
                        sb.append(drawerView.getWidth());
                        sb.append(",width=");
                        sb.append(i2);
                        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
                        FrameLayout frameLayout3 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                            layoutParams.width = i2;
                        }
                        FrameLayout frameLayout4 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout4 != null) {
                            frameLayout4.requestLayout();
                        }
                        if (f == 1.0f) {
                            Activity ownerActivity = splitScreenBottomSheetDialog.getOwnerActivity();
                            if (ownerActivity instanceof FragmentActivity) {
                                C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENED, i2, width2, false, 24));
                            }
                        }
                    }
                });
            }
        };
        this.params = c831800WdL;
        supportRequestWindowFeature(1);
        this.mSplitStatusChangeCallback = function1;
    }

    public SplitScreenBottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.mIsCancelable = true;
        this.canceledOnTouchOutside = true;
        this.observer = new AObjectS158S0100000_20(this, 70);
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WdN
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Function1<? super Integer, Unit> function12 = this.LIZ.mStateChangeCalback;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i2));
                }
                if (i2 == 5) {
                    this.LIZ.dismiss();
                }
            }
        };
        this.onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0WdP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 != i9 - i7) {
                    CoordinatorLayout.Behavior<FrameLayout> behavior = this.a.behavior;
                    if (behavior instanceof BottomSheetBehavior) {
                        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout?>");
                        ((BottomSheetBehavior) behavior).setPeekHeight(i10);
                    }
                }
            }
        };
        this.drawerListener = new InterfaceC838980Wov() { // from class: X.0WdR
            @Override // X.InterfaceC838980Wov
            public final void LIZ() {
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerClosed(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                C109X.LIZLLL("SplitScreenBottomSheet", "onDrawerClosed");
                Activity ownerActivity = this.LIZ.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSED, 0, 0, false, 24));
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerSlide(final View drawerView, final float f) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                final SplitScreenBottomSheetDialog splitScreenBottomSheetDialog = this.LIZ;
                C831800WdL c831800WdL2 = splitScreenBottomSheetDialog.params;
                if ((c831800WdL2 != null && c831800WdL2.LIZJ) || (frameLayout = splitScreenBottomSheetDialog.activityContentView) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0WdS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent;
                        int width;
                        ViewGroup.LayoutParams layoutParams;
                        int width2 = drawerView.getWidth();
                        if (width2 == 0) {
                            width2 = drawerView.getLayoutParams().width;
                        }
                        FrameLayout frameLayout2 = splitScreenBottomSheetDialog.activityContentView;
                        View view = null;
                        if (frameLayout2 != null) {
                            parent = frameLayout2.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof ViewGroup) {
                            view = (View) parent;
                        }
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            width = 0;
                        }
                        int i2 = (int) (width - (width2 * f));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDrawerSlide slideOffset=");
                        sb.append(f);
                        sb.append(",drawerView=");
                        sb.append(drawerView.getWidth());
                        sb.append(",width=");
                        sb.append(i2);
                        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
                        FrameLayout frameLayout3 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                            layoutParams.width = i2;
                        }
                        FrameLayout frameLayout4 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout4 != null) {
                            frameLayout4.requestLayout();
                        }
                        if (f == 1.0f) {
                            Activity ownerActivity = splitScreenBottomSheetDialog.getOwnerActivity();
                            if (ownerActivity instanceof FragmentActivity) {
                                C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENED, i2, width2, false, 24));
                            }
                        }
                    }
                });
            }
        };
        supportRequestWindowFeature(1);
        this.mIsCancelable = z;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSplitStatusChangeCallback = null;
    }

    private final void setWindowSize() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        C109X.LIZLLL("SplitScreenBottomSheet", "cancel");
        checkDismiss();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        checkDismiss();
        C109X.LIZLLL("SplitScreenBottomSheet", "SplitScreenBottomSheetDialog dismiss");
    }

    public final CoordinatorLayout.Behavior<FrameLayout> getBehavior() {
        if (this.behavior == null) {
            ensureContainerAndBehavior();
        }
        CoordinatorLayout.Behavior<FrameLayout> behavior = this.behavior;
        Intrinsics.checkNotNull(behavior);
        return behavior;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C109X.LIZLLL("SplitScreenBottomSheet", "SplitScreenBottomSheetDialog show");
    }

    private final void readDoDismiss() {
        safeDismiss();
        resetActivityContentView();
        Observer<Configuration> observer = this.observer;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C831880WdT.LJFF(context, observer);
    }

    private final void resetActivityContentView() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.activityContentView;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        FrameLayout frameLayout2 = this.activityContentView;
        if (frameLayout2 != null) {
            frameLayout2.requestLayout();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).setPadSplitScreenDialogShowing(false);
    }

    private final void removeDefaultCallback() {
        CoordinatorLayout.Behavior<FrameLayout> behavior = this.behavior;
        if (behavior != null && (behavior instanceof PadMultiScreenBehavior)) {
            Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenBehavior");
            PadMultiScreenBehavior padMultiScreenBehavior = (PadMultiScreenBehavior) behavior;
            InterfaceC838980Wov listener = this.drawerListener;
            padMultiScreenBehavior.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            List<InterfaceC838980Wov> list = padMultiScreenBehavior.g;
            if (list != null) {
                ((ArrayList) list).remove(listener);
            }
        }
    }

    private final void safeDismiss() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity != null) {
            try {
                if (!ownerActivity.isFinishing() && isShowing()) {
                    super.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.spl46", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    private final void checkDismiss() {
        boolean z;
        CoordinatorLayout.Behavior<FrameLayout> behavior = getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            if (this.dismissWithAnimation) {
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                if (bottomSheetBehavior.getState() != 5) {
                    bottomSheetBehavior.setState(5);
                    return;
                }
            }
            readDoDismiss();
            return;
        }
        if (!(behavior instanceof PadMultiScreenBehavior)) {
            return;
        }
        PadMultiScreenBehavior padMultiScreenBehavior = (PadMultiScreenBehavior) behavior;
        int i = padMultiScreenBehavior.f11510t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDismiss state=");
        sb.append(i);
        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
        if (i == 0) {
            readDoDismiss();
            return;
        }
        if (i == 3) {
            return;
        }
        C831800WdL c831800WdL = this.params;
        if (c831800WdL != null) {
            z = c831800WdL.LIZJ;
        } else {
            z = false;
        }
        if (padMultiScreenBehavior.f11510t != 1) {
            return;
        }
        padMultiScreenBehavior.getClass();
        if (padMultiScreenBehavior.d) {
            padMultiScreenBehavior.LJIIL(0.0f);
            padMultiScreenBehavior.f11510t = 0;
        } else if (z) {
            padMultiScreenBehavior.f11510t = 3;
            padMultiScreenBehavior.LJIIIZ(0.0f, padMultiScreenBehavior.a.getMeasuredWidth());
        } else {
            padMultiScreenBehavior.LJIIJJI(false);
            padMultiScreenBehavior.LJIILIIL(0, true);
        }
    }

    private final void ensureContainerAndBehavior() {
        FrameLayout frameLayout;
        if (this.container == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            View viewInflate = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d277d, null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout2 = (FrameLayout) viewInflate;
            this.container = frameLayout2;
            if (frameLayout2 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, com.ss.android.ugc.aweme.R.id.ehu);
            } else {
                frameLayout = null;
            }
            this.bottomSheet = frameLayout;
            if (frameLayout != null) {
                frameLayout.addOnLayoutChangeListener(this.onLayoutChangeListener);
            }
            FragmentActivity fragmentActivityLIZLLL = C831880WdT.LIZLLL(getContext());
            if (fragmentActivityLIZLLL != null) {
                this.activityContentView = (FrameLayout) fragmentActivityLIZLLL.findViewById(R.id.content);
            }
            FrameLayout frameLayout3 = this.container;
            if (frameLayout3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185);
            }
            this.outsideTouchView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        checkOrientation();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        boolean z;
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        CoordinatorLayout.Behavior<FrameLayout> behavior = this.behavior;
        if (behavior != null) {
            if (behavior instanceof BottomSheetBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
                if (((BottomSheetBehavior) behavior).getState() == 5) {
                    CoordinatorLayout.Behavior<FrameLayout> behavior2 = this.behavior;
                    Intrinsics.checkNotNull(behavior2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
                    ((BottomSheetBehavior) behavior2).setState(4);
                }
            } else if (behavior instanceof PadMultiScreenBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenBehavior");
                ((PadMultiScreenBehavior) behavior).LJIIJ(true);
            }
        }
        Function1<? super Boolean, Unit> function1 = this.mSplitStatusChangeCallback;
        if (function1 != null) {
            if (this.mOrientation == 2) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).setPadSplitScreenDialogShowing(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkOrientation() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.SplitScreenBottomSheetDialog.checkOrientation():void");
    }

    public final void setDismissWithAnimation(boolean z) {
        this.dismissWithAnimation = z;
    }

    public final void setMIsCancelable(boolean z) {
        this.mIsCancelable = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mIsCancelable) {
            this.mIsCancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewWrapInBottomSheet = wrapInBottomSheet(0, view, null);
        if (viewWrapInBottomSheet != null) {
            view = viewWrapInBottomSheet;
        }
        super.setContentView(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context) {
        this(context, 0, new C831800WdL(0));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCancelable cancelable=");
        sb.append(z);
        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
        if (this.mIsCancelable != z) {
            this.mIsCancelable = z;
            CoordinatorLayout.Behavior<FrameLayout> behavior = this.behavior;
            if (behavior != null && (behavior instanceof BottomSheetBehavior)) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
                ((BottomSheetBehavior) behavior).setHideable(z);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_SplitScreenBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setWindowAnimations(0);
            setWindowSize();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Observer<Configuration> observer = this.observer;
        LifecycleOwner lifecycleOwnerLJ = C831880WdT.LJ(context);
        Intrinsics.checkNotNullParameter(observer, "observer");
        FragmentActivity fragmentActivityLIZLLL = C831880WdT.LIZLLL(context);
        if (fragmentActivityLIZLLL != null && lifecycleOwnerLJ != null) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                C831880WdT.LIZJ(fragmentActivityLIZLLL).observe(lifecycleOwnerLJ, observer);
            } else {
                MainThreadExecutor.INSTANCE.execute(new RunnableC831810WdM(fragmentActivityLIZLLL, lifecycleOwnerLJ, observer));
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) throws Throwable {
        View viewWrapInBottomSheet = wrapInBottomSheet(i, null, null);
        if (viewWrapInBottomSheet == null) {
            viewWrapInBottomSheet = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, null, false);
        }
        super.setContentView(viewWrapInBottomSheet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, Function1<? super Boolean, Unit> function1) {
        this(context, 0, new C831800WdL(0), function1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i) {
        this(context, i, new C831800WdL(0));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewWrapInBottomSheet = wrapInBottomSheet(0, view, layoutParams);
        if (viewWrapInBottomSheet != null) {
            view = viewWrapInBottomSheet;
        }
        super.setContentView(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i, Function1<? super Boolean, Unit> function1) {
        this(context, i, new C831800WdL(0), function1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ensureContainerAndBehavior();
        FrameLayout frameLayout = this.container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (frameLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, com.ss.android.ugc.aweme.R.id.d2u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        FrameLayout frameLayout2 = this.container;
        if (frameLayout2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, com.ss.android.ugc.aweme.R.id.ehu);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        if (layoutParams == null) {
            viewGroup2.addView(view);
        } else {
            viewGroup2.addView(view, layoutParams);
        }
        View view2 = this.outsideTouchView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3310));
        }
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.05C5
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a.getMIsCancelable()) {
                    info.addAction(1048576);
                    info.setDismissable(true);
                } else {
                    info.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 == 1048576 && this.a.getMIsCancelable()) {
                    this.a.cancel();
                    return true;
                }
                return super.performAccessibilityAction(host, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup2, new View.OnTouchListener() { // from class: X.0WdQ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return true;
            }
        });
        return this.container;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, Function1<? super Boolean, Unit> function1, Function1<? super Integer, Unit> function12) {
        this(context, 0, new C831800WdL(0), function1, function12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i, C831800WdL c831800WdL) {
        super(context, C831830WdO.LIZ(context, i));
        Intrinsics.checkNotNullParameter(context, "context");
        Companion.getClass();
        this.mIsCancelable = true;
        this.canceledOnTouchOutside = true;
        this.observer = new AObjectS158S0100000_20(this, 70);
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WdN
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Function1<? super Integer, Unit> function12 = this.LIZ.mStateChangeCalback;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i2));
                }
                if (i2 == 5) {
                    this.LIZ.dismiss();
                }
            }
        };
        this.onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0WdP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 != i9 - i7) {
                    CoordinatorLayout.Behavior<FrameLayout> behavior = this.a.behavior;
                    if (behavior instanceof BottomSheetBehavior) {
                        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout?>");
                        ((BottomSheetBehavior) behavior).setPeekHeight(i10);
                    }
                }
            }
        };
        this.drawerListener = new InterfaceC838980Wov() { // from class: X.0WdR
            @Override // X.InterfaceC838980Wov
            public final void LIZ() {
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerClosed(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                C109X.LIZLLL("SplitScreenBottomSheet", "onDrawerClosed");
                Activity ownerActivity = this.LIZ.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSED, 0, 0, false, 24));
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerSlide(final View drawerView, final float f) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                final SplitScreenBottomSheetDialog splitScreenBottomSheetDialog = this.LIZ;
                C831800WdL c831800WdL2 = splitScreenBottomSheetDialog.params;
                if ((c831800WdL2 != null && c831800WdL2.LIZJ) || (frameLayout = splitScreenBottomSheetDialog.activityContentView) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0WdS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent;
                        int width;
                        ViewGroup.LayoutParams layoutParams;
                        int width2 = drawerView.getWidth();
                        if (width2 == 0) {
                            width2 = drawerView.getLayoutParams().width;
                        }
                        FrameLayout frameLayout2 = splitScreenBottomSheetDialog.activityContentView;
                        View view = null;
                        if (frameLayout2 != null) {
                            parent = frameLayout2.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof ViewGroup) {
                            view = (View) parent;
                        }
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            width = 0;
                        }
                        int i2 = (int) (width - (width2 * f));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDrawerSlide slideOffset=");
                        sb.append(f);
                        sb.append(",drawerView=");
                        sb.append(drawerView.getWidth());
                        sb.append(",width=");
                        sb.append(i2);
                        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
                        FrameLayout frameLayout3 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                            layoutParams.width = i2;
                        }
                        FrameLayout frameLayout4 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout4 != null) {
                            frameLayout4.requestLayout();
                        }
                        if (f == 1.0f) {
                            Activity ownerActivity = splitScreenBottomSheetDialog.getOwnerActivity();
                            if (ownerActivity instanceof FragmentActivity) {
                                C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENED, i2, width2, false, 24));
                            }
                        }
                    }
                });
            }
        };
        this.params = c831800WdL;
        supportRequestWindowFeature(1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i, Function1<? super Boolean, Unit> function1, Function1<? super Integer, Unit> function12) {
        this(context, i, new C831800WdL(0), function1, function12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitScreenBottomSheetDialog(Context context, int i, C831800WdL c831800WdL, Function1<? super Boolean, Unit> function1, Function1<? super Integer, Unit> function12) {
        super(context, C831830WdO.LIZ(context, i));
        Intrinsics.checkNotNullParameter(context, "context");
        Companion.getClass();
        this.mIsCancelable = true;
        this.canceledOnTouchOutside = true;
        this.observer = new AObjectS158S0100000_20(this, 70);
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WdN
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Function1<? super Integer, Unit> function122 = this.LIZ.mStateChangeCalback;
                if (function122 != null) {
                    function122.invoke(Integer.valueOf(i2));
                }
                if (i2 == 5) {
                    this.LIZ.dismiss();
                }
            }
        };
        this.onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0WdP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 != i9 - i7) {
                    CoordinatorLayout.Behavior<FrameLayout> behavior = this.a.behavior;
                    if (behavior instanceof BottomSheetBehavior) {
                        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout?>");
                        ((BottomSheetBehavior) behavior).setPeekHeight(i10);
                    }
                }
            }
        };
        this.drawerListener = new InterfaceC838980Wov() { // from class: X.0WdR
            @Override // X.InterfaceC838980Wov
            public final void LIZ() {
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerClosed(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                C109X.LIZLLL("SplitScreenBottomSheet", "onDrawerClosed");
                Activity ownerActivity = this.LIZ.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSED, 0, 0, false, 24));
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC838980Wov
            public final void onDrawerSlide(final View drawerView, final float f) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                final SplitScreenBottomSheetDialog splitScreenBottomSheetDialog = this.LIZ;
                C831800WdL c831800WdL2 = splitScreenBottomSheetDialog.params;
                if ((c831800WdL2 != null && c831800WdL2.LIZJ) || (frameLayout = splitScreenBottomSheetDialog.activityContentView) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0WdS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent;
                        int width;
                        ViewGroup.LayoutParams layoutParams;
                        int width2 = drawerView.getWidth();
                        if (width2 == 0) {
                            width2 = drawerView.getLayoutParams().width;
                        }
                        FrameLayout frameLayout2 = splitScreenBottomSheetDialog.activityContentView;
                        View view = null;
                        if (frameLayout2 != null) {
                            parent = frameLayout2.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof ViewGroup) {
                            view = (View) parent;
                        }
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            width = 0;
                        }
                        int i2 = (int) (width - (width2 * f));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDrawerSlide slideOffset=");
                        sb.append(f);
                        sb.append(",drawerView=");
                        sb.append(drawerView.getWidth());
                        sb.append(",width=");
                        sb.append(i2);
                        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
                        FrameLayout frameLayout3 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                            layoutParams.width = i2;
                        }
                        FrameLayout frameLayout4 = splitScreenBottomSheetDialog.activityContentView;
                        if (frameLayout4 != null) {
                            frameLayout4.requestLayout();
                        }
                        if (f == 1.0f) {
                            Activity ownerActivity = splitScreenBottomSheetDialog.getOwnerActivity();
                            if (ownerActivity instanceof FragmentActivity) {
                                C2265841Dff.LIZIZ((FragmentActivity) ownerActivity, new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENED, i2, width2, false, 24));
                            }
                        }
                    }
                });
            }
        };
        this.params = c831800WdL;
        supportRequestWindowFeature(1);
        this.mSplitStatusChangeCallback = function1;
        this.mStateChangeCalback = function12;
    }
}
