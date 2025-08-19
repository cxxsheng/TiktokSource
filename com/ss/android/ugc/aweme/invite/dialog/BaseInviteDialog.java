package com.ss.android.ugc.aweme.invite.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class BaseInviteDialog extends BottomSheetDialog {
    public abstract int getLayoutId();

    public abstract View getRootLayout();

    private final boolean isPortrait() {
        if (getContext().getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    private final void initContentView() {
        int i;
        boolean zIsPortrait = isPortrait();
        int screenHeight = UIUtils.getScreenHeight(getContext());
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        View viewInflate = getLayoutInflater().inflate(getLayoutId(), (ViewGroup) null);
        if (zIsPortrait) {
            screenHeight = -1;
            i = -2;
        } else {
            i = screenHeight - statusBarHeight;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(screenHeight, i));
        setContentView(viewInflate);
    }

    private final void initDialog() {
        int screenHeight;
        Window window = getWindow();
        if (window != null) {
            boolean zIsPortrait = isPortrait();
            int screenHeight2 = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (zIsPortrait || (screenHeight = UIUtils.getScreenHeight(window.getContext())) == 0) {
                screenHeight = -1;
            }
            if (screenHeight2 == 0) {
                screenHeight2 = -1;
            }
            window.setLayout(screenHeight, screenHeight2);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
            View rootLayout = getRootLayout();
            if (rootLayout != null) {
                configureBottomSheetBehavior(this, rootLayout);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInviteDialog(Context context) {
        super(context, R.style.__res_0x7f12072b);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initContentView();
        initDialog();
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
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04ru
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
