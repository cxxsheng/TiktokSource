package com.bytedance.android.livesdk.pannel;

import X.AnonymousClass1845;
import X.AnonymousClass1847;
import X.AnonymousClass1848;
import X.AnonymousClass1849;
import X.C0B9F;
import X.C184A;
import X.C184D;
import X.C184F;
import X.C937180aO1;
import X.C937190aO2;
import X.InterfaceC212646183l;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.pannel.CloseType;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public class SheetBaseDialog extends AppCompatDialog {
    public static final C184A Companion = new Object() { // from class: X.184A
    };
    public boolean applyCommonUI;
    public SheetBaseBehavior<?> behavior;
    public RadiusLayout bottomSheetView;
    public C184D cancelConfirm;
    public boolean cancelable;
    public boolean disableTouchOutsideA11yFocus;
    public boolean isLandscape;
    public boolean isPad;
    public C184F mBottomSheetPullUpProcessor;
    public AnonymousClass1849 mBottomSheetSlideProcessor;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;
    public AnonymousClass1845 mDialogUIParam;
    public boolean mEnablePullUp;
    public Animator mExitAnimator;
    public InterfaceC212646183l mLiveBottomSheetOutsideListener;
    public final AnonymousClass1847 mSheetCallback;
    public AnonymousClass1847 mStateCallback;
    public View mTargetExitAnimationView;
    public boolean popupEnable;
    public View touchOutsideView;
    public final boolean transStatusBar;
    public int webViewCollapsedHeight;

    public void onViewCreated(View view) {
    }

    public final boolean getApplyCommonUI() {
        return this.applyCommonUI;
    }

    public final C184D getCancelConfirm() {
        return this.cancelConfirm;
    }

    public boolean getPopupEnable() {
        return this.popupEnable;
    }

    public final boolean isLandscape() {
        return this.isLandscape;
    }

    public final boolean isPad() {
        return this.isPad;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        cancelWithCloseType(CloseType.SystemBack);
    }

    private final boolean shouldTransStatusBar() {
        if (!this.isPad && !this.transStatusBar) {
            return false;
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            animator.removeAllListeners();
            Animator animator2 = this.mExitAnimator;
            if (animator2 == null) {
                Intrinsics.throwNpe();
            }
            animator2.cancel();
            this.mExitAnimator = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_pannel_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.setState(3);
            if (this.mEnablePullUp) {
                SheetBaseBehavior<?> sheetBaseBehavior2 = this.behavior;
                if (sheetBaseBehavior2 == null) {
                    Intrinsics.throwNpe();
                }
                sheetBaseBehavior2.setState(4);
            }
        }
    }

    private final void adjustStatusBar() {
        if (shouldTransStatusBar()) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setStatusBarColor(0);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window4, 1024);
            }
        }
    }

    private final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "getContext().obtainStyle…ndowCloseOnTouchOutside))");
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            C184D c184d = this.cancelConfirm;
            if (c184d != null) {
                c184d.LIZ(new ALambdaS874S0100000_43(this, 94));
                return;
            } else {
                super.cancel();
                return;
            }
        }
        InterfaceC212646183l interfaceC212646183l = this.mLiveBottomSheetOutsideListener;
        if (interfaceC212646183l == null) {
            return;
        }
        interfaceC212646183l.LIZ(false);
        InterfaceC212646183l interfaceC212646183l2 = this.mLiveBottomSheetOutsideListener;
        if (interfaceC212646183l2 == null) {
            Intrinsics.throwNpe();
        }
        interfaceC212646183l2.LIZIZ(false, CloseType.UnKnown);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animator animator = this.mExitAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                return;
            }
            Animator animator2 = this.mExitAnimator;
            if (animator2 == null) {
                Intrinsics.throwNpe();
            }
            TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.1841
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator3) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator3) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator3) {
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator3) {
                    View view = this.a.mTargetExitAnimationView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                }
            });
            Animator animator3 = this.mExitAnimator;
            if (animator3 == null) {
                Intrinsics.throwNpe();
            }
            animator3.start();
            return;
        }
        super.dismiss();
    }

    public final void setCancelConfirm(C184D c184d) {
        this.cancelConfirm = c184d;
    }

    public final void setLandscape(boolean z) {
        this.isLandscape = z;
    }

    public final void setLiveBottomSheetOutsideListener(InterfaceC212646183l interfaceC212646183l) {
        this.mLiveBottomSheetOutsideListener = interfaceC212646183l;
    }

    public final void setPad(boolean z) {
        this.isPad = z;
    }

    public void setPopupEnable(boolean z) {
        this.popupEnable = z;
    }

    public final void setStateCallback(AnonymousClass1847 anonymousClass1847) {
        this.mStateCallback = anonymousClass1847;
    }

    public final void setUIParams(AnonymousClass1845 anonymousClass1845) {
        this.mDialogUIParam = anonymousClass1845;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        adjustStatusBar();
    }

    public final void setHideAble(boolean z) {
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.a = z;
        }
    }

    public final void setPeekHeight(int i) {
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.setPeekHeight(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_pannel_SheetBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    public final void setApplyCommonUI(boolean z) {
        this.applyCommonUI = z;
        if (z) {
            applyDialogUI(this.bottomSheetView);
        }
    }

    public final void setBottomSheetPullUpProcessor(final C184F c184f) {
        this.mBottomSheetPullUpProcessor = new C184F() { // from class: X.184E
            @Override // X.C184F
            public final boolean LIZIZ() {
                return c184f.LIZIZ();
            }

            @Override // X.C184F
            public final boolean LJ() {
                return c184f.LJ();
            }

            @Override // X.C184F
            public final boolean LIZ() {
                if (c184f.LIZ() && this.LIZ.getPopupEnable()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184F
            public final boolean LIZJ() {
                if (c184f.LIZ() && c184f.LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184F
            public final boolean LIZLLL() {
                if (c184f.LIZ() && c184f.LIZLLL()) {
                    return true;
                }
                return false;
            }

            @Override // X.C184F
            public final boolean inIgnoreArea(MotionEvent motionEvent) {
                return c184f.inIgnoreArea(motionEvent);
            }
        };
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.e = this.mBottomSheetPullUpProcessor;
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
            if (sheetBaseBehavior != null) {
                sheetBaseBehavior.a = z;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    public final void setSheetSlideProcessor(final AnonymousClass1849 anonymousClass1849) {
        this.mBottomSheetSlideProcessor = new AnonymousClass1849() { // from class: X.1844
            @Override // X.AnonymousClass1849
            public final boolean LIZIZ() {
                if (!anonymousClass1849.LIZIZ() && this.LIZ.getPopupEnable() && !this.LIZ.isPad()) {
                    return false;
                }
                return true;
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZ(int i) {
                return anonymousClass1849.LIZ(i);
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZJ(MotionEvent motionEvent) {
                return anonymousClass1849.LIZJ(motionEvent);
            }
        };
        SheetBaseBehavior<?> sheetBaseBehavior = this.behavior;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.d = this.mBottomSheetSlideProcessor;
        }
    }

    public final void disableTouchOutsizeA11yFocus(boolean z) {
        this.disableTouchOutsideA11yFocus = z;
        View view = this.touchOutsideView;
        if (view != null) {
            if (z) {
                view.setFocusable(false);
                view.setImportantForAccessibility(2);
            } else {
                view.setFocusable(true);
                view.setImportantForAccessibility(1);
            }
        }
    }

    private final void applyDialogUI(ViewGroup viewGroup) {
        AnonymousClass1845 anonymousClass1845;
        if (this.applyCommonUI && (anonymousClass1845 = this.mDialogUIParam) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(anonymousClass1845.LIZ);
            float f = anonymousClass1845.LIZIZ;
            gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
            if (viewGroup != null) {
                viewGroup.setBackground(gradientDrawable);
            }
        }
    }

    public final void cancelWithCloseType(CloseType closeType) {
        if (this.cancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            C184D c184d = this.cancelConfirm;
            if (c184d != null) {
                c184d.LIZ(new ALambdaS874S0100000_43(this, 95));
                return;
            } else {
                super.cancel();
                return;
            }
        }
        InterfaceC212646183l interfaceC212646183l = this.mLiveBottomSheetOutsideListener;
        if (interfaceC212646183l != null) {
            interfaceC212646183l.LIZ(false);
        }
        InterfaceC212646183l interfaceC212646183l2 = this.mLiveBottomSheetOutsideListener;
        if (interfaceC212646183l2 == null || closeType == null) {
            return;
        }
        interfaceC212646183l2.LIZIZ(shouldWindowCloseOnTouchOutside(), closeType);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mLiveBottomSheetOutsideListener != null && 1 == motionEvent.getAction()) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "getContext()");
            if (isOutOfBounds(context, motionEvent)) {
                InterfaceC212646183l interfaceC212646183l = this.mLiveBottomSheetOutsideListener;
                if (interfaceC212646183l == null) {
                    Intrinsics.throwNpe();
                }
                interfaceC212646183l.LIZ(shouldWindowCloseOnTouchOutside());
                InterfaceC212646183l interfaceC212646183l2 = this.mLiveBottomSheetOutsideListener;
                if (interfaceC212646183l2 == null) {
                    Intrinsics.throwNpe();
                }
                interfaceC212646183l2.LIZIZ(shouldWindowCloseOnTouchOutside(), CloseType.MaskClick);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
        View view = this.touchOutsideView;
        if (view != null) {
            if (z && !this.disableTouchOutsideA11yFocus) {
                view.setImportantForAccessibility(1);
                view.setFocusable(true);
            } else {
                view.setImportantForAccessibility(2);
                view.setFocusable(false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public void injectExitAnimator(Animator animator, View view) {
        this.mExitAnimator = animator;
        this.mTargetExitAnimationView = view;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    private final boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int i;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
        int scaledWindowTouchSlop = viewConfiguration.getScaledWindowTouchSlop();
        if (getWindow() == null || (window = getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || x < (i = -scaledWindowTouchSlop) || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }

    public final void setEnablePullUp(boolean z, int i, int i2) {
        this.mEnablePullUp = z;
        if (i2 > 0) {
            this.webViewCollapsedHeight = (int) C0B9F.LIZ(i - i2, getContext());
        }
    }

    private final View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View container;
        if (this.isPad) {
            container = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d4176, null);
        } else if (this.isLandscape) {
            container = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d4175, null);
        } else {
            container = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d4174, null);
        }
        CoordinatorLayout coordinator = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, com.ss.android.ugc.aweme.R.id._0_f_res_0x7f0ab133);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, coordinator, false);
        }
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinator, com.ss.android.ugc.aweme.R.id._0_p_res_0x7f0ab13d);
        this.bottomSheetView = radiusLayout;
        if (this.isPad) {
            if (radiusLayout != null) {
                radiusLayout.setRoundDp(8);
            }
            RadiusLayout radiusLayout2 = this.bottomSheetView;
            if (radiusLayout2 != null) {
                radiusLayout2.setMaxHeight((int) C0B9F.LIZ(700, getContext()));
            }
        }
        RadiusLayout radiusLayout3 = this.bottomSheetView;
        if (radiusLayout3 == null) {
            Intrinsics.throwNpe();
        }
        ViewGroup.LayoutParams layoutParams2 = radiusLayout3.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
            if (behavior instanceof SheetBaseBehavior) {
                SheetBaseBehavior<?> sheetBaseBehavior = (SheetBaseBehavior) behavior;
                this.behavior = sheetBaseBehavior;
                if (sheetBaseBehavior == null) {
                    Intrinsics.throwNpe();
                }
                sheetBaseBehavior.b = this.mSheetCallback;
                SheetBaseBehavior<?> sheetBaseBehavior2 = this.behavior;
                if (sheetBaseBehavior2 == null) {
                    Intrinsics.throwNpe();
                }
                sheetBaseBehavior2.a = this.cancelable;
                if (this.mEnablePullUp) {
                    SheetBaseBehavior<?> sheetBaseBehavior3 = this.behavior;
                    if (sheetBaseBehavior3 == null) {
                        Intrinsics.throwNpe();
                    }
                    sheetBaseBehavior3.setPeekHeight(this.webViewCollapsedHeight);
                    SheetBaseBehavior<?> sheetBaseBehavior4 = this.behavior;
                    if (sheetBaseBehavior4 == null) {
                        Intrinsics.throwNpe();
                    }
                    sheetBaseBehavior4.c = false;
                } else {
                    SheetBaseBehavior<?> sheetBaseBehavior5 = this.behavior;
                    if (sheetBaseBehavior5 == null) {
                        Intrinsics.throwNpe();
                    }
                    sheetBaseBehavior5.c = true;
                }
                SheetBaseBehavior<?> sheetBaseBehavior6 = this.behavior;
                if (sheetBaseBehavior6 == null) {
                    Intrinsics.throwNpe();
                }
                sheetBaseBehavior6.d = this.mBottomSheetSlideProcessor;
                SheetBaseBehavior<?> sheetBaseBehavior7 = this.behavior;
                if (sheetBaseBehavior7 == null) {
                    Intrinsics.throwNpe();
                }
                sheetBaseBehavior7.e = this.mBottomSheetPullUpProcessor;
                if (layoutParams == null) {
                    if (view == null) {
                        Intrinsics.throwNpe();
                    }
                    if (view.getLayoutParams() != null) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(view.getLayoutParams());
                        layoutParams3.gravity = 8388693;
                        RadiusLayout radiusLayout4 = this.bottomSheetView;
                        if (radiusLayout4 == null) {
                            Intrinsics.throwNpe();
                        }
                        radiusLayout4.addView(view, layoutParams3);
                    } else {
                        Window window = getWindow();
                        if (window != null) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            Intrinsics.checkExpressionValueIsNotNull(attributes, "it.attributes");
                            RadiusLayout radiusLayout5 = this.bottomSheetView;
                            if (radiusLayout5 == null) {
                                Intrinsics.throwNpe();
                            }
                            radiusLayout5.addView(view, new FrameLayout.LayoutParams(attributes.width, attributes.height, attributes.gravity));
                        } else {
                            RadiusLayout radiusLayout6 = this.bottomSheetView;
                            if (radiusLayout6 == null) {
                                Intrinsics.throwNpe();
                            }
                            radiusLayout6.addView(view);
                        }
                    }
                } else {
                    RadiusLayout radiusLayout7 = this.bottomSheetView;
                    if (radiusLayout7 == null) {
                        Intrinsics.throwNpe();
                    }
                    radiusLayout7.addView(view, layoutParams);
                }
                onViewCreated(this.bottomSheetView);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinator, com.ss.android.ugc.aweme.R.id._1fo_res_0x7f0ab2a4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 822));
                this.touchOutsideView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                RadiusLayout radiusLayout8 = this.bottomSheetView;
                if (radiusLayout8 == null) {
                    Intrinsics.throwNpe();
                }
                ViewCompat.setAccessibilityDelegate(radiusLayout8, new AccessibilityDelegateCompat() { // from class: X.1840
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
                            SheetBaseDialog sheetBaseDialog = this.a;
                            if (sheetBaseDialog.cancelable) {
                                sheetBaseDialog.cancel();
                                return true;
                            }
                        }
                        return super.performAccessibilityAction(view2, i2, bundle);
                    }
                });
                RadiusLayout radiusLayout9 = this.bottomSheetView;
                if (radiusLayout9 == null) {
                    Intrinsics.throwNpe();
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(radiusLayout9, new View.OnTouchListener() { // from class: X.184B
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
                if (shouldTransStatusBar()) {
                    Intrinsics.checkExpressionValueIsNotNull(container, "container");
                    container.setFitsSystemWindows(false);
                    Intrinsics.checkExpressionValueIsNotNull(coordinator, "coordinator");
                    coordinator.setFitsSystemWindows(false);
                    RadiusLayout radiusLayout10 = this.bottomSheetView;
                    if (radiusLayout10 != null) {
                        radiusLayout10.setFitsSystemWindows(false);
                    }
                }
                Intrinsics.checkExpressionValueIsNotNull(container, "container");
                return container;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SheetBaseDialog(Context context, boolean z, boolean z2, boolean z3) {
        int i;
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.TRUE;
        Gson gson = C937190aO2.LIZ;
        Object objLJ = C937180aO1.LJ("live_panel_enable_appcompattheme", cls, bool, false);
        Intrinsics.checkExpressionValueIsNotNull(objLJ, "SettingUtil.getValue(\"\",…oolean::class.java, true)");
        if (((Boolean) objLJ).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context = ");
            sb.append(context.getClass().getSimpleName());
            sb.append(" live_panel_enable_appcompattheme = true");
            StringBuilderCache.release(sb);
            if (z2) {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c67;
            } else if (z) {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c6a;
            } else {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c65;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new theme context = ");
            sb2.append(context.getClass().getSimpleName());
            sb2.append(" live_panel_enable_appcompattheme = false");
            StringBuilderCache.release(sb2);
            if (z2) {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c68;
            } else if (z) {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c6b;
            } else {
                i = com.ss.android.ugc.aweme.R.style.__res_0x7f120c66;
            }
        }
        super(context, i);
        this.isLandscape = z;
        this.isPad = z2;
        this.transStatusBar = z3;
        this.cancelable = true;
        this.popupEnable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetSlideProcessor = new AnonymousClass1849() { // from class: X.1843
            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZ(int i2) {
                return true;
            }

            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZJ(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZIZ() {
                if (this.LIZ.getPopupEnable() && !this.LIZ.isPad()) {
                    return false;
                }
                return true;
            }
        };
        this.mBottomSheetPullUpProcessor = new C184F() { // from class: X.1846
            @Override // X.C184F
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184F
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean inIgnoreArea(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZ() {
                return !this.LIZ.getPopupEnable();
            }
        };
        this.webViewCollapsedHeight = (int) C0B9F.LIZ(484, context);
        AnonymousClass1845.LIZJ.getClass();
        AnonymousClass1848 anonymousClass1848 = new AnonymousClass1848();
        anonymousClass1848.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f061e86);
        anonymousClass1848.LIZIZ = (int) C0B9F.LIZ(8, context);
        this.mDialogUIParam = new AnonymousClass1845(anonymousClass1848.LIZ, anonymousClass1848.LIZIZ);
        this.mSheetCallback = new AnonymousClass1847() { // from class: X.1842
            @Override // X.AnonymousClass1847
            public final void LIZ(View view, float f) {
                AnonymousClass1847 anonymousClass1847 = this.LIZ.mStateCallback;
                if (anonymousClass1847 != null) {
                    anonymousClass1847.LIZ(view, f);
                }
            }

            @Override // X.AnonymousClass1847
            public final void onStateChanged(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancelWithCloseType(CloseType.PullDown);
                }
                AnonymousClass1847 anonymousClass1847 = this.LIZ.mStateCallback;
                if (anonymousClass1847 != null) {
                    anonymousClass1847.onStateChanged(view, i2);
                }
            }
        };
    }
}
