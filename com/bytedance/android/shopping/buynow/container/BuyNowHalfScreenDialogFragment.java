package com.bytedance.android.shopping.buynow.container;

import X.C349770Dgi;
import X.C350530Dhw;
import X.C352350Dks;
import X.C352810Dlc;
import X.C353740Dn7;
import X.InterfaceC352620DlJ;
import X.InterfaceC356450DrU;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.SkuParamsKt;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowHalfScreenDialogFragment extends AppCompatDialogFragment implements InterfaceC352620DlJ, InterfaceC356450DrU, SceneInterface {
    public static final C350530Dhw Companion = new C350530Dhw();
    public BuyNowFragment fragment;
    public C349770Dgi ultimatePanelAction;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/buynow/container/BuyNowHalfScreenDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BuyNowHalfScreenDialogFragment";
    }

    public final C349770Dgi getUltimatePanelAction() {
        return this.ultimatePanelAction;
    }

    @Override // X.InterfaceC356450DrU
    public LiveClearScreenMode liveClearScreenModeOnHover() {
        return LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
    }

    @Override // X.InterfaceC356450DrU
    public LiveScreenMoveMode liveScreenMoveModeOnHover() {
        return LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
    }

    @Override // X.InterfaceC352620DlJ
    public Window getDiaLogWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    @Override // X.InterfaceC352620DlJ
    public Window getPageWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    public final void handleBottomSheetDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Dhy
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    Boolean boolValueOf;
                    if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
                        BuyNowFragment buyNowFragment = this.a.fragment;
                        if (buyNowFragment != null) {
                            boolValueOf = Boolean.valueOf(buyNowFragment.AV());
                        } else {
                            boolValueOf = null;
                        }
                        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
        }
    }

    @Override // X.InterfaceC352620DlJ
    public void close() {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        BuyNowFragment buyNowFragment = this.fragment;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowHalfScreenDialogFragment-close", new ALambdaS838S0100000_7(this, 497));
    }

    @Override // X.InterfaceC352620DlJ
    public View getActivityDecorView() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // X.InterfaceC352620DlJ
    public View getDecorView() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        float f;
        Window window;
        Window window2;
        super.onStart();
        Bundle arguments = getArguments();
        if (arguments != null) {
            f = arguments.getFloat("MaskAlpha");
        } else {
            f = 0.5f;
        }
        float fAdjustValid = SkuParamsKt.adjustValid(f);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(fAdjustValid);
        }
    }

    public final void setUltimatePanelAction(C349770Dgi c349770Dgi) {
        this.ultimatePanelAction = c349770Dgi;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        super.onActivityCreated(bundle);
        BuyNowFragment buyNowFragment = this.fragment;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowHalfScreenDialogFragment-onActivityCreated", new ALambdaS838S0100000_7(this, 498));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C353740Dn7 c353740Dn7;
        BuyNowViewModel buyNowViewModelXV;
        BuyNowFragment buyNowFragment = this.fragment;
        if (buyNowFragment != null && (buyNowViewModelXV = buyNowFragment.xV()) != null) {
            c353740Dn7 = buyNowViewModelXV.c;
        } else {
            c353740Dn7 = null;
        }
        C352810Dlc.LJ(c353740Dn7, "runtime_error", "BuyNowHalfScreenDialogFragment-onCreate", new ALambdaS532S0200000_7(this, bundle, 88));
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new BuyNowFullscreenDialog(contextRequireContext, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C352350Dks c352350Dks;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BuyNowFragment buyNowFragment = this.fragment;
        if (buyNowFragment != null && buyNowFragment.xV().a.LIZIZ() && (c352350Dks = buyNowFragment.x) != null) {
            HalfPageFloatContainerManager.INSTANCE.removeContainerListener(c352350Dks);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!manager.isStateSaved()) {
            super.show(manager, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d05ef, viewGroup);
    }
}
