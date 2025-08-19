package com.bytedance.android.shopping.anchorv4.containers;

import X.C335850CzM;
import Y.AObjectS147S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.split.IECChangeOrientationListener;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.shopping.anchorv3.compat.CompatFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PadLandscapeAnchorFragment extends AnchorV4Fragment {
    public static final C335850CzM Companion = new Object() { // from class: X.0CzM
    };
    public boolean closeByChangeOrientation;
    public ViewGroup containerView;
    public Dialog fakeDialog;
    public final boolean needInterceptVideo;
    public final Lazy orientationListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 325));
    public final Lazy splitService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(297));
    public final AObjectS147S0100000_7 closeObserver = new AObjectS147S0100000_7(this, 90);
    public int initBehaviorState = 4;
    public boolean isEnableSlide = true;
    public final Lazy designBottomSheet$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 323));

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/containers/PadLandscapeAnchorFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadLandscapeAnchorFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment
    public void zoomVideo(float f) {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog getDialog() {
        return this.fakeDialog;
    }

    public final Dialog getFakeDialog() {
        return this.fakeDialog;
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment
    public boolean getNeedInterceptVideo() {
        return this.needInterceptVideo;
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment
    public View getRootView() {
        return this.containerView;
    }

    private final boolean isEnableSlide() {
        IECPadSplitService splitService = getSplitService();
        if (splitService == null || !splitService.isInPadLandscapeMode()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            onDismiss(dialog);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment
    public View getDesignBottomSheet() {
        return (View) this.designBottomSheet$delegate.getValue();
    }

    public final IECChangeOrientationListener getOrientationListener() {
        return (IECChangeOrientationListener) this.orientationListener$delegate.getValue();
    }

    public final IECPadSplitService getSplitService() {
        return (IECPadSplitService) this.splitService$delegate.getValue();
    }

    private final Dialog onCreateDialog() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        int dialogLayoutId = getDialogLayoutId();
        View view = this.containerView;
        if (view == null) {
            view = new View(getContext());
        }
        return new PadSplitFakeDialog(fragmentActivityRequireActivity, dialogLayoutId, view);
    }

    public final int getInitBehaviorState() {
        IECPadSplitService splitService = getSplitService();
        if (splitService != null && splitService.isInPadLandscapeMode()) {
            return 3;
        }
        return 4;
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, X.InterfaceC362880E4l
    public int getPeekHeight() {
        int screenHeight;
        IECPadSplitService splitService = getSplitService();
        if (splitService != null) {
            screenHeight = splitService.getScreenHeight();
        } else {
            screenHeight = 0;
        }
        return (int) (screenHeight * 0.73d);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        dismiss();
        IECPadSplitService splitService = getSplitService();
        if (splitService != null) {
            splitService.removeChangeOrientationListener(getOrientationListener());
        }
    }

    private final void initBehavior() {
        int peekHeight;
        PadBottomBehavior padBottomBehavior;
        CompatFrameLayout compatFrameLayout;
        View designBottomSheet = getDesignBottomSheet();
        if (designBottomSheet != null) {
            setSheetView(designBottomSheet);
            ViewGroup.LayoutParams layoutParams = designBottomSheet.getLayoutParams();
            layoutParams.width = -1;
            if (getEnablePullUpExpand()) {
                peekHeight = getHeight();
            } else {
                peekHeight = getPeekHeight();
            }
            layoutParams.height = peekHeight;
            Context context = getContext();
            if (context != null) {
                padBottomBehavior = new PadBottomBehavior(context, null);
            } else {
                padBottomBehavior = null;
            }
            setBehavior(padBottomBehavior);
            ViewGroup.LayoutParams layoutParams2 = designBottomSheet.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.LayoutParams layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams2;
            if (layoutParams3 != null) {
                layoutParams3.setBehavior(getBehavior());
            }
            BottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null) {
                behavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0D1p
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View view, float f) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View view, int i) {
                        BottomSheetBehavior<View> behavior2;
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (i != 3 && (behavior2 = this.LIZ.getBehavior()) != null) {
                            behavior2.setState(3);
                        }
                        this.LIZ.onStateChanged(i);
                        if (i == 3) {
                            this.LIZ.onExpandStateChanged(true);
                        }
                    }
                });
            }
            BottomSheetBehavior<View> behavior2 = getBehavior();
            Intrinsics.checkNotNull(behavior2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.PadBottomBehavior<android.view.View>");
            if (behavior2 != null) {
                isEnableSlide();
            }
            BottomSheetBehavior<View> behavior3 = getBehavior();
            if (behavior3 != null) {
                behavior3.setSkipCollapsed(!getEnableCollapseState());
            }
            BottomSheetBehavior<View> behavior4 = getBehavior();
            if (behavior4 != null) {
                behavior4.setState(3);
            }
            BottomSheetBehavior<View> behavior5 = getBehavior();
            if (behavior5 != null) {
                behavior5.setHideable(getEnablePullDownClose());
            }
            BottomSheetBehavior<View> behavior6 = getBehavior();
            if (behavior6 != null) {
                behavior6.setPeekHeight(getPeekHeight());
            }
            onExpandStateChanged(true);
            if ((designBottomSheet instanceof CompatFrameLayout) && (compatFrameLayout = (CompatFrameLayout) designBottomSheet) != null) {
                compatFrameLayout.b = new ALambdaS838S0100000_7(this, 324);
            }
            View view = getView();
            if (view != null) {
                whenRenderReady(view.getHeight());
            }
        }
    }

    public final void setFakeDialog(Dialog dialog) {
        this.fakeDialog = dialog;
    }

    public final void setInitBehaviorState(int i) {
        this.initBehaviorState = i;
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        onOffset(1.0f);
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getViewModel().H3 = true;
        initBehavior();
        this.fakeDialog = onCreateDialog();
        IECPadSplitService splitService = getSplitService();
        if (splitService != null) {
            splitService.addChangeOrientationListener(getOrientationListener());
        }
        Dialog dialog = this.fakeDialog;
        if (dialog != null) {
            doWhenShow(dialog);
        }
        IECPadSplitService splitService2 = getSplitService();
        if (splitService2 != null) {
            splitService2.addChangeOrientationListener(getOrientationListener());
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            viewInflate = PluginResourcesKt.inflate(context, getDialogLayoutId(), viewGroup, false);
        } else {
            viewInflate = null;
        }
        if (!(viewInflate instanceof ViewGroup) || (viewGroup2 = (ViewGroup) viewInflate) == null) {
            return null;
        }
        ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d2u);
        if (viewGroup4 == null || (viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.cz4)) == null) {
            return viewGroup2;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        viewGroup3.addView(PluginResourcesKt.inflate(context2, getLayoutId(), viewGroup4, false));
        this.containerView = viewGroup2;
        return viewGroup2;
    }
}
