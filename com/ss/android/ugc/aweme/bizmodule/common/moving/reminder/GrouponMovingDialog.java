package com.ss.android.ugc.aweme.bizmodule.common.moving.reminder;

import X.C0WX0;
import X.C0WX2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GrouponMovingDialog extends AppCompatDialog {
    public C0WX0 viewCallBack;

    public final C0WX0 getViewCallBack() {
        return this.viewCallBack;
    }

    public final void setViewCallBack(C0WX0 c0wx0) {
        this.viewCallBack = c0wx0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponMovingDialog(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowInsetsControllerCompat windowInsetsController;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            supportRequestWindowFeature(1);
        }
        setContentView(R.layout.__res_0x7f0d26d3);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.transparent);
            window2.setLayout(-1, -1);
            WindowCompat.setDecorFitsSystemWindows(window2, false);
            window2.setLayout(-1, -1);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window2.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window2.setAttributes(attributes);
            }
            window2.setWindowAnimations(R.style.__res_0x7f1209a1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            window2.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 9472);
        }
        C0WX0 c0wx0 = this.viewCallBack;
        if (c0wx0 != null) {
            c0wx0.viewCreated((ViewGroup) findViewById(R.id.rl1));
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && (windowInsetsController = ViewCompat.getWindowInsetsController(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null) {
            windowInsetsController.setAppearanceLightStatusBars(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponMovingDialog(Context context, int i) {
        super(context, C0WX2.LIZ(context, i));
        Intrinsics.checkNotNullParameter(context, "context");
        CustomBottomSheetDialog.Companion.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponMovingDialog(Context context, boolean z, DialogInterface.OnCancelListener cancelListener) {
        super(context, z, cancelListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
    }
}
