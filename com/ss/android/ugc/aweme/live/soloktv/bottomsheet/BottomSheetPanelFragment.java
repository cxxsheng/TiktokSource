package com.ss.android.ugc.aweme.live.soloktv.bottomsheet;

import X.C14NJ;
import X.C1ESG;
import X.C869330Xwm;
import X.InterfaceC1228890hyW;
import X.InterfaceC1342460kvh;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PointF;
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
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetConfigure;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelState;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BottomSheetPanelFragment extends BottomSheetDialogFragment implements InterfaceC1342460kvh, SceneInterface {
    public static final C14NJ Companion = new Object() { // from class: X.14NJ
    };
    public BottomSheetPanelBehavior<View> behavior;
    public final Lazy bottomSheetPanelStateViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 655));
    public Fragment child;
    public BottomSheetConfigure configure;
    public Long songId;
    public boolean waitingForDismissAllowingStateLoss;

    public Fragment asFragment() {
        return this;
    }

    public int getLayoutRes() {
        return R.layout.__res_0x7f0d1efc;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/soloktv/bottomsheet/BottomSheetPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BottomSheetPanelFragment";
    }

    public InterfaceC1228890hyW getAnimateInterpolatorFactory() {
        return new InterfaceC1228890hyW() { // from class: X.0RNo
            @Override // X.InterfaceC1228890hyW
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0RNn
                    public final PointF LIZ;
                    public final PointF LIZIZ;

                    public static float LIZ(float f, float f2, float f3) {
                        if (f == 0.0f || f == 1.0f) {
                            return f;
                        }
                        float f4 = ((f2 - 0.0f) * f) + 0.0f;
                        float f5 = f2 + ((f3 - f2) * f);
                        float f6 = f4 + ((f5 - f4) * f);
                        return f6 + (((f5 + (((f3 + ((1.0f - f3) * f)) - f5) * f)) - f6) * f);
                    }

                    {
                        PointF pointF = new PointF((float) 0.28d, (float) 0.59d);
                        PointF pointF2 = new PointF((float) 0.0d, (float) 1.0d);
                        float f = pointF.x;
                        if (f >= 0.0f && f <= 1.0f) {
                            float f2 = pointF2.x;
                            if (f2 >= 0.0f && f2 <= 1.0f) {
                                this.LIZ = pointF;
                                this.LIZIZ = pointF2;
                                new PointF();
                                new PointF();
                                new PointF();
                                return;
                            }
                            throw new RuntimeException("endX should be in [0, 1]");
                        }
                        throw new RuntimeException("startX should be in [0, 1]");
                    }

                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2;
                        float f3 = 0.0f;
                        if (f > 0.0f) {
                            if (f >= 1.0f) {
                                f3 = 1.0f;
                            } else {
                                float fLIZ = 0.0f;
                                float f4 = 1.0f;
                                f3 = f;
                                float f5 = 0.0f;
                                for (int i = 0; i < 8; i++) {
                                    fLIZ = LIZ(f3, this.LIZ.x, this.LIZIZ.x);
                                    double dLIZ = (LIZ(f3 + 1.0E-6f, this.LIZ.x, this.LIZIZ.x) - fLIZ) / 1.0E-6f;
                                    float f6 = fLIZ - f;
                                    if (Math.abs(f6) < 1.0E-6f) {
                                        break;
                                    }
                                    if (Math.abs(dLIZ) < 9.999999974752427E-7d) {
                                        break;
                                    }
                                    if (fLIZ < f) {
                                        f5 = f3;
                                    } else {
                                        f4 = f3;
                                    }
                                    f3 = (float) (f3 - (f6 / dLIZ));
                                }
                                for (int i2 = 0; Math.abs(fLIZ - f) > 1.0E-6f && i2 < 8; i2++) {
                                    if (fLIZ < f) {
                                        f2 = (f3 + f4) / 2.0f;
                                        f5 = f3;
                                    } else {
                                        f2 = (f3 + f5) / 2.0f;
                                        f4 = f3;
                                    }
                                    f3 = f2;
                                    fLIZ = LIZ(f3, this.LIZ.x, this.LIZIZ.x);
                                }
                            }
                        }
                        return LIZ(f3, this.LIZ.y, this.LIZIZ.y);
                    }
                };
            }
        };
    }

    @Override // X.InterfaceC1342460kvh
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

    @Override // X.InterfaceC1342440kvf
    public BottomSheetConfigure bottomSheetConfig() {
        BottomSheetConfigure bottomSheetConfigure = this.configure;
        if (bottomSheetConfigure == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configure");
            return null;
        }
        return bottomSheetConfigure;
    }

    public FrameLayout contentView() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog");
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

    public final C869330Xwm getBottomSheetPanelStateViewModel() {
        return (C869330Xwm) this.bottomSheetPanelStateViewModel$delegate.getValue();
    }

    @Override // X.InterfaceC1342440kvf
    public FrameLayout headerView() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog");
        return ((BottomSheetPanelDialog) dialog).headerView();
    }

    @Override // X.InterfaceC1342460kvh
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

    @Override // X.InterfaceC1342440kvf
    public void setBottomSheetExpandable(boolean z) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.setBottomSheetExpandable(z);
        }
    }

    @Override // X.InterfaceC1342440kvf
    public void setRecordViewEnable(boolean z) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.setRecordViewEnable(z);
        }
    }

    @Override // X.InterfaceC1342440kvf
    public void addBottomSheetStateChangedListener(C1ESG iBottomSheetStateChangeListener) {
        BottomSheetPanelDialog bottomSheetPanelDialog;
        Intrinsics.checkNotNullParameter(iBottomSheetStateChangeListener, "iBottomSheetStateChangeListener");
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetPanelDialog) && (bottomSheetPanelDialog = (BottomSheetPanelDialog) dialog) != null) {
            bottomSheetPanelDialog.addBottomSheetStateChangedListener(iBottomSheetStateChangeListener);
        }
    }

    @Override // X.InterfaceC1342460kvh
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
        addBottomSheetStateChangedListener(new C1ESG() { // from class: X.0Xwl
            @Override // X.C1ESG
            public final void LIZLLL(float f) {
            }

            @Override // X.C1ESG
            public final void LIZ() {
                C869330Xwm bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_EXPAND);
                }
            }

            @Override // X.C1ESG
            public final void LIZIZ() {
                C869330Xwm bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_COLLAPSE);
                }
            }

            @Override // X.C1ESG
            public final void onShow() {
                C869330Xwm bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
                if (bottomSheetPanelStateViewModel != null) {
                    bottomSheetPanelStateViewModel.Yk1(this.LIZ, BottomSheetPanelState.STATE_SHOW);
                }
            }

            @Override // X.C1ESG
            public final void onDismiss(String closeType) {
                Intrinsics.checkNotNullParameter(closeType, "closeType");
                C869330Xwm bottomSheetPanelStateViewModel = this.LIZ.getBottomSheetPanelStateViewModel();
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
        Long l = this.songId;
        BottomSheetConfigure bottomSheetConfigure = this.configure;
        if (bottomSheetConfigure == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configure");
            bottomSheetConfigure = null;
        }
        BottomSheetPanelDialog bottomSheetPanelDialog = new BottomSheetPanelDialog(context, l, R.style.__res_0x7f12048c, bottomSheetConfigure, getAnimateInterpolatorFactory());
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
