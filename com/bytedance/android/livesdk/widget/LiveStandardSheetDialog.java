package com.bytedance.android.livesdk.widget;

import X.AbstractC212649183o;
import X.AnonymousClass1847;
import X.AnonymousClass1849;
import X.C07F3;
import X.C1254790ieI;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1774606qT;
import X.C184F;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C957170auG;
import X.InterfaceC1461790o2A;
import X.InterfaceC212643183i;
import X.InterfaceC212644183j;
import X.InterfaceC212646183l;
import X.InterfaceC212660183z;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pannel.CloseType;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public class LiveStandardSheetDialog extends SheetBaseDialog {
    public final String TAG;
    public final Lazy adaptPadMultiWinEnable$delegate;
    public View bottomSheetView;
    public boolean disableAdaptPadMultiWin;
    public final boolean enableAdjustWidth;
    public final boolean enableFoldScreenAdaption;
    public boolean isCurPadBottomStyle;
    public boolean isInMultipleWinMode;
    public InterfaceC212644183j mWindowFocusChangeListener;

    public final int getContentViewId() {
        return R.id._0_p_res_0x7f0ab13d;
    }

    public final void removeWindowFocusChangeListener() {
    }

    public final void setWindowFocusChangeListener(InterfaceC212644183j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final boolean getDisableAdaptPadMultiWin() {
        return this.disableAdaptPadMultiWin;
    }

    private final boolean getAdaptPadMultiWinEnable() {
        return ((Boolean) this.adaptPadMultiWinEnable$delegate.getValue()).booleanValue();
    }

    private final void initTouchCancelAccessibility() {
        View viewFindViewById = findViewById(R.id._1fo_res_0x7f0ab2a4);
        if (viewFindViewById != null) {
            LiveAccessibilityHelper.LIZIZ(viewFindViewById, "关闭", true);
        }
    }

    private final boolean shouldRemoveFitsSysWin() {
        if (isLandscape() && !PadConfigUtils.LIZJ()) {
            return true;
        }
        return false;
    }

    private final void removeFitsSystemWindowIfNeed() {
        if (shouldRemoveFitsSysWin()) {
            View viewFindViewById = findViewById(R.id._09o_res_0x7f0ab114);
            View viewFindViewById2 = findViewById(R.id._0_f_res_0x7f0ab133);
            if (viewFindViewById != null) {
                viewFindViewById.setFitsSystemWindows(false);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setFitsSystemWindows(false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1774606qT.LIZIZ().LIZLLL();
        C07F3.LIZLLL().LJFF();
    }

    private final boolean enablePadMultiWin() {
        if (C957170auG.LIZ.getValue().booleanValue()) {
            Configuration configuration = C1621630sBy.LJIJI().getConfiguration();
            if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZIZ(C1621630sBy.LJI(), configuration) == 0) {
                return true;
            }
        }
        if ((!isPad() || !getAdaptPadMultiWinEnable() || this.disableAdaptPadMultiWin) && !this.enableFoldScreenAdaption) {
            return false;
        }
        return true;
    }

    private final boolean shouldUsePadBottomStyle() {
        Rect rectLIZ;
        if (!enablePadMultiWin() || (rectLIZ = LiveWindowController.LIZ(getContext())) == null) {
            return false;
        }
        rectLIZ.width();
        rectLIZ.height();
        if (rectLIZ.width() > dp(375) && (FoldScreenUtils.LIZ() != 1 || !this.enableFoldScreenAdaption)) {
            return false;
        }
        return true;
    }

    public final void adaptPadLayoutStyle() {
        boolean zShouldUsePadBottomStyle;
        if (enablePadMultiWin() && this.isCurPadBottomStyle != (zShouldUsePadBottomStyle = shouldUsePadBottomStyle())) {
            this.isCurPadBottomStyle = zShouldUsePadBottomStyle;
            if (zShouldUsePadBottomStyle) {
                Window window = getWindow();
                if (window != null) {
                    window.setWindowAnimations(R.style.__res_0x7f120c64);
                }
                toPadBottomStyle();
                return;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.__res_0x7f120c69);
            }
            toPadFullScreenStyle();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Context context;
        Resources resources;
        Configuration configuration;
        Window window;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1774606qT.LIZIZ().LIZ();
        C07F3.LIZLLL().LIZ();
        if (!isPad() && (context = getContext()) != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2 && (window = getWindow()) != null) {
            C1505605oB.LIZJ(window);
        }
    }

    public final void toPadBottomStyle() {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        int iIntValue;
        View view = this.bottomSheetView;
        Integer numValueOf = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            Rect rectLIZ = LiveWindowController.LIZ(getContext());
            if (this.enableFoldScreenAdaption && rectLIZ != null) {
                numValueOf = Integer.valueOf(rectLIZ.width());
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = iIntValue;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            layoutParams2.setAnchorId(-1);
            layoutParams2.anchorGravity = 0;
            View view2 = this.bottomSheetView;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public final void toPadFullScreenStyle() {
        CoordinatorLayout.LayoutParams layoutParams;
        int iDp;
        View view = this.bottomSheetView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            if (this.enableAdjustWidth) {
                iDp = -2;
            } else {
                iDp = dp(375);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).width = iDp;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dp(20);
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dp(20);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dp(20);
            layoutParams.setAnchorId(R.id._1fo_res_0x7f0ab2a4);
            layoutParams.anchorGravity = 85;
            View view2 = this.bottomSheetView;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public final void setDisableAdaptPadMultiWin(boolean z) {
        this.disableAdaptPadMultiWin = z;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(SheetBaseDialog sheetBaseDialog) {
        super.show();
        DialogLancet.injectIfEnable(sheetBaseDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(SheetBaseDialog sheetBaseDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(sheetBaseDialog);
        C1254790ieI.LIZ(sheetBaseDialog);
    }

    @Deprecated(message = "用来兼容老版本的")
    public final void setBottomSheetPullUpProcessor(final InterfaceC212660183z bottomSheetPullUpProcessor) {
        Intrinsics.checkNotNullParameter(bottomSheetPullUpProcessor, "bottomSheetPullUpProcessor");
        setBottomSheetPullUpProcessor(new C184F() { // from class: X.183x
            @Override // X.C184F
            public final boolean inIgnoreArea(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZ() {
                return bottomSheetPullUpProcessor.LIZ();
            }

            @Override // X.C184F
            public final boolean LIZIZ() {
                return bottomSheetPullUpProcessor.LIZIZ();
            }

            @Override // X.C184F
            public final boolean LIZJ() {
                return bottomSheetPullUpProcessor.LIZJ();
            }

            @Override // X.C184F
            public final boolean LIZLLL() {
                return bottomSheetPullUpProcessor.LIZLLL();
            }

            @Override // X.C184F
            public final boolean LJ() {
                return bottomSheetPullUpProcessor.LJ();
            }
        });
    }

    @Deprecated(message = "用来兼容老版本的")
    public final void setBottomSheetSlideProcessor(final InterfaceC1461790o2A bottomSheetSlideProcessor) {
        Intrinsics.checkNotNullParameter(bottomSheetSlideProcessor, "bottomSheetSlideProcessor");
        setSheetSlideProcessor(new AnonymousClass1849() { // from class: X.183g
            @Override // X.AnonymousClass1849
            public final boolean LIZJ(MotionEvent motionEvent) {
                return false;
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZIZ() {
                return bottomSheetSlideProcessor.LIZIZ();
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZ(int i) {
                return bottomSheetSlideProcessor.LIZ(i);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        removeFitsSystemWindowIfNeed();
        initTouchCancelAccessibility();
    }

    @Deprecated(message = "用来兼容老版本的")
    public final void setLiveBottomSheetOutsideListener(final InterfaceC212643183i liveBottomSheetOutsideListener) {
        Intrinsics.checkNotNullParameter(liveBottomSheetOutsideListener, "liveBottomSheetOutsideListener");
        setLiveBottomSheetOutsideListener(new InterfaceC212646183l() { // from class: X.183h
            @Override // X.InterfaceC212646183l
            public final void LIZIZ(boolean z, CloseType closeType) {
                Intrinsics.checkNotNullParameter(closeType, "closeType");
            }

            @Override // X.InterfaceC212646183l
            public final void LIZ(boolean z) {
                liveBottomSheetOutsideListener.LIZ(z);
            }
        });
    }

    @Deprecated(message = "用来兼容老版本的")
    public final void setStateCallback(final AbstractC212649183o stateCallback) {
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        setStateCallback(new AnonymousClass1847() { // from class: X.183k
            @Override // X.AnonymousClass1847
            public final void LIZ(View var1, float f) {
                Intrinsics.checkNotNullParameter(var1, "var1");
                stateCallback.LIZ(var1, f);
            }

            @Override // X.AnonymousClass1847
            public final void onStateChanged(View var1, int i) {
                Intrinsics.checkNotNullParameter(var1, "var1");
                stateCallback.LIZIZ(var1, i);
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(SheetBaseDialog sheetBaseDialog) {
        Intrinsics.checkNotNull(sheetBaseDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(sheetBaseDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(sheetBaseDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(sheetBaseDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(SheetBaseDialog sheetBaseDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sheetBaseDialog);
        } else {
            ModalEventMonitor.record(3, sheetBaseDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sheetBaseDialog);
        }
    }

    private final int dp(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return (int) ((iIntValue * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog
    public void onViewCreated(View view) {
        ViewGroup.LayoutParams layoutParams;
        super.onViewCreated(view);
        if (this.enableAdjustWidth && view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = -2;
        }
        adaptPadConfig(view);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(SheetBaseDialog sheetBaseDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(sheetBaseDialog);
        if (sheetBaseDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((sheetBaseDialog instanceof BottomSheetDialog) || (sheetBaseDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (sheetBaseDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(sheetBaseDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(sheetBaseDialog);
    }

    private final void adaptPadConfig(View view) {
        ViewGroup viewGroup;
        if (!enablePadMultiWin()) {
            return;
        }
        if (view != null && view.getId() == R.id._0_p_res_0x7f0ab13d) {
            this.bottomSheetView = view;
        }
        this.isInMultipleWinMode = LiveWindowController.isInMultiWindowMode(getContext());
        adaptPadLayoutStyle();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            final Context context = getContext();
            viewGroup.addView(new View(context) { // from class: X.183f
                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.w.LiveStandardSheetDialog$adaptPadConfig$1", "com_bytedance_android_livesdk_widget_LiveStandardSheetDialog$adaptPadConfig$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.view.View
                public final void onConfigurationChanged(Configuration configuration) {
                    int iWidth;
                    super.onConfigurationChanged(configuration);
                    boolean zIsInMultiWindowMode = LiveWindowController.isInMultiWindowMode(getContext());
                    final LiveStandardSheetDialog liveStandardSheetDialog = this.a;
                    if (liveStandardSheetDialog.isInMultipleWinMode != zIsInMultiWindowMode) {
                        liveStandardSheetDialog.isInMultipleWinMode = zIsInMultiWindowMode;
                        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.183e
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                liveStandardSheetDialog.dismiss();
                            }
                        });
                    } else if (zIsInMultiWindowMode) {
                        liveStandardSheetDialog.adaptPadLayoutStyle();
                    }
                    if (this.a.enableFoldScreenAdaption) {
                        Rect rectLIZ = LiveWindowController.LIZ(getContext());
                        int iHeight = -1;
                        if (rectLIZ != null) {
                            iWidth = rectLIZ.width();
                            iHeight = rectLIZ.height();
                        } else {
                            iWidth = -1;
                        }
                        Window window = this.a.getWindow();
                        if (window != null) {
                            window.setLayout(iWidth, iHeight);
                        }
                        if (FoldScreenUtils.LIZ() == 1) {
                            Window window2 = this.a.getWindow();
                            if (window2 != null) {
                                window2.setWindowAnimations(R.style.__res_0x7f120c64);
                            }
                            this.a.toPadBottomStyle();
                            return;
                        }
                        if (FoldScreenUtils.LIZ() != 0) {
                            return;
                        }
                        Window window3 = this.a.getWindow();
                        if (window3 != null) {
                            window3.setWindowAnimations(R.style.__res_0x7f120c69);
                        }
                        this.a.toPadFullScreenStyle();
                    }
                }
            }, 0, new ViewGroup.LayoutParams(0, 0));
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(view);
        removeFitsSystemWindowIfNeed();
        initTouchCancelAccessibility();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(SheetBaseDialog sheetBaseDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveStandardSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(sheetBaseDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((sheetBaseDialog instanceof Dialog) && sheetBaseDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(sheetBaseDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (sheetBaseDialog instanceof Dialog) && sheetBaseDialog != null) {
                c2252541CzJ.LJIIIIZZ(sheetBaseDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (sheetBaseDialog instanceof Dialog) && sheetBaseDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(sheetBaseDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (sheetBaseDialog instanceof Dialog) && sheetBaseDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(sheetBaseDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(view, layoutParams);
        removeFitsSystemWindowIfNeed();
        initTouchCancelAccessibility();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveStandardSheetDialog(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        Window window;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!PadConfigUtils.LIZJ() && !z3) {
            z5 = false;
        } else {
            z5 = true;
        }
        super(context, z, z5, z2);
        this.enableFoldScreenAdaption = z3;
        this.enableAdjustWidth = z4;
        this.TAG = "LiveStandardSheetDialog";
        this.adaptPadMultiWinEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(309));
        this.isInMultipleWinMode = LiveWindowController.isInMultiWindowMode(context);
        if (enablePadMultiWin() && (window = getWindow()) != null) {
            if (shouldUsePadBottomStyle()) {
                i = R.style.__res_0x7f120c64;
            } else {
                i = R.style.__res_0x7f120c69;
            }
            window.setWindowAnimations(i);
        }
    }
}
