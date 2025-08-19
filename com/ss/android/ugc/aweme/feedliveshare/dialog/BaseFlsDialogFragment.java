package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.C1451105fO;
import X.C2256571DDw;
import X.C817760Vvn;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class BaseFlsDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1451105fO Companion = new Object() { // from class: X.05fO
    };
    public final String restoreFlagStr = "restore_flag";

    public final boolean dialogCanRestore() {
        return false;
    }

    public float dialogPeekRatio() {
        return 0.75f;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/dialog/BaseFlsDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFlsDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        _toggleDialogHeight(dialogPeekRatio());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.restoreFlagStr, true);
    }

    private final boolean dismissIfRestore(Bundle bundle) {
        boolean z = false;
        if (bundle != null && bundle.getBoolean(this.restoreFlagStr)) {
            z = true;
            if (!dialogCanRestore()) {
                dismiss();
            }
        }
        return z;
    }

    private final int getPeekHeight(float f) {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return C2256571DDw.LIZIZ.LJIILLIIL(true);
        }
        return (int) (C817760Vvn.LJ().getDisplayMetrics().heightPixels * f);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (dismissIfRestore(bundle)) {
            return;
        }
        setStyle(0, R.style.__res_0x7f1207b7);
    }

    private final void _toggleDialogHeight(float f) {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            int peekHeight = getPeekHeight(f);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = peekHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
            bottomSheetBehaviorFrom.setState(3);
        }
    }
}
