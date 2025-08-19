package com.ss.android.ugc.aweme.setting.ui;

import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS26S0200000_13;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMSettingPigeonDialogController;
import com.ss.android.ugc.aweme.im.IMSettingPigeonSwitchStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.ui.SettingPigeonSwitchDialog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SettingPigeonSwitchDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public final Activity activity;
    public final IMSettingPigeonDialogController controller;
    public final Lazy fragmentHeight$delegate;
    public View rootView;
    public final Lazy vPigeonSwitchBtn$delegate;
    public final Lazy vPigeonSwitchContainer$delegate;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // androidx.fragment.app.Fragment
    public final Activity getActivity() {
        return this.activity;
    }

    public final IMSettingPigeonDialogController getController() {
        return this.controller;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final LinearLayout getVPigeonSwitchContainer() {
        return (LinearLayout) this.vPigeonSwitchContainer$delegate.getValue();
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    public final DmtSettingSwitch getVPigeonSwitchBtn() {
        return (DmtSettingSwitch) this.vPigeonSwitchBtn$delegate.getValue();
    }

    public final Boolean isPigeonSwitchChecked() {
        DmtSettingSwitch vPigeonSwitchBtn = getVPigeonSwitchBtn();
        if (vPigeonSwitchBtn != null) {
            return Boolean.valueOf(vPigeonSwitchBtn.isChecked());
        }
        return null;
    }

    private final void initView() {
        boolean z;
        int i = this.controller.LIZIZ.get();
        IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "SettingPigeonSwitchDialog_initView", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("curStatus", Integer.valueOf(i))));
        DmtSettingSwitch vPigeonSwitchBtn = getVPigeonSwitchBtn();
        if (vPigeonSwitchBtn != null) {
            if (i == IMSettingPigeonSwitchStatus.OPEN.getValue()) {
                z = true;
            } else {
                z = false;
            }
            vPigeonSwitchBtn.setChecked(z);
            vPigeonSwitchBtn.setEnableTouch(false);
        }
        LinearLayout vPigeonSwitchContainer = getVPigeonSwitchContainer();
        if (vPigeonSwitchContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vPigeonSwitchContainer, new ACListenerS26S0200000_13(vPigeonSwitchContainer, this, 84));
        }
    }

    public final void setPigeonSwitchChecked(boolean z) {
        DmtSettingSwitch vPigeonSwitchBtn = getVPigeonSwitchBtn();
        if (vPigeonSwitchBtn != null) {
            vPigeonSwitchBtn.setChecked(z);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Lnn
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    SettingPigeonSwitchDialog settingPigeonSwitchDialog = this;
                    viewFindViewById.setBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f080ac7));
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(settingPigeonSwitchDialog.getFragmentHeight());
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, getFragmentHeight());
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Lno
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public SettingPigeonSwitchDialog(Activity activity, IMSettingPigeonDialogController controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.activity = activity;
        this.controller = controller;
        this.fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 694));
        this.vPigeonSwitchContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 696));
        this.vPigeonSwitchBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 695));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3293, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
