package com.bytedance.android.shopping.anchorv4.containers;

import X.C335800CzH;
import Y.AObjectS147S0100000_7;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.host.api.split.IECChangeOrientationListener;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PadPortraitAnchorFragment extends AnchorV4Fragment {
    public static final C335800CzH Companion = new Object() { // from class: X.0CzH
    };
    public boolean closeByChangeOrientation;
    public final Lazy orientationListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 326));
    public final Lazy splitService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(298));
    public final AObjectS147S0100000_7 closeObserver = new AObjectS147S0100000_7(this, 91);

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/containers/PadPortraitAnchorFragment";
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadPortraitAnchorFragment";
    }

    private final IECPadSplitService getSplitService() {
        return (IECPadSplitService) this.splitService$delegate.getValue();
    }

    public final IECChangeOrientationListener getOrientationListener() {
        return (IECChangeOrientationListener) this.orientationListener$delegate.getValue();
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
        IECPadSplitService splitService = getSplitService();
        if (splitService != null) {
            splitService.removeChangeOrientationListener(getOrientationListener());
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IECPadSplitService splitService = getSplitService();
        if (splitService != null) {
            splitService.addChangeOrientationListener(getOrientationListener());
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
