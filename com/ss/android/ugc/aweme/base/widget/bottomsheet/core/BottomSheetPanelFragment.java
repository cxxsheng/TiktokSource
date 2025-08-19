package com.ss.android.ugc.aweme.base.widget.bottomsheet.core;

import X.C1ESG;
import X.C1ESJ;
import X.C869300Xwj;
import X.InterfaceC1227100hvd;
import X.InterfaceC1342410kvc;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelState;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class BottomSheetPanelFragment extends BottomSheetDialogFragment implements InterfaceC1342410kvc, SceneInterface {
    public static final C1ESJ Companion = new Object() { // from class: X.1ESJ
    };
    public BottomSheetPanelBehavior<View> behavior;
    public final Lazy bottomSheetPanelStateViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 132));
    public Fragment child;
    public BottomSheetConfigure configure;
    public boolean waitingForDismissAllowingStateLoss;

    public Fragment asFragment() {
        return this;
    }

    public int getLayoutRes() {
        return R.layout.__res_0x7f0d1efc;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/base/widget/bottomsheet/core/BottomSheetPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BottomSheetPanelFragment";
    }

    public InterfaceC1227100hvd getAnimateInterpolatorFactory() {
        return new InterfaceC1227100hvd() { // from class: X.0hwc
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new InterpolatorC699100RNp(0.28d, 0.59d, 0.0d, 1.0d);
            }
        };
    }

    @Override // X.InterfaceC1342410kvc
    public void hide() {
        dismissAllowingStateLoss();
    }

    public Dialog asDialog() {
        return getDialog();
    }

    private final void dismissAfterAnimation() {
        if (this.waitingForDismissAllowingStateLoss) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    @Override // X.InterfaceC1342330kvU
    public BottomSheetConfigure bottomSheetConfig() {
        BottomSheetConfigure bottomSheetConfigure = this.configure;
        if (bottomSheetConfigure == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configure");
            return null;
        }
        return bottomSheetConfigure;
    }

    @Override // X.InterfaceC1342330kvU
    public FrameLayout bottomView() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog");
        return ((BottomSheetPanelDialog) dialog).bottomView();
    }

    public FrameLayout contentView() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog");
        return ((BottomSheetPanelDialog) dialog).contentView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!tryDismissWithAnimation(false)) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!tryDismissWithAnimation(true)) {
            super.dismissAllowingStateLoss();
        }
    }

    public final C869300Xwj getBottomSheetPanelStateViewModel() {
        return (C869300Xwj) this.bottomSheetPanelStateViewModel$delegate.getValue();
    }

    public FrameLayout headerView() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog");
        return ((BottomSheetPanelDialog) dialog).headerView();
    }

    @Override // X.InterfaceC1342410kvc
    public BottomSheetPanelBehavior<View> bottomSheetBehavior() {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        if (this.behavior == null) {
            Dialog dialog = getDialog();
            BottomSheetPanelBehavior<View> behavior = null;
            if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
                behavior = bottomSheetPanelDialog.getBehavior();
            }
            this.behavior = behavior;
        }
        return this.behavior;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
    }

    @Override // X.InterfaceC1342330kvU
    public void setBottomSheetExpandable(boolean z) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.setBottomSheetExpandable(z);
        }
    }

    @Override // X.InterfaceC1342330kvU
    public void setBottomViewEnable(boolean z) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.setBottomViewEnable(z);
        }
    }

    @Override // X.InterfaceC1342330kvU
    public void addBottomSheetStateChangedListener(C1ESG iBottomSheetStateChangeListener) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Intrinsics.checkNotNullParameter(iBottomSheetStateChangeListener, "iBottomSheetStateChangeListener");
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.addBottomSheetStateChangedListener(iBottomSheetStateChangeListener);
        }
    }

    public void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (fragmentManager.findFragmentByTag(getTag()) == null) {
            show(fragmentManager, "TAG:DefaultBottomSheetDialogFragment");
        }
    }

    private final boolean tryDismissWithAnimation(boolean z) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        BottomSheetPanelBehavior<View> behavior;
        this.waitingForDismissAllowingStateLoss = z;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null && (behavior = bottomSheetPanelDialog.getBehavior()) != null) {
            if (behavior.i == 5) {
                dismissAfterAnimation();
                return true;
            }
            behavior.setState(5);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Fragment fragment = this.child;
        if (fragment != null && bundle == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.dik, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        addBottomSheetStateChangedListener(new C1ESG() { // from class: X.0Xwk
            @Override // X.C1ESG
            public final void LIZLLL(float f) {
            }

            @Override // X.C1ESG
            public final void LIZ() {
                C869300Xwj bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_EXPAND);
                }
            }

            @Override // X.C1ESG
            public final void LIZIZ() {
                C869300Xwj bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_COLLAPSE);
                }
            }

            @Override // X.C1ESG
            public final void onShow() {
                C869300Xwj bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_SHOW);
                }
            }

            @Override // X.C1ESG
            public final void onDismiss(String closeType) {
                Intrinsics.checkNotNullParameter(closeType, "closeType");
                C869300Xwj bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_DISMISS);
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BottomSheetConfigure bottomSheetConfigure;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("extra_key_configure");
        }
        if (!(serializable instanceof BottomSheetConfigure) || (bottomSheetConfigure = (BottomSheetConfigure) serializable) == null) {
            bottomSheetConfigure = new BottomSheetConfigure(1, 0.75f, true, true, true, false);
        }
        this.configure = bottomSheetConfigure;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BottomSheetConfigure bottomSheetConfigure = this.configure;
        if (bottomSheetConfigure == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configure");
            bottomSheetConfigure = null;
        }
        BottomSheetPanelDialog bottomSheetPanelDialog = new BottomSheetPanelDialog(context, R.style.__res_0x7f1202ea, bottomSheetConfigure, getAnimateInterpolatorFactory());
        Window window = bottomSheetPanelDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        return bottomSheetPanelDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutRes(), viewGroup, false);
    }
}
