package com.bytedance.dux.dialog.base;

import X.C1111104Gc;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C18M0;
import X.C192418109l;
import X.C1CMK;
import X.C1CN4;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC192417109k;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS440S0200000_47;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public abstract class AbstractDialog extends Dialog {
    public static final C1CN4 Companion = new Object() { // from class: X.1CN4
    };
    public static final DuxComponent LABEL = DuxComponent.DIALOG;
    public final boolean adaptPad;
    public ImageView closeIcon;
    public View closeIconContainer;
    public boolean closeIconEnabled;
    public CloseIconStyle closeIconStyle;
    public C1CMK dialogToken;
    public boolean limitLargeFontScale;
    public final boolean matchParentHeight;
    public View.OnClickListener onCloseClickListener;
    public Function0<Boolean> onDialogBackPressCallback;
    public View rootView;
    public Observer<BreakPointUpdate> windowGridConfigObserver;

    public final void applyCloseIconStyle(CloseIconStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        applyCloseIconStyle$default(this, style, null, null, 6, null);
    }

    public final void applyCloseIconStyle(CloseIconStyle style, Integer num) {
        Intrinsics.checkNotNullParameter(style, "style");
        applyCloseIconStyle$default(this, style, num, null, 4, null);
    }

    public void com_bytedance_dux_dialog_base_AbstractDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_dux_dialog_base_AbstractDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_dux_dialog_base_AbstractDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract int getLayout();

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getAdaptPad() {
        return this.adaptPad;
    }

    public final C1CMK getDialogToken() {
        return this.dialogToken;
    }

    public final boolean getLimitLargeFontScale() {
        return this.limitLargeFontScale;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes40.dex */
    public static final class CloseIconStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseIconStyle[] $VALUES;
        public static final CloseIconStyle CUSTOM;
        public static final CloseIconStyle DARK;
        public static final CloseIconStyle LIGHT;

        public static EnumEntries<CloseIconStyle> getEntries() {
            return $ENTRIES;
        }

        public static CloseIconStyle[] values() {
            return (CloseIconStyle[]) $VALUES.clone();
        }

        static {
            CloseIconStyle closeIconStyle = new CloseIconStyle("LIGHT", 0);
            LIGHT = closeIconStyle;
            CloseIconStyle closeIconStyle2 = new CloseIconStyle("DARK", 1);
            DARK = closeIconStyle2;
            CloseIconStyle closeIconStyle3 = new CloseIconStyle("CUSTOM", 2);
            CUSTOM = closeIconStyle3;
            CloseIconStyle[] closeIconStyleArr = {closeIconStyle, closeIconStyle2, closeIconStyle3};
            $VALUES = closeIconStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeIconStyleArr);
        }

        public static CloseIconStyle valueOf(String str) {
            return (CloseIconStyle) Enum.valueOf(CloseIconStyle.class, str);
        }

        public CloseIconStyle(String str, int i) {
        }
    }

    private final void limitLargeFontScaleInternal() {
        if (!this.limitLargeFontScale) {
            return;
        }
        View view = this.closeIconContainer;
        if (view != null) {
            C1111104Gc.LIZ(28, 28, view);
        }
        ImageView imageView = this.closeIcon;
        if (imageView != null) {
            C1111104Gc.LIZ(16, 16, imageView);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Function0<Boolean> function0 = this.onDialogBackPressCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void show() {
        int i;
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            attributes.gravity = 1;
            if (this.matchParentHeight) {
                i = -1;
            } else {
                i = -2;
            }
            attributes.height = i;
            window.setAttributes(attributes);
        }
    }

    private final void updateUIByToken() {
        Integer numLJ;
        C1CMK c1cmk = this.dialogToken;
        Integer numLJFF = null;
        if (c1cmk != null) {
            numLJ = c1cmk.LJ();
        } else {
            numLJ = null;
        }
        C1CMK c1cmk2 = this.dialogToken;
        if (c1cmk2 != null) {
            numLJFF = c1cmk2.LJFF();
        }
        if (numLJ != null && numLJFF != null) {
            View view = this.closeIconContainer;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            ImageView imageView = this.closeIcon;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJFF.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJFF.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }

    public final void setBackPressedCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setDialogToken(C1CMK c1cmk) {
        this.dialogToken = c1cmk;
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.limitLargeFontScale = z;
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AbstractDialog abstractDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(abstractDialog, false);
        }
        abstractDialog.com_bytedance_dux_dialog_base_AbstractDialog__hide$___twin___();
    }

    public static void com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AbstractDialog abstractDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(abstractDialog, true);
        }
        abstractDialog.com_bytedance_dux_dialog_base_AbstractDialog__onStart$___twin___();
    }

    public static void com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AbstractDialog abstractDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(abstractDialog, false);
        }
        abstractDialog.com_bytedance_dux_dialog_base_AbstractDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS440S0200000_47(this, onDismissListener, 0));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractDialog(Context context) {
        this(context, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public final void adaptPad(BreakPointUpdate breakPointUpdate) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        if (!this.adaptPad) {
            return;
        }
        View view = this.rootView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
            InterfaceC192417109k.LIZ.getClass();
            if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF)) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = breakPointUpdate.getPageSize().LIZJ;
            }
            layoutParams2.width = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractDialog(Context context, boolean z) {
        this(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_dux_dialog_base_AbstractDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public void setCloseIconEnabled(boolean z, View.OnClickListener onClickListener) {
        this.closeIconEnabled = z;
        this.onCloseClickListener = onClickListener;
        ImageView imageView = this.closeIcon;
        if (imageView != null) {
            ViewExtensionsKt.expandTouchArea(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (z) {
                View view = this.closeIconContainer;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                applyCloseIconStyle$default(this, this.closeIconStyle, null, null, 6, null);
                View view2 = this.closeIconContainer;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1046));
                    return;
                }
                return;
            }
            View view3 = this.closeIconContainer;
            if (view3 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(view3);
        }
    }

    public final void applyCloseIconStyle(CloseIconStyle style, Integer num, Integer num2) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(style, "style");
        if (this.closeIconEnabled) {
            int i = C18M0.LIZ[style.ordinal()];
            int iIntValue = com.ss.android.ugc.aweme.R.color.ConstTextInverse;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    num2 = Integer.valueOf(com.ss.android.ugc.aweme.R.color.__res_0x7f060098);
                    iIntValue = com.ss.android.ugc.aweme.R.color.TextReverse;
                }
            } else {
                num2 = Integer.valueOf(com.ss.android.ugc.aweme.R.color.__res_0x7f060084);
            }
            ImageView imageView = this.closeIcon;
            if (imageView != null) {
                imageView.setImageTintList(ContextCompat.getColorStateList(getContext(), iIntValue));
            }
            Drawable background = null;
            if (num2 == null) {
                View view = this.closeIconContainer;
                if (view != null) {
                    view.setBackground(null);
                    return;
                }
                return;
            }
            View view2 = this.closeIconContainer;
            if (view2 != null) {
                background = view2.getBackground();
            }
            if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
                return;
            }
            gradientDrawable.setColor(ContextCompat.getColorStateList(getContext(), num2.intValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractDialog(Context context, boolean z, boolean z2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.matchParentHeight = z;
        this.limitLargeFontScale = z2;
        this.closeIconStyle = CloseIconStyle.DARK;
        boolean z3 = DuxConfig.LIZ;
        this.adaptPad = DuxConfig.LIZIZ(PadAdaptScene.DIALOG);
        this.dialogToken = C1CMK.LJIIIIZZ.LIZ(this.limitLargeFontScale);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0be2);
        View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootView = viewFindViewById;
        this.closeIcon = (ImageView) findViewById(com.ss.android.ugc.aweme.R.id.bex);
        this.closeIconContainer = findViewById(com.ss.android.ugc.aweme.R.id.dxd);
        setCloseIconEnabled$default(this, this.closeIconEnabled, null, 2, null);
        ViewStub viewStub = (ViewStub) findViewById(com.ss.android.ugc.aweme.R.id.e3b);
        viewStub.setLayoutResource(getLayout());
        viewStub.inflate();
        if (z) {
            View view = this.rootView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = -1;
                layoutParams2.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                Intrinsics.checkNotNull(viewStub);
                ViewGroup.LayoutParams layoutParams3 = viewStub.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(this.rootView);
        breakPointConfig.setOrientation(1);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1CN3
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.adaptPad(breakPointUpdate);
            }
        };
        duxWindowAdaptManager.getClass();
        this.windowGridConfigObserver = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        if (this.dialogToken != null) {
            updateUIByToken();
        } else {
            limitLargeFontScaleInternal();
        }
    }

    public static /* synthetic */ void setCloseIconEnabled$default(AbstractDialog abstractDialog, boolean z, View.OnClickListener onClickListener, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                onClickListener = null;
            }
            abstractDialog.setCloseIconEnabled(z, onClickListener);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCloseIconEnabled");
    }

    public static /* synthetic */ void applyCloseIconStyle$default(AbstractDialog abstractDialog, CloseIconStyle closeIconStyle, Integer num, Integer num2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                num2 = null;
            }
            abstractDialog.applyCloseIconStyle(closeIconStyle, num, num2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyCloseIconStyle");
    }
}
