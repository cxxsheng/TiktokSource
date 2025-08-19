package com.ss.android.ugc.aweme.im.plane.guide;

import X.C853520XTn;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImPlaneHomepageGuideDialog extends AppCompatDialogFragment {
    public View _button;
    public View _guideTipView;
    public ImPlaneHomepageGuideMaskView _maskView;
    public View highlightAnchorView;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.__res_0x7f12087a);
    }

    public final void setHighlightAnchorView(View view) {
        this.highlightAnchorView = view;
        ImPlaneHomepageGuideMaskView imPlaneHomepageGuideMaskView = this._maskView;
        if (imPlaneHomepageGuideMaskView != null) {
            imPlaneHomepageGuideMaskView.setHighlightAnchorView(view);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJIIIIZZ(window, 0);
        }
        View view2 = this._button;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS926S0100000_42(this, 261));
        }
        ImPlaneHomepageGuideMaskView imPlaneHomepageGuideMaskView = this._maskView;
        if (imPlaneHomepageGuideMaskView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imPlaneHomepageGuideMaskView, new ALambdaS926S0100000_42(this, 262));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bcf, viewGroup, false);
        ImPlaneHomepageGuideMaskView imPlaneHomepageGuideMaskView = (ImPlaneHomepageGuideMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k_8_res_0x7f0a4cd9);
        this._maskView = imPlaneHomepageGuideMaskView;
        if (imPlaneHomepageGuideMaskView != null) {
            imPlaneHomepageGuideMaskView.setHighlightAnchorView(this.highlightAnchorView);
        }
        this._guideTipView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfg);
        this._button = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_b);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
