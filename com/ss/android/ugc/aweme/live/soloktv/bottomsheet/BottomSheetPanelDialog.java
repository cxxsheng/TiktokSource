package com.ss.android.ugc.aweme.live.soloktv.bottomsheet;

import X.AbstractC1228950hyc;
import X.C071K;
import X.C0WFW;
import X.C1043303vo;
import X.C1254720ieB;
import X.C1ESG;
import X.C1ESK;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1228890hyW;
import X.InterfaceC1342440kvf;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS727S0100000_48;
import Y.ADListenerS728S0100000_49;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetConfigure;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelBehavior;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes46.dex */
public final class BottomSheetPanelDialog extends AppCompatDialog implements InterfaceC1342440kvf {
    public static final C1ESK Companion = new Object() { // from class: X.1ESK
    };
    public final InterfaceC1228890hyW animateInterpolatorFactory;
    public BottomSheetPanelBehavior<View> behavior;
    public FrameLayout bottomSheetView;
    public boolean cancelEnable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public String closeType;
    public final BottomSheetConfigure configure;
    public FrameLayout customizeContentView;
    public View divideLine;
    public View headerContainer;
    public FrameLayout headerView;
    public final float infoAreaMaxCornerRadius;
    public boolean isFirstShowDialog;
    public ImageView ivClose;
    public final CopyOnWriteArrayList<DialogInterface.OnDismissListener> onDismissListenerList;
    public final List<DialogInterface.OnShowListener> onShowListenerList;
    public final float[][] radiusArrayPool;
    public final Lazy recordView$delegate;
    public final Long songId;
    public final List<C1ESG> stateChangeListeners;
    public View topIndicator;

    private final int keyOfFloat(float f) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= 1.0f) {
            return 100;
        }
        return (int) (f * 100);
    }

    public int getBottomSheetLayoutRes() {
        return R.layout.__res_0x7f0d3573;
    }

    @Override // X.InterfaceC1342440kvf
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

    private final C1043303vo getRecordView() {
        return (C1043303vo) this.recordView$delegate.getValue();
    }

    public FrameLayout contentView() {
        FrameLayout frameLayout = this.bottomSheetView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC1342440kvf
    public FrameLayout headerView() {
        FrameLayout frameLayout = this.headerView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            return null;
        }
        return frameLayout;
    }

    private final void registerInnerListener() {
        addOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1ESD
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
        addOnDismissListener(new ADListenerS728S0100000_49(this, 1));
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

    @Override // android.app.Dialog
    @Deprecated(message = "it will clear the inner onDismiss observer,so pay attention when use it", replaceWith = @ReplaceWith(expression = "addOnShowListener", imports = {}))
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        addOnDismissListener(onDismissListener);
    }

    public final void removeOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListenerList.remove(onDismissListener);
    }

    @Override // X.InterfaceC1342440kvf
    public void addBottomSheetStateChangedListener(C1ESG iBottomSheetStateChangeListener) {
        Intrinsics.checkNotNullParameter(iBottomSheetStateChangeListener, "iBottomSheetStateChangeListener");
        this.stateChangeListeners.add(iBottomSheetStateChangeListener);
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
    @Deprecated(message = "it will clear the inner onShow observer,so pay attention when use it", replaceWith = @ReplaceWith(expression = "addOnShowListener", imports = {}))
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListenerList.clear();
        addOnShowListener(onShowListener);
    }

    private final float[] getOrGenerateRadiusArray(float f) {
        int iKeyOfFloat = keyOfFloat(f);
        float[] fArr = this.radiusArrayPool[iKeyOfFloat];
        if (fArr != null) {
            return fArr;
        }
        float f2 = this.infoAreaMaxCornerRadius * (1 - f);
        float[] fArrGenerateRadiusArray = generateRadiusArray(f2, f2, 0.0f, 0.0f, false);
        this.radiusArrayPool[iKeyOfFloat] = fArrGenerateRadiusArray;
        return fArrGenerateRadiusArray;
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

    private final void updateInfoAreaRadius(float f) {
        GradientDrawable gradientDrawable;
        float[] orGenerateRadiusArray = getOrGenerateRadiusArray(f);
        FrameLayout frameLayout = this.bottomSheetView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            frameLayout = null;
        }
        Drawable background = frameLayout.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setCornerRadii(orGenerateRadiusArray);
            gradientDrawable.invalidateSelf();
        }
    }

    public final void setStatusBarColor(float f) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (f > 0.5d) {
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 8192);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(getStatusBarColor(f, -1));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            if (this.configure.isBackgroundDimEnable()) {
                window.setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061793)));
            }
        }
        registerInnerListener();
        super.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Ccp
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Iterator<T> it = this.a.onShowListenerList.iterator();
                while (it.hasNext()) {
                    ((DialogInterface.OnShowListener) it.next()).onShow(dialogInterface);
                }
            }
        });
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_soloktv_bottomsheet_BottomSheetPanelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS727S0100000_48(this, 8));
    }

    @Override // X.InterfaceC1342440kvf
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

    @Override // X.InterfaceC1342440kvf
    public void setRecordViewEnable(boolean z) {
        int i;
        getRecordView().setAlpha(1.0f);
        C1043303vo recordView = getRecordView();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        recordView.setVisibility(i);
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilderNewBuilder.appendParam("enter_from", "solo_ktv_detail");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_solo_ktv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog", "com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog", "setRecordViewEnable", "(Z)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateCloseBarState(float r10) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog.updateCloseBarState(float):void");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_soloktv_bottomsheet_BottomSheetPanelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(AppCompatDialog appCompatDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_soloktv_bottomsheet_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(appCompatDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_soloktv_bottomsheet_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(AppCompatDialog appCompatDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.bot2.BottomSheetPanelDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_live_soloktv_bottomsheet_BottomSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    private final int getStatusBarColor(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        FrameLayout frameLayout = null;
        View viewInflate = View.inflate(getContext(), getBottomSheetLayoutRes(), null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.headerContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.topIndicator = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.headerView = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.ivClose = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 388));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.divideLine = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        FrameLayout frameLayout2 = this.headerView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            frameLayout2 = null;
        }
        frameLayout2.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        boolean z = false;
        layoutParams2.setMargins(0, 0, 0, (int) UIUtils.dip2Px(getContext(), 34.0f));
        Window window = getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(getRecordView(), layoutParams2);
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxp);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup2, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.fxo);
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
        FrameLayout view2 = this.bottomSheetView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
            view2 = null;
        }
        Intrinsics.checkNotNullParameter(view2, "view");
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        if (layoutParams3 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams3).getBehavior();
            if (behavior instanceof BottomSheetPanelBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelBehavior<V of com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelBehavior.Companion.from>");
                BottomSheetPanelBehavior<View> bottomSheetPanelBehavior = (BottomSheetPanelBehavior) behavior;
                InterfaceC1228890hyW factory = this.animateInterpolatorFactory;
                bottomSheetPanelBehavior.getClass();
                Intrinsics.checkNotNullParameter(factory, "factory");
                bottomSheetPanelBehavior.B = factory;
                bottomSheetPanelBehavior.LJFF(new AbstractC1228950hyc() { // from class: X.1ESB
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
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    this.a.cancel();
                                    return;
                                }
                                return;
                            }
                            BottomSheetPanelBehavior<View> behavior2 = this.a.getBehavior();
                            if (behavior2 != null && behavior2.getPeekHeight() == 0) {
                                BottomSheetPanelDialog bottomSheetPanelDialog = this.a;
                                bottomSheetPanelDialog.closeType = "slide_down";
                                bottomSheetPanelDialog.cancel();
                            }
                            Iterator<T> it = this.a.stateChangeListeners.iterator();
                            while (it.hasNext()) {
                                ((C1ESG) it.next()).LIZIZ();
                            }
                            this.a.isFirstShowDialog = false;
                            return;
                        }
                        this.a.updateCloseBarState(1.0f);
                        this.a.configure.getMode();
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.fxw), new ACListenerS42S0100000_4(this, 389));
                FrameLayout frameLayout5 = this.bottomSheetView;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetView");
                    frameLayout5 = null;
                }
                ViewCompat.setAccessibilityDelegate(frameLayout5, new AccessibilityDelegateCompat() { // from class: X.1ESF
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
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.1ESL
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        return true;
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRecordView(), new ACListenerS42S0100000_4(this, 390));
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public final float[] generateRadiusArray(float f, float f2, float f3, float f4, boolean z) {
        if (z) {
            f = UIUtils.dip2Px(getContext(), f);
            f2 = UIUtils.dip2Px(getContext(), f2);
            f3 = UIUtils.dip2Px(getContext(), f3);
            f4 = UIUtils.dip2Px(getContext(), f4);
        }
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    public BottomSheetPanelDialog(Context context, Long l, int i, BottomSheetConfigure configure, InterfaceC1228890hyW animateInterpolatorFactory) {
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
        this.songId = l;
        this.configure = configure;
        this.animateInterpolatorFactory = animateInterpolatorFactory;
        this.recordView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 331));
        this.cancelEnable = configure.getCancelable();
        this.canceledOnTouchOutside = true;
        this.onShowListenerList = new ArrayList();
        this.onDismissListenerList = new CopyOnWriteArrayList<>();
        this.stateChangeListeners = new ArrayList();
        this.closeType = "";
        this.radiusArrayPool = new float[101][];
        this.infoAreaMaxCornerRadius = UIUtils.dip2Px(context, 16.0f);
        this.isFirstShowDialog = true;
        supportRequestWindowFeature(1);
    }
}
