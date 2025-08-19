package com.ss.android.ugc.aweme.base.widget.bottomsheet.core;

import X.AbstractC1228950hyc;
import X.C0WFW;
import X.C1254720ieB;
import X.C1ESG;
import X.C1ESH;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1227100hvd;
import X.InterfaceC1342330kvU;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS727S0100000_48;
import Y.ADListenerS728S0100000_49;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes46.dex */
public class BottomSheetPanelDialog extends AppCompatDialog implements InterfaceC1342330kvU {
    public static final C1ESH Companion = new Object() { // from class: X.1ESH
    };
    public final InterfaceC1227100hvd animateInterpolatorFactory;
    public BottomSheetPanelBehavior<View> behavior;
    public FrameLayout bottomSheetView;
    public FrameLayout bottomView;
    public boolean cancelEnable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public String closeType;
    public final BottomSheetConfigure configure;
    public FrameLayout customizeContentView;
    public View headerContainer;
    public FrameLayout headerView;
    public View ivClose;
    public final List<DialogInterface.OnDismissListener> onDismissListenerList;
    public final List<DialogInterface.OnShowListener> onShowListenerList;
    public final List<C1ESG> stateChangeListeners;
    public View topIndicator;

    public int getBottomSheetLayoutRes() {
        return R.layout.__res_0x7f0d1efb;
    }

    @Override // X.InterfaceC1342330kvU
    public BottomSheetConfigure bottomSheetConfig() {
        return this.configure;
    }

    public final BottomSheetPanelBehavior<View> getBehavior() {
        return this.behavior;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.closeType = "system_gesture";
        super.onBackPressed();
    }

    @Override // X.InterfaceC1342330kvU
    public FrameLayout bottomView() {
        FrameLayout frameLayout = this.bottomView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomView");
            return null;
        }
        return frameLayout;
    }

    public FrameLayout contentView() {
        FrameLayout frameLayout = this.bottomSheetView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            return null;
        }
        return frameLayout;
    }

    public FrameLayout headerView() {
        FrameLayout frameLayout = this.headerView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            return null;
        }
        return frameLayout;
    }

    private final void registerInnerListener() {
        addOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1ESC
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i;
                BottomSheetPanelBehavior<View> behavior = this.a.getBehavior();
                if (behavior != null) {
                    if (this.a.configure.getMode() == 0) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    behavior.setState(i);
                }
                Iterator<T> it = this.a.stateChangeListeners.iterator();
                while (it.hasNext()) {
                    ((C1ESG) it.next()).onShow();
                }
            }
        });
        addOnDismissListener(new ADListenerS728S0100000_49(this, 0));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (this.configure.getDismissWithAction()) {
            BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = this.behavior;
            if (bottomSheetPanelBehavior != null) {
                if (bottomSheetPanelBehavior.i != 5) {
                    bottomSheetPanelBehavior.setState(5);
                    return;
                }
            } else {
                return;
            }
        }
        super.cancel();
    }

    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    public final void setBehavior(BottomSheetPanelBehavior<View> bottomSheetPanelBehavior) {
        this.behavior = bottomSheetPanelBehavior;
    }

    @Override // X.InterfaceC1342330kvU
    public void addBottomSheetStateChangedListener(C1ESG iBottomSheetStateChangeListener) {
        Intrinsics.checkNotNullParameter(iBottomSheetStateChangeListener, "iBottomSheetStateChangeListener");
        this.stateChangeListeners.add(iBottomSheetStateChangeListener);
    }

    public final void removeOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        TypeIntrinsics.asMutableCollection(this.onDismissListenerList).remove(onDismissListener);
    }

    public final void removeOnShowListener(DialogInterface.OnShowListener onShowListener) {
        TypeIntrinsics.asMutableCollection(this.onShowListenerList).remove(onShowListener);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.cancelEnable = z;
        BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = this.behavior;
        if (bottomSheetPanelBehavior != null) {
            bottomSheetPanelBehavior.setHideable(z);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        setCancelable(z);
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    @Override // android.app.Dialog
    @Deprecated(message = "it will clear the inner onDismiss observer,so pay attention when use it", replaceWith = @ReplaceWith(expression = "addOnShowListener", imports = {}))
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListenerList.clear();
        addOnDismissListener(onDismissListener);
    }

    @Override // android.app.Dialog
    @Deprecated(message = "it will clear the inner onShow observer,so pay attention when use it", replaceWith = @ReplaceWith(expression = "addOnShowListener", imports = {}))
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListenerList.clear();
        addOnShowListener(onShowListener);
    }

    public final void addOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && (!this.onDismissListenerList.contains(onDismissListener))) {
            this.onDismissListenerList.add(onDismissListener);
        }
    }

    public final void addOnShowListener(DialogInterface.OnShowListener onShowListener) {
        if (onShowListener != null && (!this.onShowListenerList.contains(onShowListener))) {
            this.onShowListenerList.add(onShowListener);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            if (this.configure.isBackgroundDimEnable()) {
                window.setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061793)));
            }
        }
        registerInnerListener();
        super.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Cco
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Iterator<T> it = this.a.onShowListenerList.iterator();
                while (it.hasNext()) {
                    ((DialogInterface.OnShowListener) it.next()).onShow(dialogInterface);
                }
            }
        });
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_bottomsheet_core_BottomSheetPanelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS727S0100000_48(this, 3));
    }

    @Override // X.InterfaceC1342330kvU
    public void setBottomSheetExpandable(boolean z) {
        BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = this.behavior;
        if (bottomSheetPanelBehavior != null) {
            bottomSheetPanelBehavior.w = z;
        }
        int screenHeight = (int) (ScreenUtils.getScreenHeight(getContext()) * this.configure.getPeekHeightRatio());
        FrameLayout frameLayout = null;
        if (z) {
            FrameLayout frameLayout2 = this.bottomSheetView;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.getLayoutParams().height = -1;
            BottomSheetPanelBehavior<View> bottomSheetPanelBehavior2 = this.behavior;
            if (bottomSheetPanelBehavior2 != null && bottomSheetPanelBehavior2.i != 3) {
                bottomSheetPanelBehavior2.setPeekHeight(screenHeight);
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = this.bottomSheetView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            frameLayout3 = null;
        }
        if (frameLayout3.getLayoutParams().height > screenHeight) {
            return;
        }
        FrameLayout frameLayout4 = this.bottomSheetView;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
        } else {
            frameLayout = frameLayout4;
        }
        frameLayout.getLayoutParams().height = screenHeight;
        BottomSheetPanelBehavior<View> bottomSheetPanelBehavior3 = this.behavior;
        if (bottomSheetPanelBehavior3 == null || bottomSheetPanelBehavior3.i == 3) {
            return;
        }
        bottomSheetPanelBehavior3.setPeekHeight(screenHeight);
    }

    @Override // X.InterfaceC1342330kvU
    public void setBottomViewEnable(boolean z) {
        int i;
        FrameLayout frameLayout = this.bottomView;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomView");
            frameLayout = null;
        }
        int iDp2px = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        FrameLayout frameLayout3 = this.customizeContentView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customizeContentView");
            frameLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            iDp2px = UnitUtils.dp2px(94.0d);
        }
        marginLayoutParams.bottomMargin = iDp2px;
        FrameLayout frameLayout4 = this.customizeContentView;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customizeContentView");
        } else {
            frameLayout2 = frameLayout4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
    }

    public final void updateCloseBarState(float f) {
        int peekHeight;
        if (this.configure.getHeaderViewEnable() && f >= 0.0f) {
            BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = this.behavior;
            if (bottomSheetPanelBehavior != null) {
                peekHeight = bottomSheetPanelBehavior.getPeekHeight();
            } else {
                peekHeight = 0;
            }
            View view = null;
            if (peekHeight <= 0) {
                View view2 = this.ivClose;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                    view2 = null;
                }
                if (view2.getAlpha() == 1.0f) {
                    return;
                }
            }
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 28 + (24 * f));
            View view3 = this.headerContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
                view3 = null;
            }
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            layoutParams.height = iDip2Px;
            View view4 = this.headerContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
                view4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
            View view5 = this.ivClose;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                view5 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 4 * f);
            View view6 = this.ivClose;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                view6 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams);
            View view7 = this.ivClose;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                view7 = null;
            }
            view7.setAlpha(f);
            View view8 = this.topIndicator;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topIndicator");
            } else {
                view = view8;
            }
            view.setAlpha(1 - f);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_bottomsheet_core_BottomSheetPanelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(AppCompatDialog appCompatDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_bottomsheet_core_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(appCompatDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_bottomsheet_core_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(AppCompatDialog appCompatDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.bot2.co.BottomSheetPanelDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_bottomsheet_core_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    private final View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        FrameLayout frameLayout = null;
        View viewInflate = View.inflate(getContext(), getBottomSheetLayoutRes(), null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.bottomView = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.headerContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.topIndicator = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.headerView = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.ivClose = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS42S0100000_4(this, 146));
        boolean z = false;
        if (this.configure.getHeaderViewEnable()) {
            View view2 = this.ivClose;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                view2 = null;
            }
            view2.setVisibility(0);
            FrameLayout frameLayout2 = this.headerView;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                frameLayout2 = null;
            }
            frameLayout2.setVisibility(0);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxp);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fxo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.bottomSheetView = frameLayout3;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            frameLayout3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.fxq);
        FrameLayout frameLayout4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
        if (layoutParams == null) {
            frameLayout4.addView(view);
        } else {
            frameLayout4.addView(view, layoutParams);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "apply(...)");
        this.customizeContentView = frameLayout4;
        FrameLayout view3 = this.bottomSheetView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view3 = null;
        }
        Intrinsics.checkNotNullParameter(view3, "view");
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
            if (behavior instanceof BottomSheetPanelBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior<V of com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior.Companion.from>");
                BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = (BottomSheetPanelBehavior) behavior;
                InterfaceC1227100hvd factory = this.animateInterpolatorFactory;
                bottomSheetPanelBehavior.getClass();
                Intrinsics.checkNotNullParameter(factory, "factory");
                bottomSheetPanelBehavior.B = factory;
                bottomSheetPanelBehavior.LJFF(new AbstractC1228950hyc() { // from class: X.1ESA
                    @Override // X.AbstractC1228950hyc
                    public final void LIZ(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        this.a.updateCloseBarState(f);
                        Iterator<T> it = this.a.stateChangeListeners.iterator();
                        while (it.hasNext()) {
                            ((C1ESG) it.next()).LIZLLL(f);
                        }
                    }

                    @Override // X.AbstractC1228950hyc
                    public final void LIZIZ(View bottomSheet, int i2) {
                        BottomSheetPanelBehavior<View> behavior2;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    this.a.cancel();
                                    return;
                                }
                                return;
                            }
                            BottomSheetPanelBehavior<View> behavior3 = this.a.getBehavior();
                            if (behavior3 != null && behavior3.getPeekHeight() == 0) {
                                BottomSheetPanelDialog bottomSheetPanelDialog = this.a;
                                bottomSheetPanelDialog.closeType = "slide_down";
                                bottomSheetPanelDialog.cancel();
                            }
                            Iterator<T> it = this.a.stateChangeListeners.iterator();
                            while (it.hasNext()) {
                                ((C1ESG) it.next()).LIZIZ();
                            }
                            return;
                        }
                        this.a.updateCloseBarState(1.0f);
                        if (this.a.configure.getMode() != 2 && (behavior2 = this.a.getBehavior()) != null) {
                            behavior2.setPeekHeight(0);
                        }
                        Iterator<T> it2 = this.a.stateChangeListeners.iterator();
                        while (it2.hasNext()) {
                            ((C1ESG) it2.next()).LIZ();
                        }
                    }
                });
                bottomSheetPanelBehavior.setHideable(this.configure.getCancelable());
                bottomSheetPanelBehavior.setState(5);
                this.behavior = bottomSheetPanelBehavior;
                if (this.configure.getMode() != 0) {
                    z = true;
                }
                setBottomSheetExpandable(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fxw), new ACListenerS42S0100000_4(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                FrameLayout frameLayout5 = this.bottomSheetView;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                    frameLayout5 = null;
                }
                ViewCompat.setAccessibilityDelegate(frameLayout5, new AccessibilityDelegateCompat() { // from class: X.1ESE
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        if (this.a.cancelEnable) {
                            info.addAction(1048576);
                            info.setDismissable(true);
                        } else {
                            info.setDismissable(false);
                        }
                    }

                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        if (i2 == 1048576) {
                            BottomSheetPanelDialog bottomSheetPanelDialog = this.a;
                            if (bottomSheetPanelDialog.cancelEnable) {
                                bottomSheetPanelDialog.cancel();
                                return true;
                            }
                        }
                        return super.performAccessibilityAction(host, i2, bundle);
                    }
                });
                FrameLayout frameLayout6 = this.bottomSheetView;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                } else {
                    frameLayout = frameLayout6;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.1ESI
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view4, MotionEvent motionEvent) {
                        return true;
                    }
                });
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public BottomSheetPanelDialog(Context context, int i, BottomSheetConfigure configure, InterfaceC1227100hvd animateInterpolatorFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(animateInterpolatorFactory, "animateInterpolatorFactory");
        Companion.getClass();
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true)) {
                i = typedValue.resourceId;
            } else {
                i = R.style.Theme_Design_Light_BottomSheetDialog;
            }
        }
        super(context, i);
        this.configure = configure;
        this.animateInterpolatorFactory = animateInterpolatorFactory;
        this.cancelEnable = configure.getCancelable();
        this.canceledOnTouchOutside = true;
        this.onShowListenerList = new ArrayList();
        this.onDismissListenerList = new ArrayList();
        this.stateChangeListeners = new ArrayList();
        this.closeType = "";
        supportRequestWindowFeature(1);
    }
}
