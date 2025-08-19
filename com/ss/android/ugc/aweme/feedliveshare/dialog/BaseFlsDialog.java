package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class BaseFlsDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public abstract int getLayoutId();

    public abstract View getRootLayout();

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void initDialog() {
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            View rootLayout = getRootLayout();
            if (rootLayout != null) {
                configureBottomSheetBehavior(this, rootLayout);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        initDialog();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFlsDialog(Context context) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f12072b, true));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void configureBottomSheetBehavior(final BottomSheetDialog bottomSheetDialog, View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        if (bottomSheetBehaviorFrom != null && (window = bottomSheetDialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            bottomSheetBehaviorFrom.setPeekHeight(attributes.height);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04rm
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        bottomSheetDialog.cancel();
                        bottomSheetBehaviorFrom.setState(4);
                    }
                }
            });
        }
    }
}
