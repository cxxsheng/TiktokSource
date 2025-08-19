package com.bytedance.android.xr.ringtone.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment;
import com.bytedance.android.xr.ringtone.ui.XrBaseRingToneInnerDlg;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XrBaseRingToneDlgFragment extends BottomSheetDialogFragment implements SceneInterface {
    public abstract XrBaseRingToneInnerDlg dialog();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/xr/ringtone/ui/XrBaseRingToneDlgFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XrBaseRingToneDlgFragment";
    }

    public abstract int layoutResId();

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public XrBaseRingToneInnerDlg onCreateDialog(Bundle bundle) {
        final XrBaseRingToneInnerDlg xrBaseRingToneInnerDlgDialog = dialog();
        xrBaseRingToneInnerDlgDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0xZF
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View viewFindViewById;
                XrBaseRingToneInnerDlg xrBaseRingToneInnerDlg = xrBaseRingToneInnerDlgDialog;
                if ((xrBaseRingToneInnerDlg instanceof BottomSheetDialog) && xrBaseRingToneInnerDlg != null && (viewFindViewById = xrBaseRingToneInnerDlg.findViewById(R.id.ehu)) != null) {
                    final XrBaseRingToneDlgFragment xrBaseRingToneDlgFragment = this;
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0xZG
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 5) {
                                    xrBaseRingToneDlgFragment.dismissAllowingStateLoss();
                                }
                            }
                        });
                    }
                }
            }
        });
        return xrBaseRingToneInnerDlgDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutResId(), viewGroup, false);
    }
}
